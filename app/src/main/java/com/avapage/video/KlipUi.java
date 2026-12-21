package com.avapage.video;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.Gravity;
import android.widget.Button;
import android.widget.CheckBox;

/**
 * Shared visual system for both activities: Material 3 inspired tokens and
 * component styling in plain Views, no extra dependencies. Dark only, by
 * design. Every call returns fresh drawable instances, never shared ones,
 * so view state cannot leak between controls.
 */
final class KlipUi {
    private KlipUi() { }

    static final int BG = Color.rgb(13, 17, 31);
    static final int SURFACE = Color.rgb(25, 34, 49);
    static final int SURFACE_VARIANT = Color.rgb(30, 39, 57);
    static final int ON_SURFACE = Color.rgb(240, 243, 255);
    static final int ON_SURFACE_VARIANT = Color.rgb(165, 177, 199);
    static final int PRIMARY = Color.rgb(125, 231, 204);
    static final int ON_PRIMARY = Color.rgb(6, 35, 27);
    static final int PRIMARY_CONTAINER = Color.rgb(18, 58, 49);
    static final int OUTLINE = Color.rgb(58, 70, 95);
    static final int ERROR = Color.rgb(242, 184, 181);
    static final int ERROR_CONTAINER = Color.rgb(58, 29, 34);
    static final int DISABLED = Color.rgb(142, 154, 175);

    static int dp(Context context, float value) {
        return (int) (value * context.getResources().getDisplayMetrics().density + .5f);
    }

    private static GradientDrawable rounded(Context context, int fill, float radiusDp,
                                            int strokeColor, float strokeDp) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(fill);
        drawable.setCornerRadius(dp(context, radiusDp));
        if (strokeDp > 0) drawable.setStroke(dp(context, strokeDp), strokeColor);
        return drawable;
    }

    private static Drawable ripple(Context context, Drawable content, float radiusDp) {
        GradientDrawable mask = rounded(context, Color.WHITE, radiusDp, 0, 0);
        return new RippleDrawable(ColorStateList.valueOf(Color.argb(48, 125, 231, 204)), content, mask);
    }

    /** Button background with a visible disabled state and touch ripple. */
    private static Drawable buttonBackground(Context context, int fill, float radiusDp, int strokeColor) {
        StateListDrawable states = new StateListDrawable();
        states.addState(new int[]{-android.R.attr.state_enabled},
                rounded(context, SURFACE_VARIANT, radiusDp, 0, 0));
        states.addState(new int[]{android.R.attr.state_pressed},
                rounded(context, fill, radiusDp, PRIMARY, 1));
        states.addState(new int[]{}, rounded(context, fill, radiusDp, strokeColor, strokeColor == 0 ? 0 : 1));
        return ripple(context, states, radiusDp);
    }

    private static ColorStateList textStates(int enabledColor) {
        return new ColorStateList(
                new int[][]{{-android.R.attr.state_enabled}, {}},
                new int[]{DISABLED, enabledColor});
    }

    private static void styleButton(Button button, int fill, int textColor, float radiusDp,
                                    int minHeightDp, int strokeColor) {
        Context context = button.getContext();
        button.setAllCaps(false);
        button.setTextSize(16);
        button.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        button.setTextColor(textStates(textColor));
        button.setBackground(buttonBackground(context, fill, radiusDp, strokeColor));
        button.setMinHeight(dp(context, minHeightDp));
        button.setPadding(dp(context, 20), dp(context, 12), dp(context, 20), dp(context, 12));
        button.setMaxLines(2);
        button.setGravity(Gravity.CENTER);
    }

    static void primary(Button button) { styleButton(button, PRIMARY, ON_PRIMARY, 28, 56, 0); }
    static void tonal(Button button) { styleButton(button, SURFACE_VARIANT, ON_SURFACE, 28, 52, OUTLINE); }
    static void outlined(Button button) { styleButton(button, SURFACE, PRIMARY, 28, 52, OUTLINE); }
    static void error(Button button) { styleButton(button, ERROR_CONTAINER, ERROR, 28, 52, 0); }
    static void primaryContainer(Button button) { styleButton(button, PRIMARY_CONTAINER, PRIMARY, 28, 52, 0); }

    /** Toggle whose selected state means the protection is on. */
    static void toggle(Button button, boolean selected) {
        if (selected) primaryContainer(button); else tonal(button);
        button.setSelected(selected);
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            button.setStateDescription(button.getContext().getString(
                    selected ? R.string.ui_105 : R.string.ui_106));
        }
    }

    /** Text field and spinner background: mint stroke while focused. */
    static Drawable fieldBackground(Context context) {
        StateListDrawable states = new StateListDrawable();
        states.addState(new int[]{android.R.attr.state_focused},
                rounded(context, SURFACE_VARIANT, 16, PRIMARY, 2));
        states.addState(new int[]{-android.R.attr.state_enabled},
                rounded(context, SURFACE, 16, OUTLINE, 1));
        states.addState(new int[]{}, rounded(context, SURFACE_VARIANT, 16, OUTLINE, 1));
        return ripple(context, states, 16);
    }

    static Drawable cardBackground(Context context) {
        return rounded(context, SURFACE, 24, OUTLINE, 1);
    }

    static Drawable insetBackground(Context context) {
        return rounded(context, SURFACE_VARIANT, 16, 0, 0);
    }

    static void checkBox(CheckBox checkBox) {
        Context context = checkBox.getContext();
        checkBox.setTextSize(16);
        checkBox.setTextColor(textStates(ON_SURFACE));
        checkBox.setButtonTintList(new ColorStateList(
                new int[][]{{-android.R.attr.state_enabled},
                        {android.R.attr.state_checked}, {}},
                new int[]{DISABLED, PRIMARY, ON_SURFACE_VARIANT}));
        checkBox.setMinHeight(dp(context, 52));
        checkBox.setPadding(dp(context, 8), dp(context, 8), dp(context, 8), dp(context, 8));
        checkBox.setBackground(ripple(context,
                rounded(context, Color.TRANSPARENT, 16, 0, 0), 16));
    }
}
