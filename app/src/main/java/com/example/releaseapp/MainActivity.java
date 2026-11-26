package com.example.releaseapp;


import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private int count = 0;
    private TextView tvCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            count = savedInstanceState.getInt("count", 0);
        }

        TextView tvVersion = findViewById(R.id.tvVersion);
        TextView tvApi = findViewById(R.id.tvApi);
        tvCount = findViewById(R.id.tvCount);
        Button btnClick = findViewById(R.id.btnClick);
        Button btnReset = findViewById(R.id.btnReset);

        tvVersion.setText("Version: " + BuildConfig.VERSION_NAME);
        tvApi.setText("API: " + BuildConfig.BASE_URL);
        updateCount();

        btnClick.setOnClickListener(v -> {
            count++;
            updateCount();
        });

        btnReset.setOnClickListener(v -> {
            count = 0;
            updateCount();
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