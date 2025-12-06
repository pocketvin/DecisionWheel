package com.example.decisionwheel.data.model;

public class HistoryRecord {

    public static final String TYPE_WHEEL = "Wheel";
    public static final String TYPE_NUMBER = "Number";

    private final String type;        // Wheel / Number
    private final String category;    // e.g. "Eat", "Drink"
    private final String result;      // e.g. "Sushi", "7"
    private final long timestamp;

    public HistoryRecord(String type, String category, String result, long timestamp) {
        this.type = type;
        this.category = category;
        this.result = result;
        this.timestamp = timestamp;
    }

    public String getType() {
        return type;
    }

    public String getCategory() {
        return category;
    }

    public String getResult() {
        return result;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
