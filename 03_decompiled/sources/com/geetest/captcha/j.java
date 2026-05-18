package com.geetest.captcha;

import android.content.Context;
import android.text.TextUtils;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class j {
    public static void a(Context context, long j) {
        try {
            context.getSharedPreferences("gt_fp", 0).edit().putLong("gt_ts", j).apply();
        } catch (Exception unused) {
        }
    }

    public static String a(Context context, String str) {
        String str2;
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes);
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < digest.length; i++) {
                char[] cArr = q.f4249a;
                sb.append(cArr[(digest[i] >> 4) & 15]);
                sb.append(cArr[digest[i] & 15]);
            }
            str2 = sb.toString();
        } catch (Exception unused) {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2) || "$unknown".equals(str2)) {
            return null;
        }
        try {
            context.getSharedPreferences("gt_fp", 0).edit().putString("gt_fp", str2).apply();
        } catch (Exception unused2) {
        }
        return str2;
    }
}
