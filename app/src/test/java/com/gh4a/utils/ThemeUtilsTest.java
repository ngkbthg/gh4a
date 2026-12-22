package com.gh4a.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.gh4a.R;
import com.gh4a.fragment.SettingsFragment;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

@RunWith(RobolectricTestRunner.class)
public class ThemeUtilsTest {
    private Context mContext;
    private SharedPreferences mPrefs;

    @Before
    public void setUp() {
        mContext = RuntimeEnvironment.getApplication();
        mPrefs = mContext.getSharedPreferences(SettingsFragment.PREF_NAME, Context.MODE_PRIVATE);
        mPrefs.edit().clear().commit();
    }

    @Test
    public void testDefaultColorSchemeIsGreen() {
        assertEquals(ThemeUtils.SCHEME_GREEN, ThemeUtils.getColorScheme(mContext));
        assertEquals(0, ThemeUtils.getColorSchemeOverlayResId(ThemeUtils.SCHEME_GREEN));
    }

    @Test
    public void testAllNonDefaultColorSchemesHaveValidOverlays() {
        String[] schemes = {
                ThemeUtils.SCHEME_BLUE,
                ThemeUtils.SCHEME_INDIGO,
                ThemeUtils.SCHEME_TEAL,
                ThemeUtils.SCHEME_PURPLE,
                ThemeUtils.SCHEME_RED,
                ThemeUtils.SCHEME_ORANGE,
                ThemeUtils.SCHEME_PINK,
                ThemeUtils.SCHEME_MONOCHROME,
                ThemeUtils.SCHEME_PURE_BLACK,
                ThemeUtils.SCHEME_GRUVBOX_MATERIAL,
                ThemeUtils.SCHEME_CATPPUCCIN,
                ThemeUtils.SCHEME_EVERFOREST,
                ThemeUtils.SCHEME_TOKYO_NIGHT,
                ThemeUtils.SCHEME_NORD,
                ThemeUtils.SCHEME_DRACULA,
                ThemeUtils.SCHEME_SOLARIZED,
                ThemeUtils.SCHEME_ROSE_PINE,
                ThemeUtils.SCHEME_ONE_DARK,
                ThemeUtils.SCHEME_KANAGAWA,
                ThemeUtils.SCHEME_MONOKAI
        };
        for (String scheme : schemes) {
            assertNotEquals("Expected non-zero overlay for " + scheme,
                    0, ThemeUtils.getColorSchemeOverlayResId(scheme));
        }
    }

    @Test
    public void testUnknownColorSchemeFallsBackToZero() {
        assertEquals(0, ThemeUtils.getColorSchemeOverlayResId("unknown"));
        assertEquals(0, ThemeUtils.getColorSchemeOverlayResId(null));
    }

    @Test
    public void testUseSystemFontPreference() {
        assertFalse(ThemeUtils.useSystemFont(mContext));
        assertFalse(ThemeUtils.useSystemFont(null));

        mPrefs.edit().putBoolean(SettingsFragment.KEY_USE_SYSTEM_FONT, true).commit();
        assertTrue(ThemeUtils.useSystemFont(mContext));
    }

    @Test
    public void testToCssHexColor() {
        assertEquals("#1565C0", ThemeUtils.toCssHexColor(0xFF1565C0));
        assertEquals("#000000", ThemeUtils.toCssHexColor(0x00000000));
        assertEquals("#5AA03D", ThemeUtils.toCssHexColor(0x805AA03D));
    }

    @Test
    public void testGetNotificationColorFollowsScheme() {
        assertEquals(R.color.octodroid,
                ThemeUtils.getNotificationColorResId(ThemeUtils.getColorScheme(mContext)));
        assertEquals(R.color.octodroid, ThemeUtils.getNotificationColorResId(null));
        assertEquals(R.color.octodroid, ThemeUtils.getNotificationColorResId("unknown"));

        mPrefs.edit().putString(SettingsFragment.KEY_COLOR_SCHEME, ThemeUtils.SCHEME_BLUE).commit();
        assertEquals(R.color.scheme_blue_primary,
                ThemeUtils.getNotificationColorResId(ThemeUtils.getColorScheme(mContext)));
        assertEquals(R.color.scheme_indigo_primary,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_INDIGO));
        assertEquals(R.color.scheme_teal_primary,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_TEAL));
        assertEquals(R.color.scheme_purple_primary,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_PURPLE));
        assertEquals(R.color.scheme_red_primary,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_RED));
        assertEquals(R.color.scheme_orange_primary,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_ORANGE));
        assertEquals(R.color.scheme_pink_primary,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_PINK));
        assertEquals(R.color.scheme_monochrome_primary,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_MONOCHROME));
        assertEquals(R.color.scheme_pure_black_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_PURE_BLACK));
        assertEquals(R.color.scheme_gruvbox_material_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_GRUVBOX_MATERIAL));
        assertEquals(R.color.scheme_catppuccin_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_CATPPUCCIN));
        assertEquals(R.color.scheme_everforest_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_EVERFOREST));
        assertEquals(R.color.scheme_tokyo_night_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_TOKYO_NIGHT));
        assertEquals(R.color.scheme_nord_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_NORD));
        assertEquals(R.color.scheme_dracula_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_DRACULA));
        assertEquals(R.color.scheme_solarized_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_SOLARIZED));
        assertEquals(R.color.scheme_rose_pine_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_ROSE_PINE));
        assertEquals(R.color.scheme_one_dark_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_ONE_DARK));
        assertEquals(R.color.scheme_kanagawa_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_KANAGAWA));
        assertEquals(R.color.scheme_monokai_accent,
                ThemeUtils.getNotificationColorResId(ThemeUtils.SCHEME_MONOKAI));
    }
}
