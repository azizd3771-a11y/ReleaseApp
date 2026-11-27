package com.example.releaseapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.analytics.FirebaseAnalytics;

public class MainActivity extends AppCompatActivity {

    private int count = 0;
    private TextView tvCount;
    private FirebaseAnalytics analytics;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        analytics = FirebaseAnalytics.getInstance(this);

        if (savedInstanceState != null) {
            count = savedInstanceState.getInt("count", 0);
        }

        TextView tvVersion = findViewById(R.id.tvVersion);
        TextView tvApi = findViewById(R.id.tvApi);
        tvCount = findViewById(R.id.tvCount);
        Button btnClick = findViewById(R.id.btnClick);
        Button btnPlus5 = findViewById(R.id.btnPlus5);
        Button btnReset = findViewById(R.id.btnReset);
        Button btnCrash = findViewById(R.id.btnCrash);

        tvVersion.setText("Version: " + BuildConfig.VERSION_NAME);
        tvApi.setText("API: " + BuildConfig.BASE_URL);
        updateCount();

        // ЖӨНДЕУ 1.1.0: Test crash тек debug нұсқасында көрінеді
        if (!BuildConfig.DEBUG) {
            btnCrash.setVisibility(View.GONE);
        }

        btnClick.setOnClickListener(v -> {
            int percent = 100 / (3 - count); // ӘДЕЙІ БАГ (лаб үшін): 4-ші басқанда крэш
            count++;
            updateCount();
            analytics.logEvent("click_button", null);
        });

        // ЖАҢА ФУНКЦИЯ 1.1.0
        btnPlus5.setOnClickListener(v -> {
            count += 5;
            updateCount();
            analytics.logEvent("plus5_button", null);
        });

        btnReset.setOnClickListener(v -> {
            count = 0;
            updateCount();
            analytics.logEvent("reset_button", null);
        });

        btnCrash.setOnClickListener(v -> {
            throw new RuntimeException("Test crash for Crashlytics");
        });
    }

    private void updateCount() {
        tvCount.setText("Clicks: " + count);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("count", count);
    }
}