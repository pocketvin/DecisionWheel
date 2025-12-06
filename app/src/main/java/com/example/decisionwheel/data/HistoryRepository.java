package com.example.decisionwheel.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.decisionwheel.data.model.HistoryRecord;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HistoryRepository {

    private static final String PREF_NAME = "history_prefs";
    private static final String KEY_LIST = "history_list";

    private static HistoryRepository instance;

    private final SharedPreferences prefs;
    private final List<HistoryRecord> records = new ArrayList<>();

    public static synchronized HistoryRepository getInstance(Context context) {
        if (instance == null) {
            instance = new HistoryRepository(context.getApplicationContext());
        }
        return instance;
    }

    private HistoryRepository(Context appContext) {
        prefs = appContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        load();
    }

    public List<HistoryRecord> getAll() {
        return Collections.unmodifiableList(records);
    }

    public void clear() {
        records.clear();
        save();
    }

    /**
     * 统一新增“转盘”历史：
     * type = Wheel
     * category = 当前语言下的类别名（如“美食”/“Food”）
     * result = 抽中的选项文本（如“火锅”/“Hotpot”）
     */
    public void addWheel(String categoryDisplayName, String optionLabel) {
        HistoryRecord record = new HistoryRecord(
                HistoryRecord.TYPE_WHEEL,
                categoryDisplayName,
                optionLabel,
                System.currentTimeMillis()
        );
        records.add(0, record);
        save();
    }

    /**
     * 统一新增“随机数”历史：
     * type = Number
     * category = ""（可空）
     * result = 具体数字（String）
     */
    public void addNumber(int value) {
        HistoryRecord record = new HistoryRecord(
                HistoryRecord.TYPE_NUMBER,
                "",
                String.valueOf(value),
                System.currentTimeMillis()
        );
        records.add(0, record);
        save();
    }

    private void load() {
        records.clear();
        String json = prefs.getString(KEY_LIST, null);
        if (json == null || json.isEmpty()) return;

        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                String type = obj.optString("type");
                String category = obj.optString("category");
                String result = obj.optString("result");
                long ts = obj.optLong("ts");
                records.add(new HistoryRecord(type, category, result, ts));
            }
        } catch (JSONException e) {
            records.clear();
        }
    }

    private void save() {
        JSONArray array = new JSONArray();
        for (HistoryRecord r : records) {
            JSONObject obj = new JSONObject();
            try {
                obj.put("type", r.getType());
                obj.put("category", r.getCategory());
                obj.put("result", r.getResult());
                obj.put("ts", r.getTimestamp());
                array.put(obj);
            } catch (JSONException ignored) {
            }
        }
        prefs.edit().putString(KEY_LIST, array.toString()).apply();
    }
}
