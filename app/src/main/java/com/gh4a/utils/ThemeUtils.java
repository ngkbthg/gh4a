package com.gh4a.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.StyleRes;
import androidx.core.content.ContextCompat;

import com.gh4a.R;
import com.gh4a.activities.CreateReviewActivity;
import com.gh4a.activities.EditCommentActivity;
import com.gh4a.fragment.SettingsFragment;
import com.gh4a.resolver.BrowseFilter;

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
    public static final String SCHEME_PURE_BLACK = "pure_black";
    public static final String SCHEME_GRUVBOX_MATERIAL = "gruvbox_material";
    public static final String SCHEME_CATPPUCCIN = "catppuccin";
    public static final String SCHEME_EVERFOREST = "everforest";
    public static final String SCHEME_TOKYO_NIGHT = "tokyo_night";
    public static final String SCHEME_NORD = "nord";
    public static final String SCHEME_DRACULA = "dracula";
    public static final String SCHEME_SOLARIZED = "solarized";
    public static final String SCHEME_ROSE_PINE = "rose_pine";
    public static final String SCHEME_ONE_DARK = "one_dark";
    public static final String SCHEME_KANAGAWA = "kanagawa";
    public static final String SCHEME_MONOKAI = "monokai";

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
            case SCHEME_PURE_BLACK -> R.style.ThemeOverlay_ColorScheme_PureBlack;
            case SCHEME_GRUVBOX_MATERIAL -> R.style.ThemeOverlay_ColorScheme_GruvboxMaterial;
            case SCHEME_CATPPUCCIN -> R.style.ThemeOverlay_ColorScheme_Catppuccin;
            case SCHEME_EVERFOREST -> R.style.ThemeOverlay_ColorScheme_Everforest;
            case SCHEME_TOKYO_NIGHT -> R.style.ThemeOverlay_ColorScheme_TokyoNight;
            case SCHEME_NORD -> R.style.ThemeOverlay_ColorScheme_Nord;
            case SCHEME_DRACULA -> R.style.ThemeOverlay_ColorScheme_Dracula;
            case SCHEME_SOLARIZED -> R.style.ThemeOverlay_ColorScheme_Solarized;
            case SCHEME_ROSE_PINE -> R.style.ThemeOverlay_ColorScheme_RosePine;
            case SCHEME_ONE_DARK -> R.style.ThemeOverlay_ColorScheme_OneDark;
            case SCHEME_KANAGAWA -> R.style.ThemeOverlay_ColorScheme_Kanagawa;
            case SCHEME_MONOKAI -> R.style.ThemeOverlay_ColorScheme_Monokai;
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
            case SCHEME_PURE_BLACK -> R.color.scheme_pure_black_accent;
            case SCHEME_GRUVBOX_MATERIAL -> R.color.scheme_gruvbox_material_accent;
            case SCHEME_CATPPUCCIN -> R.color.scheme_catppuccin_accent;
            case SCHEME_EVERFOREST -> R.color.scheme_everforest_accent;
            case SCHEME_TOKYO_NIGHT -> R.color.scheme_tokyo_night_accent;
            case SCHEME_NORD -> R.color.scheme_nord_accent;
            case SCHEME_DRACULA -> R.color.scheme_dracula_accent;
            case SCHEME_SOLARIZED -> R.color.scheme_solarized_accent;
            case SCHEME_ROSE_PINE -> R.color.scheme_rose_pine_accent;
            case SCHEME_ONE_DARK -> R.color.scheme_one_dark_accent;
            case SCHEME_KANAGAWA -> R.color.scheme_kanagawa_accent;
            case SCHEME_MONOKAI -> R.color.scheme_monokai_accent;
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
            if (activity instanceof EditCommentActivity
                    || activity instanceof CreateReviewActivity
                    || activity instanceof BrowseFilter) {
                activity.getTheme().applyStyle(R.style.ThemeOverlay_TransparentWindow, true);
            }
        }
        if (useSystemFont(activity)) {
            activity.getTheme().applyStyle(R.style.ThemeOverlay_UseSystemFont, true);
        }
    }
}
