package com.example.huntroyalevip;

import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.graphics.Color;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.view.View;
import android.widget.*;

public class FloatingMenuService extends Service {
    private WindowManager wm;
    private View panel;
    private TextView bubble;
    private int windowType;

    @Override public void onCreate() {
        super.onCreate();
        wm = (WindowManager)getSystemService(WINDOW_SERVICE);
        windowType = android.os.Build.VERSION.SDK_INT >= 26
                ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                : WindowManager.LayoutParams.TYPE_PHONE;
        WindowManager.LayoutParams p = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                windowType,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT);
        p.gravity = Gravity.TOP | Gravity.END;
        p.x = 24; p.y = 180;

        bubble = new TextView(this);
        bubble.setText("HR");
        bubble.setTextColor(Color.BLACK);
        bubble.setTextSize(16);
        bubble.setGravity(Gravity.CENTER);
        bubble.setTypeface(null, 1);
        bubble.setBackground(makeCircle());
        bubble.setPadding(18, 14, 18, 14);
        bubble.setOnClickListener(v -> togglePanel());
        wm.addView(bubble, p);
    }

    private android.graphics.drawable.GradientDrawable makeCircle() {
        android.graphics.drawable.GradientDrawable d = new android.graphics.drawable.GradientDrawable();
        d.setShape(android.graphics.drawable.GradientDrawable.OVAL);
        d.setColor(Color.rgb(224,180,65));
        d.setStroke(2, Color.WHITE);
        return d;
    }

    private void togglePanel() {
        if (panel != null) {
            wm.removeView(panel); panel = null; return;
        }
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(18, 14, 18, 14);
        box.setBackgroundColor(Color.rgb(25,25,30));
        TextView heading = new TextView(this);
        heading.setText("HUNT ROYALE VIP");
        heading.setTextColor(Color.rgb(224,180,65));
        heading.setTextSize(17);
        heading.setTypeface(null, 1);
        box.addView(heading);
        String[] items = {"Seguimiento de colecciones", "Temporizador de práctica",
                "Contador de partidas", "Estadísticas locales", "Calculadora teórica"};
        for (String item : items) {
            TextView row = new TextView(this);
            row.setText("• " + item);
            row.setTextColor(Color.WHITE);
            row.setPadding(0, 10, 0, 4);
            box.addView(row);
        }
        TextView close = new TextView(this);
        close.setText("CERRAR MENÚ");
        close.setTextColor(Color.rgb(224,180,65));
        close.setPadding(0, 14, 0, 0);
        close.setOnClickListener(v -> { if (panel != null) { wm.removeView(panel); panel = null; } });
        box.addView(close);
        WindowManager.LayoutParams q = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                windowType,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT);
        q.gravity = Gravity.TOP | Gravity.END;
        q.x = 24; q.y = 250;
        panel = box;
        wm.addView(panel, q);
    }

    @Override public void onDestroy() {
        if (panel != null) wm.removeView(panel);
        if (bubble != null) wm.removeView(bubble);
        super.onDestroy();
    }
    @Override public IBinder onBind(Intent intent) { return null; }
}
