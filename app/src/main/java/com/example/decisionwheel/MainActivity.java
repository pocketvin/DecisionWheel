package com.example.decisionwheel;

import android.content.Context;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.decisionwheel.data.LanguageManager;
import com.example.decisionwheel.ui.history.HistoryFragment;
import com.example.decisionwheel.ui.randomnumber.RandomNumberFragment;
import com.example.decisionwheel.ui.settings.SettingsFragment;
import com.example.decisionwheel.ui.wheel.WheelFragment;

public class MainActivity extends AppCompatActivity {

    private Button btnTabWheel;
    private Button btnTabNumber;
    private Button btnTabHistory;
    private Button btnTabSettings;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LanguageManager.applyLanguage(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnTabWheel = findViewById(R.id.btn_tab_wheel);
        btnTabNumber = findViewById(R.id.btn_tab_number);
        btnTabHistory = findViewById(R.id.btn_tab_history);
        btnTabSettings = findViewById(R.id.btn_tab_settings);

        btnTabWheel.setOnClickListener(v -> switchToWheel());
        btnTabNumber.setOnClickListener(v -> switchToNumber());
        btnTabHistory.setOnClickListener(v -> switchToHistory());
        btnTabSettings.setOnClickListener(v -> switchToSettings());

        if (savedInstanceState == null) {
            switchToWheel();
        }
    }

    private void switchFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void clearButtonState() {
        btnTabWheel.setEnabled(true);
        btnTabNumber.setEnabled(true);
        btnTabHistory.setEnabled(true);
        btnTabSettings.setEnabled(true);
    }

    private void switchToWheel() {
        clearButtonState();
        btnTabWheel.setEnabled(false);
        switchFragment(new WheelFragment());
    }

    private void switchToNumber() {
        clearButtonState();
        btnTabNumber.setEnabled(false);
        switchFragment(new RandomNumberFragment());
    }

    private void switchToHistory() {
        clearButtonState();
        btnTabHistory.setEnabled(false);
        switchFragment(new HistoryFragment());
    }

    private void switchToSettings() {
        clearButtonState();
        btnTabSettings.setEnabled(false);
        switchFragment(new SettingsFragment());
    }
}
