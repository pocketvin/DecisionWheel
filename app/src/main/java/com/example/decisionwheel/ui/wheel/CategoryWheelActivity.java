package com.example.decisionwheel.ui.wheel;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.decisionwheel.R;
import com.example.decisionwheel.data.HistoryRepository;
import com.example.decisionwheel.data.LanguageManager;
import com.example.decisionwheel.data.OptionsRepository;
import com.example.decisionwheel.data.model.OptionItem;
import com.example.decisionwheel.ui.edit.EditOptionsActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CategoryWheelActivity extends AppCompatActivity implements WheelView.OnSpinCompleteListener {

    private String categoryName;
    private WheelView wheelView;
    private TextView tvTitle;
    private TextView tvResult;
    private Button btnSpin;
    private Button btnEdit;

    // 原始选项（包含 enabled 等信息）
    private final List<OptionItem> optionItems = new ArrayList<>();
    // 提供给 WheelView 的展示文本
    private final List<String> displayOptions = new ArrayList<>();

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LanguageManager.applyLanguage(newBase));
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_wheel);

        Button btnBack = findViewById(R.id.btn_back);
        tvTitle = findViewById(R.id.tv_title_category);
        wheelView = findViewById(R.id.wheel_view);
        tvResult = findViewById(R.id.tv_result);
        btnSpin = findViewById(R.id.btn_spin);
        btnEdit = findViewById(R.id.btn_edit_options);

        categoryName = getIntent().getStringExtra("category_name");
        if (categoryName == null) {
            categoryName = OptionsRepository.CATEGORY_FOOD;
        }

        tvTitle.setText(getCategoryDisplayName(this, categoryName));

        btnBack.setText(getString(R.string.btn_back));
        btnSpin.setText(getString(R.string.btn_spin));
        btnEdit.setText(getString(R.string.btn_edit_options));
        tvResult.setText(getString(R.string.result_label_empty));

        btnBack.setOnClickListener(v -> finish());

        btnSpin.setOnClickListener(v -> {
            if (displayOptions.isEmpty()) {
                tvResult.setText(getString(R.string.no_options));
                return;
            }
            wheelView.startSpin();
        });

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(this, EditOptionsActivity.class);
            intent.putExtra("category_name", categoryName);
            startActivity(intent);
        });

        wheelView.setOnSpinCompleteListener(this);

        // 首次加载选项
        loadOptions();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // 从编辑页返回时刷新选项
        loadOptions();
    }

    private void loadOptions() {
        optionItems.clear();
        optionItems.addAll(OptionsRepository.getInstance().getOptionsForCategory(categoryName));

        displayOptions.clear();
        Context ctx = this;
        for (OptionItem item : optionItems) {
            if (!item.isEnabled()) continue; // 只取勾选的
            String display = getOptionDisplayLabel(ctx, categoryName, item.getLabel());
            displayOptions.add(display);
        }

        wheelView.setOptions(displayOptions);
    }

    /**
     * 转盘结束的回调（来自 WheelView）
     */
    @Override
    public void onSpinComplete(int index, String label) {
        String text = (label != null) ? label : getString(R.string.no_options);
        tvResult.setText(getString(R.string.result_label_format, text));

        // 写入历史：类型=Wheel，类别=当前语言下名称，结果=抽中的文本
        HistoryRepository.getInstance(getApplicationContext())
                .addWheel(getCategoryDisplayName(this, categoryName), text);
    }

    // ============ 类别标题中英文映射 ============

    private static String getCategoryDisplayName(Context context, String rawName) {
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
        return rawName;
    }

    public static String getOptionDisplayLabel(Context context,
                                               String categoryName,
                                               String rawLabel) {
        if (rawLabel == null) return "";
        rawLabel = rawLabel.trim();

        // ========= 美食 FOOD =========
        if (OptionsRepository.CATEGORY_FOOD.equals(categoryName)) {

            if (matchesOption(context, rawLabel, R.string.food_hotpot,
                    "Hotpot", "Hot pot")) {
                return context.getString(R.string.food_hotpot);
            }

            if (matchesOption(context, rawLabel, R.string.food_bbq,
                    "BBQ", "Barbecue")) {
                return context.getString(R.string.food_bbq);
            }

            if (matchesOption(context, rawLabel, R.string.food_grilled_meat,
                    "Grilled meat", "Grill")) {
                return context.getString(R.string.food_grilled_meat);
            }

            if (matchesOption(context, rawLabel, R.string.food_buffet,
                    "Buffet", "All you can eat")) {
                return context.getString(R.string.food_buffet);
            }

            if (matchesOption(context, rawLabel, R.string.food_sushi,
                    "Sushi")) {
                return context.getString(R.string.food_sushi);
            }

            if (matchesOption(context, rawLabel, R.string.food_western,
                    "Western food", "Western")) {
                return context.getString(R.string.food_western);
            }

            if (matchesOption(context, rawLabel, R.string.food_fast_food,
                    "Fast food", "Fastfood")) {
                return context.getString(R.string.food_fast_food);
            }

            if (matchesOption(context, rawLabel, R.string.food_sichuan,
                    "Sichuan cuisine", "Sichuan")) {
                return context.getString(R.string.food_sichuan);
            }

            if (matchesOption(context, rawLabel, R.string.food_hunan,
                    "Hunan cuisine", "Hunan")) {
                return context.getString(R.string.food_hunan);
            }

            if (matchesOption(context, rawLabel, R.string.food_xinjiang,
                    "Xinjiang cuisine", "Xinjiang")) {
                return context.getString(R.string.food_xinjiang);
            }

            if (matchesOption(context, rawLabel, R.string.food_cantonese_dim_sum,
                    "Cantonese dim sum", "Dim sum", "Yum cha")) {
                return context.getString(R.string.food_cantonese_dim_sum);
            }

            if (matchesOption(context, rawLabel, R.string.food_noodles,
                    "Noodles", "Noodle shop")) {
                return context.getString(R.string.food_noodles);
            }
        }

        // ========= 奶茶 / 饮品 MILK TEA =========
        if (OptionsRepository.CATEGORY_MILK_TEA.equals(categoryName)) {

            if (matchesOption(context, rawLabel, R.string.milk_tea_mixue,
                    "Mixue", "Mixue Bingcheng")) {
                return context.getString(R.string.milk_tea_mixue);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_heytea,
                    "Heytea")) {
                return context.getString(R.string.milk_tea_heytea);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_nayuki,
                    "Nayuki")) {
                return context.getString(R.string.milk_tea_nayuki);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_coco,
                    "CoCo", "Coco", "CoCo Dukou", "CoCo都可")) {
                return context.getString(R.string.milk_tea_coco);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_lelecha,
                    "Lelecha")) {
                return context.getString(R.string.milk_tea_lelecha);
            }

            // 茶颜悦色：常见写法 Chayan Yuese / Cha Yan Yue Se
            if (matchesOption(context, rawLabel, R.string.milk_tea_chayan,
                    "Chayan Yuese", "Cha Yan Yue Se", "Chayan")) {
                return context.getString(R.string.milk_tea_chayan);
            }

            // 茶百道：Chabaidao / Cha Baidao
            if (matchesOption(context, rawLabel, R.string.milk_tea_chabaidao,
                    "Chabaidao", "Cha Baidao")) {
                return context.getString(R.string.milk_tea_chabaidao);
            }

            // 古茗：Guming / Gu Ming
            if (matchesOption(context, rawLabel, R.string.milk_tea_guming,
                    "Guming", "Gu Ming")) {
                return context.getString(R.string.milk_tea_guming);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_shuyi,
                    "Shuyi", "Shu Yi")) {
                return context.getString(R.string.milk_tea_shuyi);
            }

            // 一点点：Yidiandian / Yi Dian Dian
            if (matchesOption(context, rawLabel, R.string.milk_tea_yidiandian,
                    "Yidiandian", "Yi Dian Dian")) {
                return context.getString(R.string.milk_tea_yidiandian);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_qifentian,
                    "7 Fen Tian", "Qifentian", "7分甜")) {
                return context.getString(R.string.milk_tea_qifentian);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_hushangayi,
                    "Hushangayi")) {
                return context.getString(R.string.milk_tea_hushangayi);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_macau_imperial,
                    "Macau Imperial Tea", "Macau Imperial")) {
                return context.getString(R.string.milk_tea_macau_imperial);
            }

            // 贡茶：Gong cha / Gongcha
            if (matchesOption(context, rawLabel, R.string.milk_tea_gongcha,
                    "Gongcha", "Gong cha")) {
                return context.getString(R.string.milk_tea_gongcha);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_the_alley,
                    "The Alley")) {
                return context.getString(R.string.milk_tea_the_alley);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_tiger_sugar,
                    "Tiger Sugar")) {
                return context.getString(R.string.milk_tea_tiger_sugar);
            }

            // KOI Thé 等写法
            if (matchesOption(context, rawLabel, R.string.milk_tea_koi,
                    "KOI", "Koi", "KOI Thé", "KOI The")) {
                return context.getString(R.string.milk_tea_koi);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_happy_lemon,
                    "Happy Lemon")) {
                return context.getString(R.string.milk_tea_happy_lemon);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_auntea_jenny,
                    "AunTea Jenny", "Auntea Jenny")) {
                return context.getString(R.string.milk_tea_auntea_jenny);
            }

            // 库迪咖啡
            if (matchesOption(context, rawLabel, R.string.milk_tea_kudi,
                    "Kudi", "Kudi Coffee")) {
                return context.getString(R.string.milk_tea_kudi);
            }

            // 瑞幸咖啡
            if (matchesOption(context, rawLabel, R.string.milk_tea_luckin,
                    "Luckin", "Luckin Coffee")) {
                return context.getString(R.string.milk_tea_luckin);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_pacific,
                    "Pacific Coffee")) {
                return context.getString(R.string.milk_tea_pacific);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_starbucks,
                    "Starbucks")) {
                return context.getString(R.string.milk_tea_starbucks);
            }

            if (matchesOption(context, rawLabel, R.string.milk_tea_mstand,
                    "M Stand", "MStand")) {
                return context.getString(R.string.milk_tea_mstand);
            }
        }

        // ========= 玩乐 FUN =========
        if (OptionsRepository.CATEGORY_FUN.equals(categoryName)) {

            if (matchesOption(context, rawLabel, R.string.fun_massage,
                    "Massage")) {
                return context.getString(R.string.fun_massage);
            }

            // Spa / bath 这类写法
            if (matchesOption(context, rawLabel, R.string.fun_spa_bath,
                    "Spa", "Bath", "Spa / bath", "Spa bath")) {
                return context.getString(R.string.fun_spa_bath);
            }

            if (matchesOption(context, rawLabel, R.string.fun_ktv,
                    "KTV", "Karaoke")) {
                return context.getString(R.string.fun_ktv);
            }

            // 剧本杀 / Script murder game
            if (matchesOption(context, rawLabel, R.string.fun_script_killing,
                    "Script killing", "Script murder game", "Murder mystery", "Script")) {
                return context.getString(R.string.fun_script_killing);
            }

            if (matchesOption(context, rawLabel, R.string.fun_escape_room,
                    "Escape room", "Escape game")) {
                return context.getString(R.string.fun_escape_room);
            }

            if (matchesOption(context, rawLabel, R.string.fun_private_cinema,
                    "Private cinema")) {
                return context.getString(R.string.fun_private_cinema);
            }

            if (matchesOption(context, rawLabel, R.string.fun_internet_cafe,
                    "Internet cafe", "Net bar", "Cybercafe")) {
                return context.getString(R.string.fun_internet_cafe);
            }

            // Board game café 等
            if (matchesOption(context, rawLabel, R.string.fun_board_game_cafe,
                    "Board game cafe", "Board game café", "Board game")) {
                return context.getString(R.string.fun_board_game_cafe);
            }

            // Chess & cards / Mahjong
            if (matchesOption(context, rawLabel, R.string.fun_chess_cards,
                    "Chess & cards", "Chess & cards / Mahjong", "Mahjong", "Chess", "Cards")) {
                return context.getString(R.string.fun_chess_cards);
            }

            if (matchesOption(context, rawLabel, R.string.fun_camping,
                    "Camping")) {
                return context.getString(R.string.fun_camping);
            }

            if (matchesOption(context, rawLabel, R.string.fun_bowling,
                    "Bowling")) {
                return context.getString(R.string.fun_bowling);
            }

            if (matchesOption(context, rawLabel, R.string.fun_bar,
                    "Bar", "Pub")) {
                return context.getString(R.string.fun_bar);
            }
        }

        // ========= 旅行 TRAVEL =========
        if (OptionsRepository.CATEGORY_TRAVEL.equals(categoryName)) {

            if (matchesOption(context, rawLabel, R.string.travel_japan,
                    "Japan")) {
                return context.getString(R.string.travel_japan);
            }

            if (matchesOption(context, rawLabel, R.string.travel_hongkong,
                    "Hong Kong", "HK")) {
                return context.getString(R.string.travel_hongkong);
            }

            if (matchesOption(context, rawLabel, R.string.travel_macau,
                    "Macau")) {
                return context.getString(R.string.travel_macau);
            }

            if (matchesOption(context, rawLabel, R.string.travel_thailand,
                    "Thailand")) {
                return context.getString(R.string.travel_thailand);
            }

            if (matchesOption(context, rawLabel, R.string.travel_singapore,
                    "Singapore")) {
                return context.getString(R.string.travel_singapore);
            }

            if (matchesOption(context, rawLabel, R.string.travel_korea,
                    "Korea", "South Korea")) {
                return context.getString(R.string.travel_korea);
            }

            if (matchesOption(context, rawLabel, R.string.travel_sanya,
                    "Sanya")) {
                return context.getString(R.string.travel_sanya);
            }

            if (matchesOption(context, rawLabel, R.string.travel_yunnan,
                    "Yunnan")) {
                return context.getString(R.string.travel_yunnan);
            }

            if (matchesOption(context, rawLabel, R.string.travel_beijing,
                    "Beijing")) {
                return context.getString(R.string.travel_beijing);
            }

            if (matchesOption(context, rawLabel, R.string.travel_shanghai,
                    "Shanghai")) {
                return context.getString(R.string.travel_shanghai);
            }

            if (matchesOption(context, rawLabel, R.string.travel_chengdu,
                    "Chengdu")) {
                return context.getString(R.string.travel_chengdu);
            }

            if (matchesOption(context, rawLabel, R.string.travel_chongqing,
                    "Chongqing")) {
                return context.getString(R.string.travel_chongqing);
            }
        }

        // ========= 电影 MOVIE =========
        if (OptionsRepository.CATEGORY_MOVIE.equals(categoryName)) {

            if (matchesOption(context, rawLabel, R.string.movie_action,
                    "Action")) {
                return context.getString(R.string.movie_action);
            }

            if (matchesOption(context, rawLabel, R.string.movie_comedy,
                    "Comedy")) {
                return context.getString(R.string.movie_comedy);
            }

            if (matchesOption(context, rawLabel, R.string.movie_romance,
                    "Romance", "Romantic")) {
                return context.getString(R.string.movie_romance);
            }

            if (matchesOption(context, rawLabel, R.string.movie_scifi,
                    "Sci-fi", "Science fiction", "SF")) {
                return context.getString(R.string.movie_scifi);
            }

            if (matchesOption(context, rawLabel, R.string.movie_horror,
                    "Horror")) {
                return context.getString(R.string.movie_horror);
            }

            // Thriller / suspense 这类
            if (matchesOption(context, rawLabel, R.string.movie_thriller,
                    "Thriller", "Suspense", "Thriller / suspense")) {
                return context.getString(R.string.movie_thriller);
            }

            if (matchesOption(context, rawLabel, R.string.movie_animation,
                    "Animation", "Anime", "Animation film", "Animation movie")) {
                return context.getString(R.string.movie_animation);
            }

            if (matchesOption(context, rawLabel, R.string.movie_documentary,
                    "Documentary", "Doc")) {
                return context.getString(R.string.movie_documentary);
            }

            if (matchesOption(context, rawLabel, R.string.movie_crime,
                    "Crime")) {
                return context.getString(R.string.movie_crime);
            }

            if (matchesOption(context, rawLabel, R.string.movie_adventure,
                    "Adventure")) {
                return context.getString(R.string.movie_adventure);
            }

            if (matchesOption(context, rawLabel, R.string.movie_fantasy,
                    "Fantasy")) {
                return context.getString(R.string.movie_fantasy);
            }

            if (matchesOption(context, rawLabel, R.string.movie_family,
                    "Family", "Family movie", "Family-friendly")) {
                return context.getString(R.string.movie_family);
            }
        }

        // ========= 颜色 COLOR =========
        if (OptionsRepository.CATEGORY_COLOR.equals(categoryName)) {

            if (matchesOption(context, rawLabel, R.string.color_red,
                    "Red")) {
                return context.getString(R.string.color_red);
            }

            if (matchesOption(context, rawLabel, R.string.color_orange,
                    "Orange")) {
                return context.getString(R.string.color_orange);
            }

            if (matchesOption(context, rawLabel, R.string.color_yellow,
                    "Yellow")) {
                return context.getString(R.string.color_yellow);
            }

            if (matchesOption(context, rawLabel, R.string.color_green,
                    "Green")) {
                return context.getString(R.string.color_green);
            }

            if (matchesOption(context, rawLabel, R.string.color_cyan,
                    "Cyan", "Teal", "Turquoise")) {
                return context.getString(R.string.color_cyan);
            }

            if (matchesOption(context, rawLabel, R.string.color_blue,
                    "Blue")) {
                return context.getString(R.string.color_blue);
            }

            if (matchesOption(context, rawLabel, R.string.color_purple,
                    "Purple", "Violet")) {
                return context.getString(R.string.color_purple);
            }

            if (matchesOption(context, rawLabel, R.string.color_pink,
                    "Pink")) {
                return context.getString(R.string.color_pink);
            }

            if (matchesOption(context, rawLabel, R.string.color_black,
                    "Black")) {
                return context.getString(R.string.color_black);
            }

            if (matchesOption(context, rawLabel, R.string.color_white,
                    "White")) {
                return context.getString(R.string.color_white);
            }

            if (matchesOption(context, rawLabel, R.string.color_grey,
                    "Grey", "Gray")) {
                return context.getString(R.string.color_grey);
            }

            if (matchesOption(context, rawLabel, R.string.color_brown,
                    "Brown")) {
                return context.getString(R.string.color_brown);
            }
        }

        // 默认：自定义选项、没匹配到的，原样返回
        return rawLabel;
    }

    private static boolean matchesOption(Context context,
                                         String rawLabel,
                                         int resId,
                                         String... englishVariants) {
        if (rawLabel == null) return false;
        String trimmed = rawLabel.trim();
        String uiString = context.getString(resId);

        // 1) 完全等于当前语言下的字符串
        if (trimmed.equals(uiString)) {
            return true;
        }

        String tLowerNoSpace = trimmed.toLowerCase(Locale.ROOT).replace(" ", "");

        // 2) 和预设英文写法做多种形式匹配
        if (englishVariants != null) {
            for (String en : englishVariants) {
                if (en == null) continue;
                String eTrim = en.trim();
                String eLowerNoSpace = eTrim.toLowerCase(Locale.ROOT).replace(" ", "");

                if (tLowerNoSpace.equals(eLowerNoSpace)) {
                    return true;
                }

                if (tLowerNoSpace.contains(eLowerNoSpace)) {
                    return true;
                }
            }
        }
        return false;
    }
}
