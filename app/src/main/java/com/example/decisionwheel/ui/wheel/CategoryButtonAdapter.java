package com.example.decisionwheel.ui.wheel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.OptionsRepository;
import com.example.decisionwheel.data.model.Category;

import java.util.ArrayList;
import java.util.List;

public class CategoryButtonAdapter extends RecyclerView.Adapter<CategoryButtonAdapter.ViewHolder> {

    public interface OnCategoryClickListener {
        void onCategoryClick(Category category);
    }

    private final OnCategoryClickListener listener;
    private final List<Category> items = new ArrayList<>();

    public CategoryButtonAdapter(List<Category> data, OnCategoryClickListener listener) {
        if (data != null) {
            items.addAll(data);
        }
        this.listener = listener;
    }

    public void setItems(List<Category> newItems) {
        items.clear();
        if (newItems != null) {
            items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CategoryButtonAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_category_button, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryButtonAdapter.ViewHolder holder, int position) {
        Category c = items.get(position);
        Context ctx = holder.itemView.getContext();

        String displayName = getDisplayName(ctx, c.getName());
        holder.tvName.setText(displayName);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCategoryClick(c);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_category_name);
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
        // 用户自定义/重命名的类别，直接用原文
        return rawName;
    }
}
