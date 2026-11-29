package com.example.estekhare;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.security.SecureRandom;

public class MainActivity extends Activity {
    private final SecureRandom random = new SecureRandom();
    private final String[] results = {"خوب", "متوسط", "بد"};

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(15, 61, 54));
        getWindow().setNavigationBarColor(Color.rgb(15, 61, 54));
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER);
        page.setPadding(dp(24), dp(28), dp(24), dp(28));
        page.setBackgroundColor(Color.rgb(244, 248, 244));
        page.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        TextView title = label("استخاره ساده", 30, Color.rgb(15, 61, 54));
        title.setTypeface(null, Typeface.BOLD);
        page.addView(title);
        TextView subtitle = label("نیت کنید و دکمه را بزنید", 17, Color.rgb(75, 96, 88));
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(-1, -2);
        subParams.setMargins(0, dp(14), 0, dp(32));
        page.addView(subtitle, subParams);

        TextView result = label("نتیجه شما اینجا نمایش داده می‌شود", 23, Color.rgb(15, 61, 54));
        result.setTypeface(null, Typeface.BOLD);
        result.setPadding(dp(18), dp(36), dp(18), dp(36));
        GradientDrawable card = new GradientDrawable();
        card.setColor(Color.WHITE);
        card.setCornerRadius(dp(20));
        result.setBackground(card);
        page.addView(result, new LinearLayout.LayoutParams(-1, -2));

        Button button = new Button(this);
        button.setText("نمایش نتیجه");
        button.setTextColor(Color.WHITE);
        button.setTextSize(18);
        button.setAllCaps(false);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.rgb(20, 103, 83));
        bg.setCornerRadius(dp(16));
        button.setBackground(bg);
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(-1, dp(58));
        buttonParams.setMargins(0, dp(24), 0, 0);
        page.addView(button, buttonParams);
        button.setOnClickListener(v -> result.setText(results[random.nextInt(results.length)]));

        TextView note = label("این نسخه نتیجه‌ای تصادفی نمایش می‌دهد و استخاره با قرآن نیست.", 14, Color.rgb(95, 111, 103));
        LinearLayout.LayoutParams noteParams = new LinearLayout.LayoutParams(-1, -2);
        noteParams.setMargins(0, dp(24), 0, 0);
        page.addView(note, noteParams);
        setContentView(page);
    }
    private TextView label(String text, int size, int color) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER);
        return view;
    }
    private int dp(int value) { return Math.round(value * getResources().getDisplayMetrics().density); }
}
