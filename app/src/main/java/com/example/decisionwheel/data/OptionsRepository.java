package com.example.decisionwheel.data;

import android.content.Context;
import android.text.TextUtils;

import com.example.decisionwheel.MyApp;
import com.example.decisionwheel.R;
import com.example.decisionwheel.data.model.Category;
import com.example.decisionwheel.data.model.OptionItem;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OptionsRepository {

    private static OptionsRepository instance;

    // 预设类别的内部名称常量（初始时使用）
    public static final String CATEGORY_FOOD      = "Food";
    public static final String CATEGORY_MILK_TEA  = "Milk tea";
    public static final String CATEGORY_FUN       = "Fun";
    public static final String CATEGORY_TRAVEL    = "Travel destination";
    public static final String CATEGORY_MOVIE     = "Movie genre";
    public static final String CATEGORY_COLOR     = "Color";

    public static final String CATEGORY_BOOKS     = "Books";
    public static final String CATEGORY_ZODIAC    = "Zodiac signs";
    public static final String CATEGORY_SPORTS    = "Sports";
    public static final String CATEGORY_TIME      = "Time";

    private final List<Category> allCategories = new ArrayList<>();
    private final Map<String, List<OptionItem>> optionsMap = new LinkedHashMap<>();

    public static OptionsRepository getInstance() {
        if (instance == null) {
            instance = new OptionsRepository(MyApp.getContext());
        }
        return instance;
    }

    private OptionsRepository(Context ctx) {
        initCategories();
        initDefaultOptions(ctx);
    }

    private void initCategories() {
        // 首页默认显示的 6 个
        allCategories.add(new Category(CATEGORY_FOOD, true));
        allCategories.add(new Category(CATEGORY_MILK_TEA, true));
        allCategories.add(new Category(CATEGORY_FUN, true));
        allCategories.add(new Category(CATEGORY_TRAVEL, true));
        allCategories.add(new Category(CATEGORY_MOVIE, true));
        allCategories.add(new Category(CATEGORY_COLOR, true));

        // 默认只在“更多类别”里显示的 4 个
        allCategories.add(new Category(CATEGORY_BOOKS, false));
        allCategories.add(new Category(CATEGORY_ZODIAC, false));
        allCategories.add(new Category(CATEGORY_SPORTS, false));
        allCategories.add(new Category(CATEGORY_TIME, false));
    }

    private void initDefaultOptions(Context ctx) {
        // 1) 美食
        List<OptionItem> food = new ArrayList<>();
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_hotpot), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_bbq), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_grilled_meat), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_buffet), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_sushi), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_western), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_fast_food), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_sichuan), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_hunan), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_xinjiang), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_cantonese_dim_sum), true));
        food.add(new OptionItem(CATEGORY_FOOD, ctx.getString(R.string.food_noodles), true));
        optionsMap.put(CATEGORY_FOOD, food);

        // 2) 奶茶
        List<OptionItem> milkTea = new ArrayList<>();
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_mixue), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_heytea), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_nayuki), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_coco), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_lelecha), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_chayan), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_chabaidao), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_guming), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_shuyi), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_yidiandian), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_qifentian), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_hushangayi), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_macau_imperial), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_gongcha), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_the_alley), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_tiger_sugar), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_koi), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_happy_lemon), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_auntea_jenny), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_kudi), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_luckin), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_pacific), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_starbucks), true));
        milkTea.add(new OptionItem(CATEGORY_MILK_TEA, ctx.getString(R.string.milk_tea_mstand), true));
        optionsMap.put(CATEGORY_MILK_TEA, milkTea);

        // 3) 玩乐
        List<OptionItem> fun = new ArrayList<>();
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_massage), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_spa_bath), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_ktv), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_script_killing), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_escape_room), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_private_cinema), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_internet_cafe), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_board_game_cafe), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_chess_cards), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_camping), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_bowling), true));
        fun.add(new OptionItem(CATEGORY_FUN, ctx.getString(R.string.fun_bar), true));
        optionsMap.put(CATEGORY_FUN, fun);

        // 4) 旅行
        List<OptionItem> travel = new ArrayList<>();
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_japan), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_hongkong), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_macau), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_thailand), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_singapore), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_korea), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_sanya), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_yunnan), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_beijing), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_shanghai), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_chengdu), true));
        travel.add(new OptionItem(CATEGORY_TRAVEL, ctx.getString(R.string.travel_chongqing), true));
        optionsMap.put(CATEGORY_TRAVEL, travel);

        // 5) 电影
        List<OptionItem> movie = new ArrayList<>();
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_action), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_comedy), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_romance), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_scifi), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_horror), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_thriller), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_animation), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_documentary), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_crime), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_adventure), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_fantasy), true));
        movie.add(new OptionItem(CATEGORY_MOVIE, ctx.getString(R.string.movie_family), true));
        optionsMap.put(CATEGORY_MOVIE, movie);

        // 6) 颜色
        List<OptionItem> colors = new ArrayList<>();
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_red), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_orange), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_yellow), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_green), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_cyan), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_blue), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_purple), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_pink), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_black), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_white), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_grey), true));
        colors.add(new OptionItem(CATEGORY_COLOR, ctx.getString(R.string.color_brown), true));
        optionsMap.put(CATEGORY_COLOR, colors);
    }

    // 首页显示的类别（根据 shownOnHome 动态变化）
    public List<Category> getHomeCategories() {
        List<Category> result = new ArrayList<>();
        for (Category c : allCategories) {
            if (c.isShownOnHome()) {
                result.add(c);
            }
        }
        return result;
    }

    // 全部类别（更多类别页使用）
    public List<Category> getAllCategories() {
        return new ArrayList<>(allCategories);
    }

    // 设置某个类别是否显示在首页
    public void setCategoryShownOnHome(String name, boolean shown) {
        for (Category c : allCategories) {
            if (TextUtils.equals(c.getName(), name)) {
                c.setShownOnHome(shown);
                break;
            }
        }
    }

    // 新增类别
    public boolean addCategory(String name) {
        if (TextUtils.isEmpty(name)) return false;
        for (Category c : allCategories) {
            if (TextUtils.equals(c.getName(), name)) {
                return false; // 已存在
            }
        }
        allCategories.add(new Category(name, false));
        optionsMap.put(name, new ArrayList<>());
        return true;
    }

    // 删除类别
    public void deleteCategory(String name) {
        if (TextUtils.isEmpty(name)) return;
        Category target = null;
        for (Category c : allCategories) {
            if (TextUtils.equals(c.getName(), name)) {
                target = c;
                break;
            }
        }
        if (target != null) {
            allCategories.remove(target);
        }
        optionsMap.remove(name);
    }

    // 重命名类别（会同时更新 options 的 categoryName）
    public boolean renameCategory(String oldName, String newName) {
        if (TextUtils.isEmpty(oldName) || TextUtils.isEmpty(newName)) return false;
        if (TextUtils.equals(oldName, newName)) return true;

        for (Category c : allCategories) {
            if (TextUtils.equals(c.getName(), newName)) {
                return false; // 新名字已存在
            }
        }

        for (Category c : allCategories) {
            if (TextUtils.equals(c.getName(), oldName)) {
                c.setName(newName);
                break;
            }
        }

        List<OptionItem> list = optionsMap.get(oldName);
        if (list != null) {
            optionsMap.remove(oldName);
            for (OptionItem item : list) {
                item.setCategoryName(newName);
            }
            optionsMap.put(newName, list);
        }
        return true;
    }

    public List<OptionItem> getOptionsForCategory(String categoryName) {
        List<OptionItem> list = optionsMap.get(categoryName);
        if (list == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(list);
    }

    public void replaceOptionsForCategory(String categoryName, List<OptionItem> newItems) {
        List<OptionItem> copy = new ArrayList<>(newItems);
        optionsMap.put(categoryName, copy);
    }
}
