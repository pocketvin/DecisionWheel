package com.example.decisionwheel.ui.randomnumber;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.HistoryRepository;

import java.util.Random;

public class RandomNumberFragment extends Fragment {

    private EditText etMin;
    private EditText etMax;
    private TextView tvResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_random_number, container, false);

        etMin = root.findViewById(R.id.et_min);
        etMax = root.findViewById(R.id.et_max);
        tvResult = root.findViewById(R.id.tv_result);
        Button btnGenerate = root.findViewById(R.id.btn_generate);

        btnGenerate.setText(getString(R.string.random_generate));
        tvResult.setText(getString(R.string.random_result_placeholder));

        btnGenerate.setOnClickListener(v -> generateRandom());

        return root;
    }

    private void generateRandom() {
        if (etMin == null || etMax == null || tvResult == null) return;

        String minStr = etMin.getText().toString().trim();
        String maxStr = etMax.getText().toString().trim();

        if (TextUtils.isEmpty(minStr) || TextUtils.isEmpty(maxStr)) {
            return;
        }

        int min;
        int max;
        try {
            min = Integer.parseInt(minStr);
            max = Integer.parseInt(maxStr);
        } catch (NumberFormatException e) {
            return;
        }

        if (min > max) {
            return;
        }

        int value = new Random().nextInt(max - min + 1) + min;

        tvResult.setText(getString(R.string.random_result_value, value));

        HistoryRepository.getInstance(requireContext())
                .addNumber(value);
    }
}
