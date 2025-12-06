package com.example.decisionwheel.ui.wheel;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.OptionsRepository;
import com.example.decisionwheel.data.model.Category;
import com.example.decisionwheel.ui.more.MoreCategoriesActivity;

public class WheelFragment extends Fragment {

    private CategoryButtonAdapter adapter;

    public WheelFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_wheel, container, false);

        TextView tvTitle = root.findViewById(R.id.tv_wheel_title);
        tvTitle.setText(getString(R.string.wheel_title));

        RecyclerView rv = root.findViewById(R.id.rv_categories);
        Button btnMore = root.findViewById(R.id.btn_more_categories);

        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new CategoryButtonAdapter(
                OptionsRepository.getInstance().getHomeCategories(),
                this::openCategoryWheel
        );
        rv.setAdapter(adapter);

        btnMore.setText(getString(R.string.more_categories));
        btnMore.setOnClickListener(v -> openMoreCategories());

        return root;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.setItems(OptionsRepository.getInstance().getHomeCategories());
        }
    }

    private void openCategoryWheel(Category category) {
        Context ctx = requireContext();
        Intent intent = new Intent(ctx, CategoryWheelActivity.class);
        intent.putExtra("category_name", category.getName());
        ctx.startActivity(intent);
    }

    private void openMoreCategories() {
        Context ctx = requireContext();
        Intent intent = new Intent(ctx, MoreCategoriesActivity.class);
        ctx.startActivity(intent);
    }
}
