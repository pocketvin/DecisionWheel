package com.example.decisionwheel.data.model;

public class OptionItem {

    private String categoryName;
    private String label;
    private boolean enabled;

    public OptionItem(String categoryName, String label, boolean enabled) {
        this.categoryName = categoryName;
        this.label = label;
        this.enabled = enabled;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String newName) {
        this.categoryName = newName;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String newLabel) {
        this.label = newLabel;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
