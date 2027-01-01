package com.mehul.hisaabhelper;

import android.app.Activity;
import android.app.NotificationManager;
import android.app.TimePickerDialog;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Set-up screen: permissions, reminder times, and what was picked up today. */
public class MainActivity extends Activity {
    private LinearLayout box;
    private final int INK = Color.parseColor("#1B1B1F"), MUTED = Color.parseColor("#6B6B76"), GREEN = Color.parseColor("#1F8A5B"), LINE = Color.parseColor("#E6E4DE");

    private int dp(float v) { return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, getResources().getDisplayMetrics())); }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (handleSend(getIntent())) return;
        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(Color.parseColor("#F7F6F2"));
        box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setPadding(dp(20), dp(28), dp(20), dp(40));
        sv.addView(box);
        setContentView(sv);
        RemindReceiver.schedule(this);
    }

    @Override
    protected void onNewIntent(Intent i) { super.onNewIntent(i); handleSend(i); }

    /** tapped "Add to Hisaab" on the notification */
    private boolean handleSend(Intent i) {
        if (i == null || !i.getBooleanExtra("send", false)) return false;
        i.removeExtra("send");
        getSystemService(NotificationManager.class).cancel(RemindReceiver.NID);
        List<JSONObject> p = Store.pending(this);
        if (p.isEmpty()) { Toast.makeText(this, "Nothing new to add", Toast.LENGTH_SHORT).show(); return false; }
        Store.sendToHisaab(this, p);
        finish();
        return true;
    }

    @Override
    protected void onResume() { super.onResume(); if (box != null) draw(); }

    private boolean listenerOn() {
        String s = Settings.Secure.getString(getContentResolver(), "enabled_notification_listeners");
        return s != null && s.contains(new ComponentName(this, PayListener.class).flattenToString());
    }

    private void draw() {
        box.removeAllViews();
        TextView h = text("Hisaab Helper", 28, INK, true); box.addView(h);
        TextView sub = text("Picks up payments from your bank SMS and UPI apps, and reminds you to add them to Hisaab. Nothing is sent anywhere else.", 14.5f, MUTED, false);
        sub.setPadding(0, dp(6), 0, dp(18)); box.addView(sub);

        section("Set up");
        boolean notifOk = Build.VERSION.SDK_INT < 33 || checkSelfPermission("android.permission.POST_NOTIFICATIONS") == android.content.pm.PackageManager.PERMISSION_GRANTED;
        boolean battOk = getSystemService(PowerManager.class).isIgnoringBatteryOptimizations(getPackageName());
        row("Read payment notifications", "Needed to see “₹90 paid to…” alerts", listenerOn(), "Turn on",
                v -> startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)));
        row("Show reminders", "So the reminder can reach you", notifOk, "Allow",
                v -> requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1));
        row("Pop up over other apps", "Lets the card slide up like Arogya's", Settings.canDrawOverlays(this), "Allow",
                v -> startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName()))));
        row("Keep running in the background", "Stops the phone from pausing the helper", battOk, "Allow",
                v -> { try { startActivity(new Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, Uri.parse("package:" + getPackageName()))); } catch (Exception e) { startActivity(new Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)); } });

        section("Reminder times");
        LinearLayout sw = new LinearLayout(this); sw.setOrientation(LinearLayout.HORIZONTAL); sw.setGravity(Gravity.CENTER_VERTICAL); sw.setPadding(0, dp(4), 0, dp(8));
        TextView swl = text("Remind me when there are payments to add", 15, INK, false);
        sw.addView(swl, new LinearLayout.LayoutParams(0, -2, 1));
        Switch s = new Switch(this); s.setChecked(Store.on(this));
        s.setOnCheckedChangeListener((x, on) -> { Store.setOn(this, on); RemindReceiver.schedule(this); });
        sw.addView(s); box.addView(sw);
        LinearLayout times = new LinearLayout(this); times.setOrientation(LinearLayout.HORIZONTAL);
        String[] ts = Store.times(this).split(",");
        for (int k = 0; k < ts.length; k++) {
            final int idx = k;
            Button tb = chip(nice(ts[k].trim()));
            tb.setOnClickListener(v -> {
                String[] hm = ts[idx].trim().split(":");
                new TimePickerDialog(this, (tp, hh, mm) -> {
                    ts[idx] = String.format(Locale.ENGLISH, "%02d:%02d", hh, mm);
                    Store.setTimes(this, String.join(",", ts)); RemindReceiver.schedule(this); draw();
                }, Integer.parseInt(hm[0]), Integer.parseInt(hm[1]), false).show();
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(48), 1); if (k > 0) lp.leftMargin = dp(8);
            times.addView(tb, lp);
        }
        box.addView(times);
        TextView note = text("The card only appears if new payments came in. Tap a time to change it.", 13, MUTED, false); note.setPadding(0, dp(8), 0, 0); box.addView(note);

        List<JSONObject> today = Store.today(this);
        section("Picked up today" + (today.isEmpty() ? "" : " · " + today.size()));
        if (today.isEmpty()) box.addView(text(listenerOn() ? "Nothing yet. Payments appear here as their alerts arrive." : "Turn on “Read payment notifications” above to start.", 14, MUTED, false));
        for (JSONObject o : today) {
            LinearLayout r = new LinearLayout(this); r.setOrientation(LinearLayout.HORIZONTAL); r.setGravity(Gravity.CENTER_VERTICAL); r.setPadding(0, dp(10), 0, dp(10));
            TextView l = text(Store.line(o), 15, INK, false);
            r.addView(l, new LinearLayout.LayoutParams(0, -2, 1));
            r.addView(text(o.optBoolean("sent") ? "added ✓" : "to add", 12.5f, o.optBoolean("sent") ? GREEN : MUTED, true));
            box.addView(r); box.addView(line());
        }

        LinearLayout btns = new LinearLayout(this); btns.setOrientation(LinearLayout.VERTICAL); btns.setPadding(0, dp(22), 0, 0);
        Button send = solid("Add " + (Store.pending(this).isEmpty() ? "" : Store.pending(this).size() + " ") + "to Hisaab now");
        send.setOnClickListener(v -> { List<JSONObject> p = Store.pending(this); if (p.isEmpty()) Toast.makeText(this, "Nothing new to add", Toast.LENGTH_SHORT).show(); else Store.sendToHisaab(this, p); });
        btns.addView(send, new LinearLayout.LayoutParams(-1, dp(54)));
        Button test = chip("Preview the reminder");
        test.setOnClickListener(v -> RemindReceiver.show(this, true));
        LinearLayout.LayoutParams tl = new LinearLayout.LayoutParams(-1, dp(50)); tl.topMargin = dp(10);
        btns.addView(test, tl);
        box.addView(btns);
    }

    private static String nice(String hm) {
        try { String[] p = hm.split(":"); int h = Integer.parseInt(p[0]); return (h % 12 == 0 ? 12 : h % 12) + ":" + p[1] + (h < 12 ? " am" : " pm"); } catch (Exception e) { return hm; }
    }

    private TextView text(String s, float size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color); if (bold) t.setTypeface(Typeface.DEFAULT_BOLD); return t;
    }

    private void section(String s) {
        TextView t = text(s.toUpperCase(Locale.ENGLISH), 12.5f, MUTED, true); t.setLetterSpacing(0.06f); t.setPadding(0, dp(20), 0, dp(8)); box.addView(t);
    }

    private View line() { View v = new View(this); v.setBackgroundColor(LINE); v.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(1))); return v; }

    private void row(String title, String hint, boolean ok, String action, View.OnClickListener go) {
        LinearLayout r = new LinearLayout(this); r.setOrientation(LinearLayout.HORIZONTAL); r.setGravity(Gravity.CENTER_VERTICAL); r.setPadding(0, dp(10), 0, dp(10));
        LinearLayout tx = new LinearLayout(this); tx.setOrientation(LinearLayout.VERTICAL);
        tx.addView(text(title, 15.5f, INK, true)); tx.addView(text(hint, 13, MUTED, false));
        r.addView(tx, new LinearLayout.LayoutParams(0, -2, 1));
        if (ok) r.addView(text("On ✓", 14, GREEN, true));
        else { Button b = solid(action); b.setTextSize(14); b.setOnClickListener(go); r.addView(b, new LinearLayout.LayoutParams(-2, dp(40))); }
        box.addView(r); box.addView(line());
    }

    private Button solid(String label) {
        Button b = new Button(this); b.setText(label); b.setAllCaps(false); b.setTextColor(Color.WHITE); b.setTypeface(Typeface.DEFAULT_BOLD); b.setTextSize(16);
        GradientDrawable d = new GradientDrawable(); d.setColor(GREEN); d.setCornerRadius(dp(14)); b.setBackground(d); b.setStateListAnimator(null); b.setPadding(dp(16), 0, dp(16), 0);
        return b;
    }

    private Button chip(String label) {
        Button b = new Button(this); b.setText(label); b.setAllCaps(false); b.setTextColor(INK); b.setTypeface(Typeface.DEFAULT_BOLD); b.setTextSize(15);
        GradientDrawable d = new GradientDrawable(); d.setColor(Color.WHITE); d.setStroke(dp(1), LINE); d.setCornerRadius(dp(14)); b.setBackground(d); b.setStateListAnimator(null);
        return b;
    }
}
