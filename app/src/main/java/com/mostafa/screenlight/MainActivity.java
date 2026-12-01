package com.mostafa.screenlight;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.*;
import java.util.Locale;

public class MainActivity extends Activity {
    final boolean ar = Locale.getDefault().getLanguage().equals("ar");
    LinearLayout root;
    String t(String en, String a) { return ar ? a : en; }
    int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density + 0.5f); }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle(t("Screen Light", "نور الشاشة"));
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.WHITE);
        root.setGravity(Gravity.BOTTOM);
        root.setPadding(dp(16), dp(16), dp(16), dp(24));
        TextView hint = new TextView(this);
        hint.setText(t("Choose a color and brightness", "اختار اللون والسطوع"));
        hint.setTextColor(Color.BLACK);
        hint.setBackgroundColor(Color.argb(140, 255, 255, 255));
        hint.setPadding(dp(8), dp(8), dp(8), dp(8));
        hint.setGravity(Gravity.CENTER);
        root.addView(hint, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, dp(12), 0, dp(12));
        int[] cols = { Color.WHITE, Color.parseColor("#FFE0A3"), Color.parseColor("#FFF59D"), Color.parseColor("#FF5252"), Color.parseColor("#69F0AE"), Color.parseColor("#40C4FF") };
        for (int i = 0; i < cols.length; i++) {
            final int c = cols[i];
            Button btn = new Button(this);
            btn.setBackgroundColor(c);
            btn.setOnClickListener(new android.view.View.OnClickListener() { public void onClick(android.view.View v) { root.setBackgroundColor(c); } });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(48), 1);
            lp.setMargins(dp(3), 0, dp(3), 0);
            row.addView(btn, lp);
        }
        root.addView(row, new LinearLayout.LayoutParams(-1, -2));
        SeekBar sb = new SeekBar(this);
        sb.setMax(100);
        sb.setProgress(100);
        setBrightness(1.0f);
        sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean u) { setBrightness(Math.max(0.05f, p / 100f)); }
            public void onStartTrackingTouch(SeekBar s) { }
            public void onStopTrackingTouch(SeekBar s) { }
        });
        root.addView(sb, new LinearLayout.LayoutParams(-1, -2));
        setContentView(root);
    }

    void setBrightness(float v) {
        WindowManager.LayoutParams lp = getWindow().getAttributes();
        lp.screenBrightness = v;
        getWindow().setAttributes(lp);
    }
}
