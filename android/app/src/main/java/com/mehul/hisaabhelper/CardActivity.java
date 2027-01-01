package com.mehul.hisaabhelper;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioAttributes;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** The card that slides up from the bottom (like Arogya's): the payments since the last check, with Add / In 15 min / Skip. */
public class CardActivity extends Activity {
    private Ringtone tone;
    private Vibrator vib;
    private final Handler h = new Handler(Looper.getMainLooper());
    private final long born = SystemClock.elapsedRealtime();
    private boolean test;

    private int dp(float v) { return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, getResources().getDisplayMetrics())); }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setShowWhenLocked(true); setTurnScreenOn(true);
        Intent i = getIntent();
        test = i.getBooleanExtra("test", false);
        int accent = Color.parseColor("#1F8A5B");

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(0x88000000);
        root.setOnClickListener(v -> { });

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(22), dp(14), dp(22), dp(26));
        GradientDrawable bg = new GradientDrawable(); bg.setColor(Color.parseColor("#14121F"));
        float r = dp(28); bg.setCornerRadii(new float[]{r, r, r, r, 0, 0, 0, 0});
        card.setBackground(bg);
        card.setOnClickListener(v -> { });

        View grip = new View(this);
        GradientDrawable g = new GradientDrawable(); g.setColor(0x55FFFFFF); g.setCornerRadius(dp(3)); grip.setBackground(g);
        LinearLayout.LayoutParams gl = new LinearLayout.LayoutParams(dp(44), dp(5)); gl.gravity = Gravity.CENTER_HORIZONTAL; gl.bottomMargin = dp(18);
        card.addView(grip, gl);

        LinearLayout top = new LinearLayout(this); top.setOrientation(LinearLayout.HORIZONTAL); top.setGravity(Gravity.CENTER_VERTICAL);
        TextView pill = new TextView(this); pill.setText("₹"); pill.setTextSize(28); pill.setTypeface(Typeface.DEFAULT_BOLD); pill.setTextColor(Color.WHITE); pill.setGravity(Gravity.CENTER);
        GradientDrawable pb = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.parseColor("#1F8A5B"), Color.parseColor("#4CC38A")}); pb.setCornerRadius(dp(18)); pill.setBackground(pb);
        top.addView(pill, new LinearLayout.LayoutParams(dp(56), dp(56)));
        LinearLayout tx = new LinearLayout(this); tx.setOrientation(LinearLayout.VERTICAL); tx.setPadding(dp(14), 0, 0, 0);
        TextView kick = new TextView(this); kick.setText("PAYMENTS · " + new SimpleDateFormat("h:mm a", Locale.ENGLISH).format(new Date()).toLowerCase(Locale.ENGLISH));
        kick.setTextColor(Color.parseColor("#7FD6A8")); kick.setTextSize(12); kick.setTypeface(Typeface.DEFAULT_BOLD); kick.setLetterSpacing(0.08f);
        TextView t = new TextView(this); t.setText(i.getStringExtra("title")); t.setTextColor(Color.WHITE); t.setTextSize(21); t.setTypeface(Typeface.DEFAULT_BOLD);
        tx.addView(kick); tx.addView(t);
        top.addView(tx, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
        card.addView(top);

        TextView bd = new TextView(this); bd.setText(i.getStringExtra("body")); bd.setTextColor(Color.parseColor("#C9C5DE")); bd.setTextSize(15.5f); bd.setLineSpacing(dp(4), 1);
        LinearLayout.LayoutParams bl = new LinearLayout.LayoutParams(-1, -2); bl.topMargin = dp(14); bl.bottomMargin = dp(20);
        card.addView(bd, bl);

        Button add = btn("＋  Add to Hisaab", accent, Color.WHITE);
        card.addView(add, new LinearLayout.LayoutParams(-1, dp(56)));
        LinearLayout row = new LinearLayout(this); row.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams rl = new LinearLayout.LayoutParams(-1, dp(52)); rl.topMargin = dp(10);
        Button snooze = btn("In 15 min", Color.parseColor("#262338"), Color.WHITE);
        Button skip = btn("Skip", Color.parseColor("#262338"), Color.parseColor("#C9C5DE"));
        LinearLayout.LayoutParams half = new LinearLayout.LayoutParams(0, -1, 1), half2 = new LinearLayout.LayoutParams(0, -1, 1); half2.leftMargin = dp(10);
        row.addView(snooze, half); row.addView(skip, half2);
        card.addView(row, rl);

        root.addView(card, new FrameLayout.LayoutParams(-1, -2, Gravity.BOTTOM));
        setContentView(root);
        card.setTranslationY(dp(420));
        card.animate().translationY(0).setDuration(380).setInterpolator(new DecelerateInterpolator(2f)).start();

        add.setOnClickListener(v -> {
            quiet(); cancelNote();
            if (test) Toast.makeText(this, "That was a test. Real payments open in Hisaab.", Toast.LENGTH_SHORT).show();
            else if (!Store.sendToHisaab(this, Store.pending(this))) Toast.makeText(this, "Could not open Hisaab", Toast.LENGTH_SHORT).show();
            finish();
        });
        snooze.setOnClickListener(v -> { quiet(); if (!test) sendBroadcast(new Intent(this, RemindReceiver.class).setAction(RemindReceiver.SNOOZE)); else cancelNote(); finish(); });
        skip.setOnClickListener(v -> { quiet(); cancelNote(); finish(); });
        ring();
    }

    private Button btn(String label, int bgc, int fg) {
        Button b = new Button(this);
        b.setText(label); b.setAllCaps(false); b.setTextSize(16); b.setTypeface(Typeface.DEFAULT_BOLD); b.setTextColor(fg);
        GradientDrawable d = new GradientDrawable(); d.setColor(bgc); d.setCornerRadius(dp(16));
        b.setBackground(d); b.setStateListAnimator(null);
        return b;
    }

    /** one soft chime and a short buzz: no looping, no repeat nagging */
    private void ring() {
        try {
            tone = RingtoneManager.getRingtone(this, RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION));
            if (tone != null) { tone.setAudioAttributes(new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_NOTIFICATION).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()); tone.play(); }
        } catch (Exception ignored) { }
        try { vib = getSystemService(Vibrator.class); if (vib != null) vib.vibrate(VibrationEffect.createWaveform(new long[]{0, 250, 180, 250}, -1)); } catch (Exception ignored) { }
        h.postDelayed(() -> { if (!isFinishing()) { quiet(); finish(); } }, 90000);
    }

    private void quiet() {
        try { if (tone != null) tone.stop(); } catch (Exception ignored) { }
        try { if (vib != null) vib.cancel(); } catch (Exception ignored) { }
    }

    private void cancelNote() { try { getSystemService(NotificationManager.class).cancel(RemindReceiver.NID); } catch (Exception ignored) { } }

    /* the card closes when you leave it; the notification stays in the list to open it again */
    @Override
    protected void onStop() {
        super.onStop();
        if (!isFinishing() && !isChangingConfigurations() && SystemClock.elapsedRealtime() - born > 4000) { quiet(); finish(); }
    }

    @Override
    public void onBackPressed() { quiet(); finish(); }

    @Override
    protected void onDestroy() { quiet(); super.onDestroy(); }
}
