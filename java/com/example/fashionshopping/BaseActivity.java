package com.example.fashionshopping;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class BaseActivity extends AppCompatActivity {

    @Override
    protected void attachBaseContext(Context newBase) {
        SharedPreferences pref =
                newBase.getSharedPreferences("LANG_PREF", MODE_PRIVATE);

        String langCode = pref.getString("LANG", "en"); // default English
        Context context = updateLocale(newBase, langCode);
        super.attachBaseContext(context);
    }

    private Context updateLocale(Context context, String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);

        Configuration config = new Configuration();
        config.setLocale(locale);

        return context.createConfigurationContext(config);
    }
}
