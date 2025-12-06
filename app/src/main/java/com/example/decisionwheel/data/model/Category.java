package com.example.decisionwheel.data.model;

public class Category {

    private String name;          // 内部名称 + 显示名称（用户可以修改）
    private boolean shownOnHome;  // 是否显示在首页

    public Category(String name, boolean shownOnHome) {
        this.name = name;
        this.shownOnHome = shownOnHome;
    }

    public String getName() {
        return name;
    }

    public boolean isShownOnHome() {
        return shownOnHome;
    }

    public void setShownOnHome(boolean shownOnHome) {
        this.shownOnHome = shownOnHome;
    }

    public void setName(String name) {
        this.name = name;
    }
}
