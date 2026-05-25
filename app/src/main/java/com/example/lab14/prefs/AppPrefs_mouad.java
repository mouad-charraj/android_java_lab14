package com.example.lab14.prefs;

import android.content.Context;
import android.content.SharedPreferences;

public final class AppPrefs_mouad {
    private static final String PREF_NAME_mouad = "app_prefs_mouad";
    private static final String KEY_NAME_mouad = "name_mouad";
    private static final String KEY_LANG_mouad = "lang_mouad";
    private static final String KEY_THEME_mouad = "theme_mouad";

    public static class Triple_mouad {
        public final String name_mouad;
        public final String lang_mouad;
        public final String theme_mouad;

        public Triple_mouad(String name_mouad, String lang_mouad, String theme_mouad) {
            this.name_mouad = name_mouad;
            this.lang_mouad = lang_mouad;
            this.theme_mouad = theme_mouad;
        }
    }

    public static void save_mouad(Context context_mouad, String name_mouad, String lang_mouad, String theme_mouad) {
        SharedPreferences prefs_mouad = context_mouad.getSharedPreferences(PREF_NAME_mouad, Context.MODE_PRIVATE);
        prefs_mouad.edit()
                .putString(KEY_NAME_mouad, name_mouad)
                .putString(KEY_LANG_mouad, lang_mouad)
                .putString(KEY_THEME_mouad, theme_mouad)
                .apply();
    }

    public static Triple_mouad load_mouad(Context context_mouad) {
        SharedPreferences prefs_mouad = context_mouad.getSharedPreferences(PREF_NAME_mouad, Context.MODE_PRIVATE);
        return new Triple_mouad(
                prefs_mouad.getString(KEY_NAME_mouad, ""),
                prefs_mouad.getString(KEY_LANG_mouad, "fr"),
                prefs_mouad.getString(KEY_THEME_mouad, "light")
        );
    }

    public static void clear_mouad(Context context_mouad) {
        context_mouad.getSharedPreferences(PREF_NAME_mouad, Context.MODE_PRIVATE).edit().clear().apply();
    }
}