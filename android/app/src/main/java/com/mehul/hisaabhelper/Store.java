package com.mehul.hisaabhelper;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Base64;

import org.json.JSONArray;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** The payments picked up from notifications, kept on the phone until they are sent to Hisaab. */
public final class Store {
    static final String HISAAB = "https://mehulozaconnect.github.io/Hisaab/";
    static final long KEEP_MS = 4L * 24 * 3600 * 1000;      // forget after 4 days
    static final long SAME_MS = 10L * 60 * 1000;            // GPay + bank SMS for one payment arrive within minutes

    private Store() { }

    static SharedPreferences p(Context c) { return c.getSharedPreferences("helper", Context.MODE_PRIVATE); }

    static synchronized JSONArray all(Context c) {
        try { return new JSONArray(p(c).getString("q", "[]")); } catch (Exception e) { return new JSONArray(); }
    }

    static synchronized void save(Context c, JSONArray a) { p(c).edit().putString("q", a.toString()).apply(); }

    /** add a payment; if the same amount in the same direction came in a few minutes ago (e.g. GPay and then the bank SMS), merge them */
    static synchronized void add(Context c, long t, double amt, boolean in, String who, String text, String src) {
        try {
            JSONArray a = all(c), out = new JSONArray();
            long now = System.currentTimeMillis();
            boolean merged = false;
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                if (now - o.optLong("t") > KEEP_MS) continue;
                if (!merged && !o.optBoolean("sent") && Math.abs(o.optDouble("amt") - amt) < 0.01 && o.optBoolean("in") == in && Math.abs(o.optLong("t") - t) < SAME_MS) {
                    String x = o.optString("x");
                    if (x.equals(text) || x.contains(text)) { merged = true; out.put(o); continue; }
                    // UPI app text first (it has the shop or person's name), bank text after (it has the account number)
                    boolean newIsBank = text.matches("(?is).*\\b(a/c|acct|account|card)\\b.*");
                    o.put("x", newIsBank ? x + " . " + text : text + " . " + x);
                    if (o.optString("who").isEmpty() && who != null) o.put("who", who);
                    merged = true;
                }
                out.put(o);
            }
            if (!merged) {
                JSONObject o = new JSONObject();
                o.put("id", Long.toString(t, 36) + Integer.toString((int) (amt * 100) % 46656, 36));
                o.put("t", t); o.put("amt", amt); o.put("in", in); o.put("who", who == null ? "" : who); o.put("x", text); o.put("src", src); o.put("sent", false);
                out.put(o);
            }
            save(c, out);
        } catch (Exception ignored) { }
    }

    static long startOfToday() {
        Calendar k = Calendar.getInstance();
        k.set(Calendar.HOUR_OF_DAY, 0); k.set(Calendar.MINUTE, 0); k.set(Calendar.SECOND, 0); k.set(Calendar.MILLISECOND, 0);
        return k.getTimeInMillis();
    }

    /** payments not yet sent to Hisaab (today and the last few days) */
    static List<JSONObject> pending(Context c) {
        List<JSONObject> l = new ArrayList<>();
        JSONArray a = all(c);
        long now = System.currentTimeMillis();
        for (int i = 0; i < a.length(); i++) { JSONObject o = a.optJSONObject(i); if (o != null && !o.optBoolean("sent") && now - o.optLong("t") < KEEP_MS) l.add(o); }
        return l;
    }

    static List<JSONObject> today(Context c) {
        List<JSONObject> l = new ArrayList<>();
        JSONArray a = all(c); long s = startOfToday();
        for (int i = a.length() - 1; i >= 0; i--) { JSONObject o = a.optJSONObject(i); if (o != null && o.optLong("t") >= s) l.add(o); }
        return l;
    }

    static synchronized void markSent(Context c, List<JSONObject> items) {
        try {
            JSONArray a = all(c);
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                for (JSONObject s : items) if (s.optString("id").equals(o.optString("id"))) o.put("sent", true);
            }
            save(c, a);
        } catch (Exception ignored) { }
    }

    static String rupees(double v) {
        NumberFormat f = NumberFormat.getNumberInstance(new Locale("en", "IN"));
        f.setMaximumFractionDigits(v == Math.floor(v) ? 0 : 2);
        return "₹" + f.format(v);
    }

    static String time(long t) { return new SimpleDateFormat("h:mm a", Locale.ENGLISH).format(new Date(t)).toLowerCase(Locale.ENGLISH); }

    static String line(JSONObject o) {
        String who = o.optString("who");
        return (o.optBoolean("in") ? "+" : "") + rupees(o.optDouble("amt")) + (who.isEmpty() ? "" : " · " + who) + " · " + time(o.optLong("t"));
    }

    /** open Hisaab with the payments in the address (after #, so it never leaves the phone) and mark them sent */
    static boolean sendToHisaab(Context c, List<JSONObject> items) {
        try {
            JSONArray a = new JSONArray();
            for (JSONObject o : items) a.put(new JSONObject().put("t", o.optLong("t")).put("x", o.optString("x")));
            String b64 = Base64.encodeToString(a.toString().getBytes(StandardCharsets.UTF_8), Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING);
            Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(HISAAB + "#helper=" + b64)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            c.startActivity(i);
            markSent(c, items);
            return true;
        } catch (Exception e) { return false; }
    }

    /* reminder times, e.g. "13:00,18:00,21:30" */
    static String times(Context c) { return p(c).getString("times", "13:00,18:00,21:30"); }
    static void setTimes(Context c, String s) { p(c).edit().putString("times", s).apply(); }
    static boolean on(Context c) { return p(c).getBoolean("on", true); }
    static void setOn(Context c, boolean b) { p(c).edit().putBoolean("on", b).apply(); }
}
