package com.example.decisionwheel.ui.more;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.OptionsRepository;
import com.example.decisionwheel.data.model.Category;

import java.util.List;

public class MoreCategoriesAdapter extends RecyclerView.Adapter<MoreCategoriesAdapter.ViewHolder> {

    public interface Listener {
        void onCategoryClick(Category category);
        void onRename(Category category);
        void onDelete(Category category);
        void onToggleHome(Category category, boolean shown);
    }

    private final List<Category> data;
    private final Listener listener;

    public MoreCategoriesAdapter(List<Category> data, Listener listener) {
        this.data = data;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MoreCategoriesAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_more_category, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MoreCategoriesAdapter.ViewHolder holder, int position) {
        Category c = data.get(position);
        Context ctx = holder.itemView.getContext();

        String displayName = getDisplayName(ctx, c.getName());
        holder.tvName.setText(displayName);

        holder.cbShown.setOnCheckedChangeListener(null);
        holder.cbShown.setChecked(c.isShownOnHome());
        holder.cbShown.setOnCheckedChangeListener((buttonView, isChecked) -> {
            c.setShownOnHome(isChecked);
            if (listener != null) {
                listener.onToggleHome(c, isChecked);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCategoryClick(c);
            }
        });

        holder.btnRename.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRename(c);
            }
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(c);
            }
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;
        CheckBox cbShown;
        ImageButton btnRename;
        ImageButton btnDelete;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_category_name);
            cbShown = itemView.findViewById(R.id.cb_shown);
            btnRename = itemView.findViewById(R.id.btn_rename);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
    }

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
        // 用户自定义 / 重命名类别：直接显示原文
        return rawName;
    }
}
