package com.byazt.xe;

import android.os.Build;
import android.text.TextUtils;
import com.igexin.assist.util.AssistUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;

@com.byazt.od.st(st = {0, 1, 292, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static boolean st = false;

    private static String ix(String str) {
        BufferedReader bufferedReader;
        String str2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str))).getInputStream()), 1024);
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            str2 = bufferedReader.readLine();
            bufferedReader.close();
            re.st(bufferedReader);
            return str2;
        } catch (Throwable unused2) {
            re.st(bufferedReader);
            return str2;
        }
    }

    public static boolean k() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static boolean l() {
        if (!st) {
            try {
                Class.forName("miui.os.Build");
                com.byazt.yz.ix.st = true;
                st = true;
                return true;
            } catch (Exception unused) {
                st = true;
            }
        }
        return com.byazt.yz.ix.st;
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            str = st();
        }
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("emotionui")) {
            return ix();
        }
        return true;
    }

    public static String st() {
        return ix("ro.build.version.emui");
    }

    public static boolean ix() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith(AssistUtils.BRAND_HW)) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase(Locale.getDefault()).startsWith(AssistUtils.BRAND_HW)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
