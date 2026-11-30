package com.example.huntroyalevip;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.content.SharedPreferences;
import android.os.CountDownTimer;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(18,18,22);
    private final int GOLD = Color.rgb(224,180,65);
    private SharedPreferences prefs;
    private TextView timerText, winsText, lossesText;
    private CountDownTimer timer;
    private long remaining = 5 * 60 * 1000L;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences("hr_vip_local", MODE_PRIVATE);
        remaining = prefs.getLong("remaining", 5 * 60 * 1000L);
        buildScreen();
    }

    private void buildScreen() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(22, 26, 22, 24);
        page.setBackgroundColor(BG);

        TextView title = new TextView(this);
        title.setText("HUNT ROYALE  VIP");
        title.setTextColor(GOLD);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, 1);
        page.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("COMPANION TOOLS  •  VERSION 1.1");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 6, 0, 20);
        page.addView(subtitle);

        addSection(page, "COLECCIONES — SEGUIMIENTO LOCAL");
        addToggle(page, "Mis skins", "Preferencia local; no desbloquea contenido del juego.", "skins");
        addToggle(page, "Mis héroes", "Marca esta opción para llevar tu propio seguimiento.", "heroes");
        addToggle(page, "Mis mascotas", "Preferencia local; no modifica tu inventario.", "pets");

        addSection(page, "ENTRENAMIENTO");
        timerText = new TextView(this);
        timerText.setTextColor(Color.WHITE);
        timerText.setTextSize(22);
        timerText.setGravity(Gravity.CENTER);
        timerText.setPadding(0, 8, 0, 8);
        page.addView(timerText);
        updateTimerLabel();

        LinearLayout timerButtons = new LinearLayout(this);
        Button start = button("INICIAR 5 MIN");
        Button reset = button("REINICIAR");
        timerButtons.addView(start, new LinearLayout.LayoutParams(0, -2, 1));
        timerButtons.addView(reset, new LinearLayout.LayoutParams(0, -2, 1));
        page.addView(timerButtons);
        start.setOnClickListener(v -> startTimer());
        reset.setOnClickListener(v -> {
            if (timer != null) timer.cancel();
            remaining = 5 * 60 * 1000L;
            prefs.edit().putLong("remaining", remaining).apply();
            updateTimerLabel();
        });

        addSection(page, "REGISTRO DE PARTIDAS");
        winsText = new TextView(this);
        lossesText = new TextView(this);
        winsText.setTextColor(Color.WHITE);
        lossesText.setTextColor(Color.WHITE);
        winsText.setTextSize(16);
        lossesText.setTextSize(16);
        page.addView(winsText);
        page.addView(lossesText);
        updateMatchLabels();

        LinearLayout matchButtons = new LinearLayout(this);
        Button win = button("+ VICTORIA");
        Button loss = button("+ DERROTA");
        Button clear = button("BORRAR");
        matchButtons.addView(win, new LinearLayout.LayoutParams(0, -2, 1));
        matchButtons.addView(loss, new LinearLayout.LayoutParams(0, -2, 1));
        matchButtons.addView(clear, new LinearLayout.LayoutParams(0, -2, 1));
        page.addView(matchButtons);
        win.setOnClickListener(v -> increment("wins"));
        loss.setOnClickListener(v -> increment("losses"));
        clear.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setMessage("¿Borrar el registro de partidas?")
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Borrar", (d, w) -> {
                    prefs.edit().putInt("wins", 0).putInt("losses", 0).apply();
                    updateMatchLabels();
                }).show());

        addSection(page, "CALCULADORA TEÓRICA");
        Button calc = button("ABRIR CALCULADORA");
        page.addView(calc);
        calc.setOnClickListener(v -> showDamageCalculator());

        addSection(page, "ACCESO RÁPIDO");
        Button overlay = button("ACTIVAR MENÚ FLOTANTE");
        page.addView(overlay);
        overlay.setOnClickListener(v -> enableOverlay());

        TextView note = new TextView(this);
        note.setText("Esta es una aplicación complementaria. No modifica Hunt Royale ni altera daño, modo dios, gemas, monedas, compras, héroes, skins o mascotas del servidor. Los datos y controles de esta app son locales.");
        note.setTextColor(Color.LTGRAY);
        note.setTextSize(12);
        note.setPadding(4, 18, 4, 0);
        page.addView(note);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(page);
        setContentView(scroll);
    }

    private Button button(String text) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextColor(Color.BLACK);
        b.setTextSize(12);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(GOLD));
        return b;
    }

    private void addSection(LinearLayout parent, String label) {
        TextView t = new TextView(this);
        t.setText(label);
        t.setTextColor(GOLD);
        t.setTextSize(14);
        t.setTypeface(null, 1);
        t.setPadding(0, 20, 0, 8);
        parent.addView(t);
    }

    private void addToggle(LinearLayout parent, String label, String detail, String key) {
        Switch s = new Switch(this);
        s.setText(label);
        s.setTextColor(Color.WHITE);
        s.setChecked(prefs.getBoolean(key, false));
        s.setPadding(0, 8, 0, 2);
        s.setOnCheckedChangeListener((button, checked) ->
                prefs.edit().putBoolean(key, checked).apply());
        parent.addView(s);
        TextView d = new TextView(this);
        d.setText(detail);
        d.setTextColor(Color.GRAY);
        d.setTextSize(12);
        d.setPadding(0, 0, 0, 7);
        parent.addView(d);
    }

    private void increment(String key) {
        prefs.edit().putInt(key, prefs.getInt(key, 0) + 1).apply();
        updateMatchLabels();
    }

    private void updateMatchLabels() {
        winsText.setText("Victorias: " + prefs.getInt("wins", 0));
        lossesText.setText("Derrotas: " + prefs.getInt("losses", 0));
    }

    private void updateTimerLabel() {
        long sec = Math.max(0, remaining / 1000);
        timerText.setText(String.format(java.util.Locale.getDefault(),
                "%02d:%02d", sec / 60, sec % 60));
    }

    private void startTimer() {
        if (timer != null) timer.cancel();
        if (remaining <= 0) remaining = 5 * 60 * 1000L;
        timer = new CountDownTimer(remaining, 1000) {
            public void onTick(long millis) {
                remaining = millis;
                prefs.edit().putLong("remaining", remaining).apply();
                updateTimerLabel();
            }
            public void onFinish() {
                remaining = 0;
                prefs.edit().putLong("remaining", 0).apply();
                updateTimerLabel();
                Toast.makeText(MainActivity.this, "¡Tiempo de entrenamiento terminado!", Toast.LENGTH_LONG).show();
            }
        }.start();
    }

    private void showDamageCalculator() {
        LinearLayout form = new LinearLayout(this);
        form.setPadding(24, 8, 24, 0);
        form.setOrientation(LinearLayout.VERTICAL);
        EditText base = new EditText(this);
        base.setHint("Daño base (ej. 100)");
        base.setInputType(2);
        EditText bonus = new EditText(this);
        bonus.setHint("Bonificación % (ej. 25)");
        bonus.setInputType(2);
        form.addView(base);
        form.addView(bonus);
        new AlertDialog.Builder(this)
                .setTitle("Calculadora teórica")
                .setView(form)
                .setNegativeButton("Cerrar", null)
                .setPositiveButton("Calcular", (dialog, which) -> {
                    try {
                        double dmg = Double.parseDouble(base.getText().toString());
                        double pct = Double.parseDouble(bonus.getText().toString());
                        double result = dmg * (1.0 + pct / 100.0);
                        new AlertDialog.Builder(this)
                                .setMessage(String.format(java.util.Locale.getDefault(),
                                        "Resultado teórico: %.2f", result))
                                .setPositiveButton("OK", null).show();
                    } catch (Exception e) {
                        Toast.makeText(this, "Introduce números válidos.", Toast.LENGTH_SHORT).show();
                    }
                }).show();
    }

    private void enableOverlay() {
        if (!Settings.canDrawOverlays(this)) {
            Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName()));
            startActivity(i);
            Toast.makeText(this, "Permite mostrar sobre otras apps y vuelve aquí.", Toast.LENGTH_LONG).show();
            return;
        }
        startService(new Intent(this, FloatingMenuService.class));
        Toast.makeText(this, "Menú flotante activado.", Toast.LENGTH_SHORT).show();
    }

    @Override protected void onPause() {
        super.onPause();
        prefs.edit().putLong("remaining", remaining).apply();
    }

    @Override protected void onDestroy() {
        if (timer != null) timer.cancel();
        super.onDestroy();
    }
}
