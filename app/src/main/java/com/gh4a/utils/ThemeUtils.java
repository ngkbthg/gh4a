package com.gh4a.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.StyleRes;
import androidx.core.content.ContextCompat;

import com.gh4a.R;
import com.gh4a.fragment.SettingsFragment;

import java.util.Locale;

public class ThemeUtils {
    public static final String SCHEME_GREEN = "green";
    public static final String SCHEME_BLUE = "blue";
    public static final String SCHEME_INDIGO = "indigo";
    public static final String SCHEME_TEAL = "teal";
    public static final String SCHEME_PURPLE = "purple";
    public static final String SCHEME_RED = "red";
    public static final String SCHEME_ORANGE = "orange";
    public static final String SCHEME_PINK = "pink";
    public static final String SCHEME_MONOCHROME = "monochrome";

    public static boolean useSystemFont(Context context) {
        if (context == null) {
            return false;
        }
        SharedPreferences prefs = context.getSharedPreferences(
                SettingsFragment.PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(SettingsFragment.KEY_USE_SYSTEM_FONT, false);
    }

    public static String getColorScheme(Context context) {
        if (context == null) {
            return SCHEME_GREEN;
        }
        SharedPreferences prefs = context.getSharedPreferences(
                SettingsFragment.PREF_NAME, Context.MODE_PRIVATE);
        String scheme = prefs.getString(SettingsFragment.KEY_COLOR_SCHEME, SCHEME_GREEN);
        return scheme != null ? scheme : SCHEME_GREEN;
    }

    @StyleRes
    public static int getColorSchemeOverlayResId(String scheme) {
        if (scheme == null) {
            return 0;
        }
        return switch (scheme) {
            case SCHEME_BLUE -> R.style.ThemeOverlay_ColorScheme_Blue;
            case SCHEME_INDIGO -> R.style.ThemeOverlay_ColorScheme_Indigo;
            case SCHEME_TEAL -> R.style.ThemeOverlay_ColorScheme_Teal;
            case SCHEME_PURPLE -> R.style.ThemeOverlay_ColorScheme_Purple;
            case SCHEME_RED -> R.style.ThemeOverlay_ColorScheme_Red;
            case SCHEME_ORANGE -> R.style.ThemeOverlay_ColorScheme_Orange;
            case SCHEME_PINK -> R.style.ThemeOverlay_ColorScheme_Pink;
            case SCHEME_MONOCHROME -> R.style.ThemeOverlay_ColorScheme_Monochrome;
            default -> 0;
        };
    }

    @ColorRes
    public static int getNotificationColorResId(String scheme) {
        if (scheme == null) {
            return R.color.octodroid;
        }
        return switch (scheme) {
            case SCHEME_BLUE -> R.color.scheme_blue_primary;
            case SCHEME_INDIGO -> R.color.scheme_indigo_primary;
            case SCHEME_TEAL -> R.color.scheme_teal_primary;
            case SCHEME_PURPLE -> R.color.scheme_purple_primary;
            case SCHEME_RED -> R.color.scheme_red_primary;
            case SCHEME_ORANGE -> R.color.scheme_orange_primary;
            case SCHEME_PINK -> R.color.scheme_pink_primary;
            case SCHEME_MONOCHROME -> R.color.scheme_monochrome_primary;
            default -> R.color.octodroid;
        };
    }

    @ColorInt
    public static int getNotificationColor(Context context) {
        return ContextCompat.getColor(context, getNotificationColorResId(getColorScheme(context)));
    }

    public static String toCssHexColor(@ColorInt int color) {
        return String.format(Locale.US, "#%06X", color & 0xFFFFFF);
    }

    public static void applyThemeOverlays(Activity activity) {
        int colorSchemeOverlay = getColorSchemeOverlayResId(getColorScheme(activity));
        if (colorSchemeOverlay != 0) {
            activity.getTheme().applyStyle(colorSchemeOverlay, true);
        }
        if (useSystemFont(activity)) {
            activity.getTheme().applyStyle(R.style.ThemeOverlay_UseSystemFont, true);
        }
    }
}
