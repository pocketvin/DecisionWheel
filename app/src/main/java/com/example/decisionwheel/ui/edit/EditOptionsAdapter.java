package com.example.decisionwheel.ui.edit;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.model.OptionItem;
import com.example.decisionwheel.ui.wheel.CategoryWheelActivity;

import java.util.List;

public class EditOptionsAdapter extends RecyclerView.Adapter<EditOptionsAdapter.ViewHolder> {

    public interface OnItemChangeListener {
        void onToggleEnabled(OptionItem item, boolean enabled);
        void onDelete(OptionItem item);
    }

    private final List<OptionItem> data;
    private final OnItemChangeListener listener;

    // 兼容旧代码的构造函数：只传列表
    public EditOptionsAdapter(List<OptionItem> data) {
        this(data, null);
    }

    // 新构造函数：支持传入监听器
    public EditOptionsAdapter(List<OptionItem> data, OnItemChangeListener listener) {
        this.data = data;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_option_edit, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        OptionItem item = data.get(position);
        Context ctx = holder.itemView.getContext();

        // 使用 CategoryWheelActivity 的映射函数，把内部英文 label 映射为当前语言展示文本
        String displayLabel = CategoryWheelActivity.getOptionDisplayLabel(
                ctx,
                item.getCategoryName(),
                item.getLabel()
        );
        holder.tvLabel.setText(displayLabel);

        holder.cbEnabled.setOnCheckedChangeListener(null); // 先清空旧监听，避免复用时重复触发
        holder.cbEnabled.setChecked(item.isEnabled());

        holder.cbEnabled.setOnCheckedChangeListener((buttonView, isChecked) -> {
            item.setEnabled(isChecked);
            if (listener != null) {
                listener.onToggleEnabled(item, isChecked);
            }
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvLabel;
        CheckBox cbEnabled;
        Button btnDelete;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLabel = itemView.findViewById(R.id.tv_label);
            cbEnabled = itemView.findViewById(R.id.cb_enabled);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
    }
}
