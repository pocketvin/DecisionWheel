package com.example.decisionwheel.ui.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.LanguageManager;

public class SettingsFragment extends Fragment {

    public SettingsFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View root = inflater.inflate(R.layout.fragment_settings, container, false);

        RadioGroup group = root.findViewById(R.id.rg_language);
        RadioButton rbZh = root.findViewById(R.id.rb_zh);
        RadioButton rbEn = root.findViewById(R.id.rb_en);

        String current = LanguageManager.getLanguage(requireContext());
        if ("en".equals(current)) {
            rbEn.setChecked(true);
        } else {
            rbZh.setChecked(true);
        }

        group.setOnCheckedChangeListener((g, checkedId) -> {
            String lang = "zh";
            if (checkedId == R.id.rb_en) {
                lang = "en";
            }
            LanguageManager.setLanguage(requireContext(), lang);
            requireActivity().recreate();
        });

        return root;
    }
}
