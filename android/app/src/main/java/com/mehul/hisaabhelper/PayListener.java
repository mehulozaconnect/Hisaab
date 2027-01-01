package com.mehul.hisaabhelper;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Reads only payment notifications (bank SMS, UPI apps, bank apps). Everything else is ignored and never stored. */
public class PayListener extends NotificationListenerService {

    // UPI and wallet apps: their texts rarely say "account", so Hisaab is told they are UPI
    static final String[] UPI = {
            "com.google.android.apps.nbu.paisa.user", "com.phonepe.app", "net.one97.paytm", "in.org.npci.upiapp",
            "in.amazon.mShop.android.shopping", "com.amazon.mShop.android.shopping", "com.dreamplug.androidapp",
            "com.mobikwik_new", "com.freecharge.android", "money.super.payments", "com.naviapp", "com.whatsapp.w4b.payments"
    };
    // SMS apps (bank alerts arrive here) and well-known bank apps
    static final String[] SMS_BANK = {
            "com.google.android.apps.messaging", "com.samsung.android.messaging", "com.android.mms", "com.oneplus.mms",
            "com.miui.mms", "com.android.messaging", "com.truecaller", "com.coloros.mms",
            "com.snapwork.hdfc", "com.hdfcbank.payzapp", "com.csam.icici.bank.imobile", "com.sbi.lotusintouch", "com.sbi.SBIFreedomPlus",
            "com.axis.mobile", "com.msf.kbank.mobile", "com.rblbank.mobank", "com.idfcfirstbank.optimus", "com.yesbank", "com.indusind.mobile",
            "com.fedmobile", "com.bankofbaroda.mconnect", "com.infrasoft.uboi", "com.aubank.aubankapp", "com.sc.india.breeze"
    };
    static final Pattern AMT = Pattern.compile("(?:rs\\.?|inr|₹)\\s*([0-9][0-9,]*(?:\\.[0-9]{1,2})?)", Pattern.CASE_INSENSITIVE);
    static final Pattern DEBIT = Pattern.compile("\\b(debited|spent|paid|sent|withdrawn|withdrawal|deducted|purchase|charged|transferred|payment of|txn of|transaction of)\\b", Pattern.CASE_INSENSITIVE);
    static final Pattern CREDIT = Pattern.compile("\\b(credited|received|deposited|refund(ed)?|cashback|reversed|sent you|added to your)\\b", Pattern.CASE_INSENSITIVE);
    static final Pattern SKIP = Pattern.compile("\\botp\\b|one.time.password|verification code|will be (debited|credited|deducted|charged)|has requested|collect request|requested money|request(ed)? (of|for) (rs|inr|₹)|\\bis due\\b|\\bdue (on|by|date)\\b|min(imum)? (amount|amt) due|total (amount|amt) due|\\bfailed\\b|\\bdeclined\\b|\\bunsuccessful\\b|pre-?approved|\\boffer\\b|\\bwin\\b|up to (rs|inr|₹)|reminder|scheduled|autopay (set|created)|mandate", Pattern.CASE_INSENSITIVE);
    static final Pattern HINT = Pattern.compile("\\b(a/c|acct|account|card|upi|vpa|imps|neft|rtgs|ref|wallet|bank)\\b", Pattern.CASE_INSENSITIVE);
    static final Pattern WHO = Pattern.compile("\\b(?:paid to|sent to|payment to|to|at|from)\\s+([A-Za-z][A-Za-z0-9 .&'_-]{1,32}?)(?=\\s+(?:on|via|ref|upi|using|for|is|has|a/c|with|by|in)\\b|\\s*[.,;:()!]|\\s*$)", Pattern.CASE_INSENSITIVE);
    static final Pattern SENT_YOU = Pattern.compile("^(.{2,40}?)\\s+sent you\\s+((?:rs\\.?|inr|₹)\\s*[0-9][0-9,]*(?:\\.[0-9]{1,2})?)", Pattern.CASE_INSENSITIVE);

    static boolean in(String[] list, String pkg) { for (String s : list) if (s.equals(pkg)) return true; return false; }

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        try {
            String pkg = sbn.getPackageName();
            if (pkg == null || pkg.equals(getPackageName())) return;
            boolean upi = in(UPI, pkg), smsBank = in(SMS_BANK, pkg);
            String lp = pkg.toLowerCase(Locale.ROOT);
            if (!upi && !smsBank && !(lp.contains("bank") || lp.contains(".upi") || lp.contains("mms") || lp.contains("messag"))) return;
            Notification n = sbn.getNotification();
            if (n == null || (n.flags & Notification.FLAG_GROUP_SUMMARY) != 0) return;
            Bundle e = n.extras;
            CharSequence title = e.getCharSequence(Notification.EXTRA_TITLE), text = e.getCharSequence(Notification.EXTRA_TEXT), big = e.getCharSequence(Notification.EXTRA_BIG_TEXT);
            String body = (big != null && big.length() > 0 ? big : text != null ? text : "").toString();
            String t = title == null ? "" : title.toString();
            handle(this, (upi ? t + ". " + body : (AMT.matcher(t).find() ? t + ". " : "") + body).trim(), upi, pkg, sbn.getPostTime());
        } catch (Exception ignored) { }
    }

    /** decide whether a notification text is a payment; if so keep it for the next reminder */
    static void handle(android.content.Context c, String raw, boolean upi, String src, long when) {
        String x = raw.replaceAll("\\s+", " ").trim();
        if (x.length() < 10 || SKIP.matcher(x).find()) return;
        Matcher sy = SENT_YOU.matcher(x);
        if (sy.find()) x = "Received " + sy.group(2) + " from " + sy.group(1).trim() + ". " + x.substring(sy.end()).trim();
        Matcher am = AMT.matcher(x);
        double amt = -1;
        while (am.find()) {
            String before = x.substring(Math.max(0, am.start() - 22), am.start()).toLowerCase(Locale.ROOT);
            if (before.matches(".*(avl|avail|available|bal|balance|limit|outstanding|due)[^0-9]{0,16}$")) continue;
            try { amt = Double.parseDouble(am.group(1).replace(",", "")); } catch (Exception ignored) { }
            if (amt > 0) break;
        }
        if (amt <= 0) return;
        Matcher dm = DEBIT.matcher(x), cm = CREDIT.matcher(x);
        boolean d = dm.find(), cr = cm.find();
        if (!d && !cr) return;
        boolean incoming = cr && (!d || cm.start() < dm.start());
        if (!HINT.matcher(x).find()) { if (upi) x = x + " (UPI)"; else return; }
        String who = null; Matcher w = WHO.matcher(x);
        while (w.find()) { String s = w.group(1).trim(); if (!s.matches("(?i)(a/?c|ac|acct|account|your|vpa|card|upi|bank|xx+\\d*|\\d+|rs|inr|self|mobile).*")) { who = s; break; } }
        Store.add(c, when, amt, incoming, who, x, src);
    }
}
