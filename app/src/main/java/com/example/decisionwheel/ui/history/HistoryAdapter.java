package com.example.decisionwheel.ui.history;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.model.HistoryRecord;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {

    private final List<HistoryRecord> data;

    public HistoryAdapter(List<HistoryRecord> list) {
        this.data = list;
    }

    @NonNull
    @Override
    public HistoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_history_record, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryAdapter.ViewHolder holder, int position) {
        HistoryRecord record = data.get(position);

        String typeLabel = getTypeLabel(holder.itemView.getContext(), record.getType());

        // 如果是转盘类型，在类型后面加上类别名（比如 美食）
        String typeText = typeLabel;
        if (HistoryRecord.TYPE_WHEEL.equals(record.getType())) {
            String category = record.getCategory();
            if (category != null && !category.isEmpty()) {
                typeText = typeLabel + " - " + category;
            }
        }

        holder.tvType.setText(
                holder.itemView.getContext().getString(R.string.history_type) + " " + typeText
        );
        holder.tvContent.setText(
                holder.itemView.getContext().getString(R.string.history_content) + " " + record.getResult()
        );
        holder.tvTime.setText(
                holder.itemView.getContext().getString(R.string.history_time) + " " + formatTime(record.getTimestamp())
        );
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvType, tvContent, tvTime;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvType = itemView.findViewById(R.id.tv_history_type);
            tvContent = itemView.findViewById(R.id.tv_history_content);
            tvTime = itemView.findViewById(R.id.tv_history_time);
        }
    }

    private String formatTime(long millis) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
                .format(new Date(millis));
    }

    private String getTypeLabel(android.content.Context context, String type) {
        if (HistoryRecord.TYPE_WHEEL.equals(type)) {
            return context.getString(R.string.history_type_wheel);
        } else if (HistoryRecord.TYPE_NUMBER.equals(type)) {
            return context.getString(R.string.history_type_number);
        } else {
            return type;
        }
    }
}
