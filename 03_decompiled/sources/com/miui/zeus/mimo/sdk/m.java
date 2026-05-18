package com.miui.zeus.mimo.sdk;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public static int f6796a = 1;
    public static String b;

    static {
        Looper.getMainLooper().getThread().getId();
        b = "";
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("".equals(b) ? ijiami_1011.s.s.s.d(new byte[]{119, 119, Ascii.DC4, 97, 47, 96, 38, 44, 124, Ascii.GS}, "6391c5") : b);
        sb.append(str);
        return sb.toString();
    }

    public static void b(String str, String str2) {
        if (f6796a >= 0) {
            a(a(str), str2, 0);
        }
    }

    public static String c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return !str.contains(str2) ? str : str.substring(str.lastIndexOf(str2) + 1);
    }

    public static void d(String str, String str2) {
        if (f6796a >= 2) {
            a(a(str), str2, 2);
        }
    }

    public static void e(String str, String str2) {
        if (f6796a >= 1) {
            a(a(str), str2, 1);
        }
    }

    public static String a(String str, Throwable th) {
        return str + "\n" + Patterns.IP_ADDRESS.matcher(Log.getStackTraceString(th)).replaceAll(ijiami_1011.s.s.s.d(new byte[]{75, Ascii.ETB, Ascii.RS, Ascii.US, 73, Ascii.GS, 75}, "a941c3"));
    }

    public static void b(String str, String str2, Throwable th) {
        if (f6796a >= 0) {
            Log.e(a(str), a(str2, th));
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (f6796a >= 1) {
            a(str);
            a(str2, th);
        }
    }

    public static void a(String str, String str2) {
        if (f6796a >= 3) {
            a(a(str), str2, 3);
        }
    }

    public static void a(String str, String str2, int i) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        int length = str2.length() / 3000;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = i2 * 3000;
            i2++;
            int min = Math.min(str2.length(), i2 * 3000);
            if (i3 < min) {
                String substring = str2.substring(i3, min);
                if (i == 0) {
                    Log.e(str, substring);
                }
            }
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (f6796a >= 3) {
            a(str);
            a(str2, th);
        }
    }
}
