package com.mehul.hisaabhelper;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/** Fires at the reminder times: if payments came in since the last check, the card slides up. */
public class RemindReceiver extends BroadcastReceiver {
    static final String FIRE = "com.mehul.hisaabhelper.FIRE", SNOOZE = "com.mehul.hisaabhelper.SNOOZE", SKIP = "com.mehul.hisaabhelper.SKIP";
    static final String CH = "pay_card", CH_LOUD = "pay_loud";
    static final int NID = 71;

    /** schedule the next reminder time from the list */
    static void schedule(Context c) {
        AlarmManager am = c.getSystemService(AlarmManager.class);
        PendingIntent pi = PendingIntent.getBroadcast(c, 1, new Intent(c, RemindReceiver.class).setAction(FIRE), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        am.cancel(pi);
        if (!Store.on(c)) return;
        long now = System.currentTimeMillis(), best = Long.MAX_VALUE;
        for (String s : Store.times(c).split(",")) {
            try {
                String[] hm = s.trim().split(":");
                Calendar k = Calendar.getInstance();
                k.set(Calendar.HOUR_OF_DAY, Integer.parseInt(hm[0])); k.set(Calendar.MINUTE, Integer.parseInt(hm[1])); k.set(Calendar.SECOND, 0); k.set(Calendar.MILLISECOND, 0);
                if (k.getTimeInMillis() <= now + 30000) k.add(Calendar.DAY_OF_YEAR, 1);
                best = Math.min(best, k.getTimeInMillis());
            } catch (Exception ignored) { }
        }
        if (best != Long.MAX_VALUE) set(c, am, best, pi);
    }

    static void set(Context c, AlarmManager am, long when, PendingIntent pi) {
        try {
            if (Build.VERSION.SDK_INT < 31 || am.canScheduleExactAlarms()) {
                PendingIntent show = PendingIntent.getActivity(c, 2, new Intent(c, MainActivity.class), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
                am.setAlarmClock(new AlarmManager.AlarmClockInfo(when, show), pi);
            } else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pi);
        } catch (SecurityException e) { am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pi); }
    }

    static void channels(Context c) {
        NotificationManager nm = c.getSystemService(NotificationManager.class);
        if (nm.getNotificationChannel(CH) == null) {
            NotificationChannel ch = new NotificationChannel(CH, "Payment check (bottom card)", NotificationManager.IMPORTANCE_LOW);
            ch.setDescription("Stays in the list while the bottom card shows the payments");
            ch.setSound(null, null); ch.enableVibration(false);
            nm.createNotificationChannel(ch);
        }
        if (nm.getNotificationChannel(CH_LOUD) == null) {
            NotificationChannel ch = new NotificationChannel(CH_LOUD, "Payment check", NotificationManager.IMPORTANCE_HIGH);
            ch.setDescription("New payments to add to Hisaab");
            nm.createNotificationChannel(ch);
        }
    }

    @Override
    public void onReceive(Context c, Intent i) {
        String a = i.getAction();
        if (a == null) return;
        if (Intent.ACTION_BOOT_COMPLETED.equals(a) || Intent.ACTION_MY_PACKAGE_REPLACED.equals(a)) { schedule(c); return; }
        if (SKIP.equals(a)) { c.getSystemService(NotificationManager.class).cancel(NID); return; }
        if (SNOOZE.equals(a)) {
            c.getSystemService(NotificationManager.class).cancel(NID);
            set(c, c.getSystemService(AlarmManager.class), System.currentTimeMillis() + 15 * 60000L,
                    PendingIntent.getBroadcast(c, 3, new Intent(c, RemindReceiver.class).setAction(FIRE).putExtra("snoozed", true), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE));
            return;
        }
        if (FIRE.equals(a)) { show(c, false); if (!i.getBooleanExtra("snoozed", false)) schedule(c); }
    }

    /** the card (or, without the pop-up permission, a normal notification). Nothing new: nothing shows. */
    static void show(Context c, boolean test) {
        List<JSONObject> items = test ? new ArrayList<>() : Store.pending(c);
        if (!test && items.isEmpty()) return;
        if (Build.VERSION.SDK_INT >= 33 && c.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != android.content.pm.PackageManager.PERMISSION_GRANTED && !android.provider.Settings.canDrawOverlays(c)) return;
        String title = test ? "This is how it will look" : items.size() == 1 ? "1 payment to add" : items.size() + " payments to add";
        StringBuilder body = new StringBuilder();
        if (test) body.append("₹90 · Nariyal Pani · 10:42 am\n₹15 · Chai · 11:05 am");
        else {
            double out = 0; for (JSONObject o : items) if (!o.optBoolean("in")) out += o.optDouble("amt");
            for (int k = 0; k < Math.min(4, items.size()); k++) body.append(k > 0 ? "\n" : "").append(Store.line(items.get(k)));
            if (items.size() > 4) body.append("\n+ ").append(items.size() - 4).append(" more");
            if (out > 0 && items.size() > 1) body.append("\nTotal spent ").append(Store.rupees(out));
        }
        channels(c);
        boolean card = android.provider.Settings.canDrawOverlays(c);
        Intent cardI = new Intent(c, CardActivity.class).putExtra("title", title).putExtra("body", body.toString()).putExtra("test", test);
        PendingIntent open = PendingIntent.getActivity(c, 4, new Intent(c, MainActivity.class).putExtra("send", !test), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification.Builder nb = new Notification.Builder(c, card ? CH : CH_LOUD)
                .setSmallIcon(android.R.drawable.ic_menu_agenda)
                .setContentTitle("₹ " + title)
                .setContentText(body.toString().split("\n")[0])
                .setStyle(new Notification.BigTextStyle().bigText(body.toString()))
                .setContentIntent(open).setAutoCancel(true)
                .setCategory(Notification.CATEGORY_REMINDER)
                .addAction(new Notification.Action.Builder(null, "Add to Hisaab", open).build())
                .addAction(new Notification.Action.Builder(null, "In 15 min", PendingIntent.getBroadcast(c, 5, new Intent(c, RemindReceiver.class).setAction(SNOOZE), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE)).build())
                .addAction(new Notification.Action.Builder(null, "Skip", PendingIntent.getBroadcast(c, 6, new Intent(c, RemindReceiver.class).setAction(SKIP), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE)).build());
        if (!card) nb.setFullScreenIntent(PendingIntent.getActivity(c, 7, cardI, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE), true);
        try { c.getSystemService(NotificationManager.class).notify(NID, nb.build()); } catch (Exception ignored) { }
        if (card) { try { c.startActivity(cardI.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)); } catch (Exception ignored) { } }
    }
}
