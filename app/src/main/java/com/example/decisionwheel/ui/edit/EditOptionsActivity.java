package com.example.decisionwheel.ui.edit;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.LanguageManager;
import com.example.decisionwheel.data.OptionsRepository;
import com.example.decisionwheel.data.model.OptionItem;

import java.util.ArrayList;
import java.util.List;

public class EditOptionsActivity extends AppCompatActivity {

    private static final String EXTRA_CATEGORY = "category_name";

    private String categoryName;
    private EditText etNewOption;
    private EditOptionsAdapter adapter;

    public static Intent newIntent(Context context, String categoryName) {
        Intent intent = new Intent(context, EditOptionsActivity.class);
        intent.putExtra(EXTRA_CATEGORY, categoryName);
        return intent;
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LanguageManager.applyLanguage(newBase));
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_options);

        categoryName = getIntent().getStringExtra(EXTRA_CATEGORY);
        if (categoryName == null) {
            categoryName = "";
        }

        TextView tvTitle = findViewById(R.id.tv_edit_title);
        etNewOption = findViewById(R.id.et_new_option);
        Button btnAdd = findViewById(R.id.btn_add_option);
        Button btnSave = findViewById(R.id.btn_save_options);
        RecyclerView rv = findViewById(R.id.rv_options);

        tvTitle.setText(getString(R.string.edit_title_prefix, categoryName));
        etNewOption.setHint(getString(R.string.edit_placeholder_new_option));
        btnAdd.setText(getString(R.string.btn_add));
        btnSave.setText(getString(R.string.btn_save));

        List<OptionItem> items = new ArrayList<>(OptionsRepository.getInstance()
                .getOptionsForCategory(categoryName));

        adapter = new EditOptionsAdapter(items);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String text = etNewOption.getText().toString().trim();
            if (!text.isEmpty()) {
                items.add(new OptionItem(categoryName, text, true));
                adapter.notifyItemInserted(items.size() - 1);
                etNewOption.setText("");
            }
        });

        btnSave.setOnClickListener(v -> {
            OptionsRepository.getInstance().replaceOptionsForCategory(categoryName, items);
            finish();
        });
    }
}
