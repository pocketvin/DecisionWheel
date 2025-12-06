package com.example.decisionwheel.ui.more;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.LanguageManager;
import com.example.decisionwheel.data.OptionsRepository;
import com.example.decisionwheel.data.model.Category;
import com.example.decisionwheel.ui.wheel.CategoryWheelActivity;

import java.util.List;

public class MoreCategoriesActivity extends AppCompatActivity {

    private RecyclerView rvMore;
    private EditText etNewCategory;
    private MoreCategoriesAdapter adapter;
    private List<Category> categories;

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LanguageManager.applyLanguage(newBase));
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_more_categories);

        TextView tvTitle = findViewById(R.id.tv_title);
        rvMore = findViewById(R.id.rv_more_categories);
        etNewCategory = findViewById(R.id.et_new_category);
        Button btnAdd = findViewById(R.id.btn_add_category);
        Button btnBack = findViewById(R.id.btn_back);

        tvTitle.setText(getString(R.string.more_categories_title));
        etNewCategory.setHint(getString(R.string.hint_new_category));
        btnAdd.setText(getString(R.string.btn_add_category));
        btnBack.setText(getString(R.string.btn_back));

        rvMore.setLayoutManager(new LinearLayoutManager(this));

        categories = OptionsRepository.getInstance().getAllCategories();

        adapter = new MoreCategoriesAdapter(categories, new MoreCategoriesAdapter.Listener() {
            @Override
            public void onCategoryClick(Category category) {
                openCategoryWheel(category);
            }

            @Override
            public void onRename(Category category) {
                showRenameDialog(category);
            }

            @Override
            public void onDelete(Category category) {
                showDeleteDialog(category);
            }

            @Override
            public void onToggleHome(Category category, boolean shown) {
                OptionsRepository.getInstance()
                        .setCategoryShownOnHome(category.getName(), shown);
            }
        });
        rvMore.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> addNewCategory());
        btnBack.setOnClickListener(v -> finish());
    }

    private void addNewCategory() {
        String name = etNewCategory.getText().toString().trim();
        if (TextUtils.isEmpty(name)) {
            return;
        }
        boolean ok = OptionsRepository.getInstance().addCategory(name);
        if (ok) {
            categories.clear();
            categories.addAll(OptionsRepository.getInstance().getAllCategories());
            adapter.notifyDataSetChanged();
            etNewCategory.setText("");
        }
    }

    private void showRenameDialog(Category category) {
        // 用“显示名称”（中英文映射后）作为初始文本
        String displayName = getDisplayName(this, category.getName());

        EditText input = new EditText(this);
        input.setText(displayName);
        input.setSelection(input.getText().length());

        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_rename_category)
                .setView(input)
                .setPositiveButton(R.string.btn_save, (dialog, which) -> {
                    String newName = input.getText().toString().trim();
                    if (TextUtils.isEmpty(newName)) {
                        return;
                    }
                    // 这里用旧的内部 key 做匹配，保持数据一致
                    boolean ok = OptionsRepository.getInstance()
                            .renameCategory(category.getName(), newName);
                    if (ok) {
                        categories.clear();
                        categories.addAll(OptionsRepository.getInstance().getAllCategories());
                        adapter.notifyDataSetChanged();
                    }
                })
                .setNegativeButton(R.string.btn_cancel, null)
                .show();
    }

    private void showDeleteDialog(Category category) {
        String displayName = getDisplayName(this, category.getName());

        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_delete_category_title)
                .setMessage(getString(R.string.dialog_delete_category_message, displayName))
                .setPositiveButton(R.string.btn_delete, (dialog, which) -> {
                    OptionsRepository.getInstance().deleteCategory(category.getName());
                    categories.clear();
                    categories.addAll(OptionsRepository.getInstance().getAllCategories());
                    adapter.notifyDataSetChanged();
                })
                .setNegativeButton(R.string.btn_cancel, null)
                .show();
    }

    private void openCategoryWheel(Category category) {
        Context ctx = MoreCategoriesActivity.this;
        Intent intent = new Intent(ctx, CategoryWheelActivity.class);
        intent.putExtra("category_name", category.getName());
        ctx.startActivity(intent);
    }

    /**
     * 根据内部 name 映射到当前语言下的显示名称
     */
    private String getDisplayName(Context context, String rawName) {
        if (OptionsRepository.CATEGORY_FOOD.equals(rawName)) {
            return context.getString(R.string.category_food);
        }
        if (OptionsRepository.CATEGORY_MILK_TEA.equals(rawName)) {
            return context.getString(R.string.category_milk_tea);
        }
        if (OptionsRepository.CATEGORY_FUN.equals(rawName)) {
            return context.getString(R.string.category_fun);
        }
        if (OptionsRepository.CATEGORY_TRAVEL.equals(rawName)) {
            return context.getString(R.string.category_travel);
        }
        if (OptionsRepository.CATEGORY_MOVIE.equals(rawName)) {
            return context.getString(R.string.category_movie);
        }
        if (OptionsRepository.CATEGORY_COLOR.equals(rawName)) {
            return context.getString(R.string.category_color);
        }
        if (OptionsRepository.CATEGORY_BOOKS.equals(rawName)) {
            return context.getString(R.string.category_books);
        }
        if (OptionsRepository.CATEGORY_ZODIAC.equals(rawName)) {
            return context.getString(R.string.category_zodiac);
        }
        if (OptionsRepository.CATEGORY_SPORTS.equals(rawName)) {
            return context.getString(R.string.category_sports);
        }
        if (OptionsRepository.CATEGORY_TIME.equals(rawName)) {
            return context.getString(R.string.category_time);
        }
        // 用户自定义 / 已经重命名过的类别：直接显示原文
        return rawName;
    }
}
