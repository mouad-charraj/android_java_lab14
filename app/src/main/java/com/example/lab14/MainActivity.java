package com.example.lab14;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;

import com.example.lab14.cache.CacheStore_mouad;
import com.example.lab14.external.ExternalAppFilesStore_mouad;
import com.example.lab14.files.InternalTextStore_mouad;
import com.example.lab14.files.StudentsJsonStore_mouad;
import com.example.lab14.model.Student_mouad;
import com.example.lab14.prefs.AppPrefs_mouad;
import com.example.lab14.prefs.SecurePrefs_mouad;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * Réalisé par CHARRAJ Mouad aka ZERO-XR7
 */
public class MainActivity extends AppCompatActivity {

    private final List<String> langs_mouad = Arrays.asList("fr", "en", "ar");

    private EditText etName_mouad;
    private EditText etToken_mouad;
    private Spinner spLang_mouad;
    private SwitchCompat swDark_mouad;
    private TextView tvResult_mouad;

    @Override
    protected void onCreate(Bundle savedInstanceState_mouad) {
        // 1. Appliquer le thème et la langue AVANT super.onCreate pour éviter les bugs visuels
        AppPrefs_mouad.Triple_mouad prefs = AppPrefs_mouad.load_mouad(this);
        
        if ("dark".equals(prefs.theme_mouad)) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
        
        updateLocale_mouad(prefs.lang_mouad);

        super.onCreate(savedInstanceState_mouad);
        setContentView(R.layout.activity_main);

        // Initialisation UI
        etName_mouad = findViewById(R.id.etName_mouad);
        etToken_mouad = findViewById(R.id.etToken_mouad);
        spLang_mouad = findViewById(R.id.spLang_mouad);
        swDark_mouad = findViewById(R.id.swDark_mouad);
        tvResult_mouad = findViewById(R.id.tvResult_mouad);

        // Spinner Setup
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, langs_mouad);
        spLang_mouad.setAdapter(adapter);

        // Remplissage initial
        etName_mouad.setText(prefs.name_mouad);
        swDark_mouad.setChecked("dark".equals(prefs.theme_mouad));
        spLang_mouad.setSelection(langs_mouad.indexOf(prefs.lang_mouad));

        // Listeners
        findViewById(R.id.btnSavePrefs_mouad).setOnClickListener(v -> savePrefs_mouad());
        findViewById(R.id.btnLoadPrefs_mouad).setOnClickListener(v -> loadPrefsToUi_mouad());
        findViewById(R.id.btnSaveJson_mouad).setOnClickListener(v -> saveJsonFile_mouad());
        findViewById(R.id.btnLoadJson_mouad).setOnClickListener(v -> loadJsonFile_mouad());
        findViewById(R.id.btnExport_mouad).setOnClickListener(v -> exportFile_mouad());
        findViewById(R.id.btnClear_mouad).setOnClickListener(v -> clearAll_mouad());
    }

    private void updateLocale_mouad(String lang) {
        Locale locale = new Locale(lang);
        Locale.setDefault(locale);
        Resources res = getResources();
        Configuration config = res.getConfiguration();
        config.setLocale(locale);
        res.updateConfiguration(config, res.getDisplayMetrics());
    }

    private void savePrefs_mouad() {
        String name = etName_mouad.getText().toString().trim();
        String lang = langs_mouad.get(spLang_mouad.getSelectedItemPosition());
        boolean isDark = swDark_mouad.isChecked();
        String theme = isDark ? "dark" : "light";

        // Sauvegarde locale
        AppPrefs_mouad.save_mouad(this, name, lang, theme);

        // Sauvegarde chiffrée (Token)
        String token = etToken_mouad.getText().toString();
        if (!token.isEmpty()) {
            try {
                SecurePrefs_mouad.saveToken_mouad(this, token);
            } catch (Exception e) {
                Toast.makeText(this, "Erreur chiffrement", Toast.LENGTH_SHORT).show();
            }
        }

        tvResult_mouad.setText("✅ Préférences sauvegardées.\nRelancez ou ré-appuyez pour voir les changements.");
        
        // Appliquer immédiatement et redémarrer l'activité pour la langue/thème
        if (isDark) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
        recreate();
    }

    private void loadPrefsToUi_mouad() {
        AppPrefs_mouad.Triple_mouad triple = AppPrefs_mouad.load_mouad(this);
        try {
            String token = SecurePrefs_mouad.loadToken_mouad(this);
            tvResult_mouad.setText("📥 Chargé :\nNom: " + triple.name_mouad + 
                "\nLangue: " + triple.lang_mouad + 
                "\nToken déchiffré: " + (token.isEmpty() ? "(vide)" : token));
        } catch (Exception e) {
            tvResult_mouad.setText("Erreur lecture token");
        }
    }

    private void saveJsonFile_mouad() {
        String inputName = etName_mouad.getText().toString().trim();
        if (inputName.isEmpty()) inputName = "Utilisateur Inconnu";

        List<Student_mouad> list = Arrays.asList(
                new Student_mouad(1, inputName, 22),
                new Student_mouad(2, "ZERO-XR7", 25)
        );
        try {
            StudentsJsonStore_mouad.save_mouad(this, list);
            InternalTextStore_mouad.writeUtf8_mouad(this, "note_mouad.txt", "Dernière sauvegarde par: " + inputName);
            tvResult_mouad.setText("✅ JSON sauvegardé avec le nom: " + inputName);
        } catch (Exception e) {
            tvResult_mouad.setText("Erreur JSON save");
        }
    }

    private void loadJsonFile_mouad() {
        List<Student_mouad> list = StudentsJsonStore_mouad.load_mouad(this);
        if (list.isEmpty()) {
            tvResult_mouad.setText("❌ Aucun JSON trouvé.");
            return;
        }
        StringBuilder sb = new StringBuilder("📁 Contenu JSON :\n");
        for (Student_mouad s : list) {
            sb.append("- ").append(s.name_mouad).append(" (Age: ").append(s.age_mouad).append(")\n");
        }
        tvResult_mouad.setText(sb.toString());
    }

    private void exportFile_mouad() {
        try {
            String content = "Export par Mouad\nUtilisateur: " + etName_mouad.getText();
            String path = ExternalAppFilesStore_mouad.write_mouad(this, "export_mouad.txt", content);
            tvResult_mouad.setText("🚀 Exporté vers :\n" + path);
        } catch (Exception e) {
            tvResult_mouad.setText("Erreur export");
        }
    }

    private void clearAll_mouad() {
        AppPrefs_mouad.clear_mouad(this);
        try { SecurePrefs_mouad.clear_mouad(this); } catch (Exception ignored) {}
        StudentsJsonStore_mouad.delete_mouad(this);
        CacheStore_mouad.purge_mouad(this);
        
        etName_mouad.setText("");
        etToken_mouad.setText("");
        swDark_mouad.setChecked(false);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        
        tvResult_mouad.setText("🗑️ Tout est propre.");
        recreate();
    }
}