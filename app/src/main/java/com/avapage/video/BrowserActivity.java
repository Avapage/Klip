package com.avapage.video;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.widget.*;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.ArrayList;
import java.util.HashMap;
import android.webkit.CookieManager;

/** Browsing is optional. Only HTTP(S) media URLs observed in this WebView are offered. */
public class BrowserActivity extends Activity {
    private WebView web;
    private EditText address;
    private Button media, shield, siteShield;
    private volatile boolean adBlock = true;
    private volatile boolean siteAllowed = false;
    private String currentHost;
    private static final String[] AD_HOSTS = {"doubleclick.net","googlesyndication.com","googleadservices.com","adservice.google.com","popads.net","popcash.net","propellerads.com","onclicka.com","adsterra.com","exoclick.com","exosrv.com","trafficjunky.net","juicyads.com"};
    private final LinkedHashSet<String> adHosts=new LinkedHashSet<>();
    private final LinkedHashSet<String> links = new LinkedHashSet<>();
    private final HashMap<String,String> referers = new HashMap<>();

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        java.util.Collections.addAll(adHosts,AD_HOSTS);
        try(java.io.BufferedReader reader=new java.io.BufferedReader(new java.io.InputStreamReader(getAssets().open("ad_hosts.txt"),java.nio.charset.StandardCharsets.UTF_8))) {
            String line; while((line=reader.readLine())!=null) {
                line=line.trim().toLowerCase(Locale.ROOT);
                if(!line.isEmpty() && !line.startsWith("#") && line.matches("[a-z0-9.-]+")) adHosts.add(line);
            }
        } catch(java.io.IOException ignored) { }
        LinearLayout root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setBackgroundColor(KlipUi.BG);
        root.setOnApplyWindowInsetsListener((v, insets) -> {
            v.setPadding(insets.getSystemWindowInsetLeft(), insets.getSystemWindowInsetTop(),
                    insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
            return insets;
        });
        LinearLayout topBar=new LinearLayout(this); topBar.setOrientation(LinearLayout.VERTICAL);
        topBar.setBackgroundColor(KlipUi.SURFACE);
        topBar.setPadding(KlipUi.dp(this,16),KlipUi.dp(this,12),KlipUi.dp(this,16),KlipUi.dp(this,12));
        root.addView(topBar);
        LinearLayout bar=new LinearLayout(this); bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(android.view.Gravity.CENTER_VERTICAL); topBar.addView(bar);
        address=new EditText(this); address.setSingleLine(); address.setTextSize(16);
        address.setTextColor(KlipUi.ON_SURFACE); address.setHintTextColor(KlipUi.ON_SURFACE_VARIANT);
        address.setHint("https://example.com"); address.setContentDescription(getString(R.string.ui_103));
        address.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_URI);
        address.setImeOptions(android.view.inputmethod.EditorInfo.IME_ACTION_GO);
        address.setBackground(KlipUi.fieldBackground(this));
        address.setMinHeight(KlipUi.dp(this,56));
        address.setPadding(KlipUi.dp(this,16),KlipUi.dp(this,12),KlipUi.dp(this,16),KlipUi.dp(this,12));
        bar.addView(address,new LinearLayout.LayoutParams(0,-2,1));
        Button go=new Button(this); go.setText(getString(R.string.ui_057)); KlipUi.primary(go);
        go.setMinWidth(KlipUi.dp(this,72));
        LinearLayout.LayoutParams goParams=new LinearLayout.LayoutParams(-2,-2);
        goParams.setMarginStart(KlipUi.dp(this,8)); bar.addView(go,goParams);
        address.setOnEditorActionListener((v, actionId, event) -> {
            if(actionId==android.view.inputmethod.EditorInfo.IME_ACTION_GO) {
                open(address.getText().toString().trim()); return true;
            }
            return false;
        });
        adBlock=getSharedPreferences("browser",MODE_PRIVATE).getBoolean("ad_block",true);
        LinearLayout toggles=new LinearLayout(this); toggles.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams togglesParams=new LinearLayout.LayoutParams(-1,-2);
        togglesParams.topMargin=KlipUi.dp(this,8); topBar.addView(toggles,togglesParams);
        shield=new Button(this); shield.setText(adBlock?getString(R.string.ui_058):getString(R.string.ui_059));
        KlipUi.toggle(shield,adBlock);
        toggles.addView(shield,new LinearLayout.LayoutParams(0,-2,1f));
        shield.setOnClickListener(v -> {
            adBlock=!adBlock; getSharedPreferences("browser",MODE_PRIVATE).edit().putBoolean("ad_block",adBlock).apply();
            shield.setText(adBlock?getString(R.string.ui_058):getString(R.string.ui_059));
            updateBrowserProtection();
            if(web.getUrl()!=null) web.reload();
        });
        siteShield=new Button(this); siteShield.setText(getString(R.string.ui_060)); siteShield.setEnabled(false);
        KlipUi.toggle(siteShield,false);
        LinearLayout.LayoutParams siteParams=new LinearLayout.LayoutParams(0,-2,1f);
        siteParams.setMarginStart(KlipUi.dp(this,8)); toggles.addView(siteShield,siteParams);
        siteShield.setOnClickListener(v -> {
            if(currentHost==null) return;
            siteAllowed=!siteAllowed;
            getSharedPreferences("browser",MODE_PRIVATE).edit().putBoolean("allow_site:"+currentHost,siteAllowed).apply();
            updateBrowserProtection();
            if(web.getUrl()!=null) web.reload();
        });
        TextView hint=new TextView(this); hint.setTextColor(KlipUi.ON_SURFACE_VARIANT); hint.setTextSize(13);
        hint.setLineSpacing(0,1.35f); hint.setMaxLines(2);
        hint.setPadding(KlipUi.dp(this,16),KlipUi.dp(this,8),KlipUi.dp(this,16),KlipUi.dp(this,8));
        hint.setText(getString(R.string.ui_062)); root.addView(hint);
        web=new WebView(this); web.setContentDescription(getString(R.string.ui_104));
        root.addView(web,new LinearLayout.LayoutParams(-1,0,1));
        media=new Button(this); media.setText(getString(R.string.ui_063)); KlipUi.primary(media);
        LinearLayout.LayoutParams mediaParams=new LinearLayout.LayoutParams(-1,-2);
        mediaParams.setMargins(KlipUi.dp(this,16),KlipUi.dp(this,12),KlipUi.dp(this,16),KlipUi.dp(this,16));
        root.addView(media,mediaParams); setContentView(root);
        web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true);
        web.getSettings().setSupportMultipleWindows(adBlock); web.getSettings().setJavaScriptCanOpenWindowsAutomatically(!adBlock);
        web.getSettings().setAllowFileAccess(false); web.getSettings().setAllowContentAccess(false);
        web.setWebChromeClient(new WebChromeClient());
        web.setWebViewClient(new WebViewClient() {
            @Override public void onPageStarted(WebView view,String url,android.graphics.Bitmap icon) {
                address.setText(url); String host=Uri.parse(url).getHost();
                currentHost=host==null?null:host.toLowerCase(Locale.ROOT);
                siteAllowed=currentHost!=null && getSharedPreferences("browser",MODE_PRIVATE).getBoolean("allow_site:"+currentHost,false);
                updateBrowserProtection();
                synchronized(links) { links.clear(); referers.clear(); } media.setText(getString(R.string.ui_063));
            }
            @Override public boolean shouldOverrideUrlLoading(WebView view,WebResourceRequest req) {
                String s=req.getUrl().getScheme();
                return !("https".equalsIgnoreCase(s) || "http".equalsIgnoreCase(s)) || isBlockedAd(req.getUrl());
            }
            @Override public WebResourceResponse shouldInterceptRequest(WebView view,WebResourceRequest req) {
                if(isBlockedAd(req.getUrl())) return new WebResourceResponse("text/plain","UTF-8",new java.io.ByteArrayInputStream(new byte[0]));
                observe(req.getUrl(), req.getRequestHeaders().get("Referer")); return super.shouldInterceptRequest(view,req);
            }
        });
        web.setDownloadListener((url,userAgent,contentDisposition,mime,contentLength) -> {
            Uri u=Uri.parse(url); String m=mime==null?"":mime.toLowerCase(Locale.ROOT);
            if(m.startsWith("video/") || m.startsWith("audio/") || m.contains("mpegurl") || m.contains("dash+xml")) addCandidate(u,null); else observe(u,null);
        });
        go.setOnClickListener(v -> open(address.getText().toString().trim()));
        if(android.os.Build.VERSION.SDK_INT>=33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(android.window.OnBackInvokedDispatcher.PRIORITY_DEFAULT,
                () -> { if(web.canGoBack()) web.goBack(); else finish(); });
        }
        media.setOnClickListener(v -> scanPage());
        String initial=getIntent().getStringExtra("url"); if(initial!=null) open(initial);
    }
    private void updateBrowserProtection() {
        boolean enabled=adBlock && !siteAllowed;
        KlipUi.toggle(shield,adBlock);
        siteShield.setEnabled(currentHost!=null && adBlock);
        KlipUi.toggle(siteShield,siteAllowed);
        siteShield.setText(siteAllowed?getString(R.string.ui_061):getString(R.string.ui_060));
        web.getSettings().setSupportMultipleWindows(enabled);
        web.getSettings().setJavaScriptCanOpenWindowsAutomatically(!enabled);
    }
    private boolean isBlockedAd(Uri uri) {
        if(!adBlock || siteAllowed || uri==null || uri.getHost()==null) return false;
        String host=uri.getHost().toLowerCase(Locale.ROOT);
        for(String domain:adHosts) if(host.equals(domain) || host.endsWith("."+domain)) return true;
        return false;
    }
    private void open(String value) {
        if(!value.contains("://")) value="https://"+value;
        Uri uri=Uri.parse(value); String scheme=uri.getScheme();
        if(uri.getHost()==null || !("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme))) { address.setError(getString(R.string.ui_065)); return; }
        synchronized(links) { links.clear(); referers.clear(); } media.setText(getString(R.string.ui_063)); web.loadUrl(uri.toString());
    }
    private void observe(Uri uri, String referer) {
        if(uri==null || uri.getScheme()==null || !(uri.getScheme().equalsIgnoreCase("https") || uri.getScheme().equalsIgnoreCase("http"))) return;
        String path=uri.getPath(); if(path==null) return;
        String p=path.toLowerCase(Locale.ROOT);
        if(!(p.endsWith(".mp4") || p.endsWith(".webm") || p.endsWith(".mov") || p.endsWith(".m4v") || p.endsWith(".m3u8") || p.endsWith(".mpd") || p.endsWith(".mp3") || p.endsWith(".m4a") || p.endsWith(".flv") || p.endsWith(".mkv") || p.endsWith(".aac") || p.endsWith(".opus") || p.endsWith(".ogg"))) return;
        addCandidate(uri,referer);
    }
    private void addCandidate(Uri uri, String referer) {
        if(uri==null || uri.getScheme()==null || !(uri.getScheme().equalsIgnoreCase("https") || uri.getScheme().equalsIgnoreCase("http"))) return;
        int count; synchronized(links) { links.add(uri.toString()); if(referer!=null && !referer.isEmpty()) referers.put(uri.toString(),referer); count=links.size(); }
        runOnUiThread(() -> media.setText(getString(R.string.ui_064)+count));
    }
    private void scanPage() {
        String js="(function(){let a=[];function add(u){if(typeof u==='string'&&/^https?:/i.test(u))a.push(u)};"
            +"document.querySelectorAll('video,video source,audio,audio source').forEach(e=>{add(e.currentSrc);add(e.src)});"
            +"try{if(typeof window.jwplayer==='function'){let p=window.jwplayer().getPlaylistItem();if(p){add(p.file);(p.sources||[]).forEach(s=>add(s.file))}}}catch(e){};"
            +"return JSON.stringify([...new Set(a)]);})()";
        web.evaluateJavascript(js, result -> {
            try { Object raw=new org.json.JSONTokener(result).nextValue(); if(raw instanceof String) { org.json.JSONArray a=new org.json.JSONArray((String)raw); for(int i=0;i<a.length();i++) addCandidate(Uri.parse(a.optString(i)),web.getUrl()); } }
            catch(Exception ignored) { }
            showMedia();
        });
    }
    private void showMedia() {
        ArrayList<String> results; synchronized(links) { results=new ArrayList<>(links); }
        if(results.isEmpty()) { Toast.makeText(this,getString(R.string.ui_066),Toast.LENGTH_LONG).show(); return; }
        CharSequence[] labels=new CharSequence[results.size()];
        for(int i=0;i<results.size();i++) {
            Uri u=Uri.parse(results.get(i)); String p=u.getLastPathSegment();
            String path=u.getPath()==null?"":u.getPath().toLowerCase(Locale.ROOT);
            String kind=path.endsWith(".m3u8")?getString(R.string.ui_099):path.endsWith(".mpd")?getString(R.string.ui_100):
                (path.endsWith(".mp3") || path.endsWith(".m4a") || path.endsWith(".aac") || path.endsWith(".opus") || path.endsWith(".ogg"))?getString(R.string.ui_101):getString(R.string.ui_102);
            String name=(p==null || p.isEmpty())?getString(R.string.ui_068):p;
            String parent=u.getEncodedPath();
            if(parent==null) parent="";
            if(parent.length()>75) parent="…"+parent.substring(parent.length()-75);
            String query=u.getEncodedQuery()==null?"":getString(R.string.ui_069);
            labels[i]=(i+1)+". "+kind+" · "+name+"\n"+u.getHost()+parent+query;
        }
        new AlertDialog.Builder(this).setTitle(getString(R.string.ui_067)).setItems(labels,(d,n) -> {
            String selected=results.get(n); String ref; synchronized(links) { ref=referers.get(selected); }
            if(ref==null || ref.isEmpty()) ref=web.getUrl();
            Intent i=new Intent(); i.putExtra("media_url",selected);
            i.putExtra("media_referer",ref); i.putExtra("media_user_agent",web.getSettings().getUserAgentString());
            i.putExtra("media_cookies",CookieManager.getInstance().getCookie(selected));
            String pageUrl=web.getUrl(); i.putExtra("page_url",pageUrl); if(pageUrl!=null) i.putExtra("page_cookies",CookieManager.getInstance().getCookie(pageUrl)); setResult(RESULT_OK,i); finish();
        }).setNegativeButton(getString(R.string.ui_050),null).show();
    }
    @Override public void onBackPressed() { if(web.canGoBack()) web.goBack(); else super.onBackPressed(); }
    @Override protected void onDestroy() { web.destroy(); super.onDestroy(); }
}
