package com.miui.zeus.mimo.sdk;

import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h9 {
    public static String a(String str) {
        return ijiami_1011.s.s.s.d(new byte[]{121, 38, 75, 52, 124, 99, 38, 44, 124, Ascii.GS}, "8bfd06") + str;
    }

    public static void a(String str, String str2) {
        a(a(str), str2, 0);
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
        Log.e(a(str), str2 + "\n" + Patterns.IP_ADDRESS.matcher(Log.getStackTraceString(th)).replaceAll(ijiami_1011.s.s.s.d(new byte[]{26, Ascii.ETB, Ascii.RS, 79, 79, Ascii.CAN, 75}, "094ae6")));
    }
}
