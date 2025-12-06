package com.example.decisionwheel.ui.history;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.HistoryRepository;
import com.example.decisionwheel.data.model.HistoryRecord;

import java.util.ArrayList;
import java.util.List;

public class HistoryFragment extends Fragment {

    private HistoryAdapter adapter;
    private final List<HistoryRecord> data = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_history, container, false);

        RecyclerView rv = root.findViewById(R.id.rv_history);
        Button btnClear = root.findViewById(R.id.btn_clear_history);

        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new HistoryAdapter(data);
        rv.setAdapter(adapter);

        btnClear.setText(getString(R.string.history_clear));
        btnClear.setOnClickListener(v -> {
            HistoryRepository.getInstance(requireContext()).clear();
            refreshData();
        });

        return root;
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshData();
    }

    private void refreshData() {
        data.clear();
        data.addAll(HistoryRepository.getInstance(requireContext()).getAll());
        adapter.notifyDataSetChanged();
    }
}
