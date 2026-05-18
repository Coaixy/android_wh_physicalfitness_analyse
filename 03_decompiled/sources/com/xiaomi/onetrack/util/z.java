package com.xiaomi.onetrack.util;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class z {
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{80, 14, 15, Ascii.ETB, Ascii.FS, 81, 0, 10, 95, 89, Ascii.EM, 9, 93, 4, Ascii.SYN, 75, 5, 91, 10, 75, 71, 68, 94, 10, Ascii.GS, Ascii.ESC}, "3ab9d8");

    /* renamed from: a, reason: collision with root package name */
    public static final String f12030a = ijiami_1011.s.s.s.d(new byte[]{101, Ascii.SYN}, "980e73");
    public static final String b = ijiami_1011.s.s.s.d(new byte[]{77}, "ac6cea");

    public static List<String> a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] split = str.split(str2);
            if (split == null || split.length <= 0) {
                return null;
            }
            return Arrays.asList(split);
        } catch (Exception e) {
            p.b(c, ijiami_1011.s.s.s.d(new byte[]{100, Ascii.ETB, 17, 88, 86, 84, 53, 10, 126, 89, 68, Ascii.DC2, Ascii.ETB, 6, 17, 67, 87, 65, 91, 69}, "7cc183") + e.getMessage());
            return null;
        }
    }

    public static boolean b(String str) {
        return (str == null || str.length() == 0 || str.equals("") || str.equals(ijiami_1011.s.s.s.d(new byte[]{86, 71, 91, 90}, "82769b"))) ? false : true;
    }

    public static Set<String> a(String str, String str2, String str3) {
        HashSet hashSet = new HashSet();
        try {
            String[] strArr = null;
            String[] split = TextUtils.isEmpty(str) ? null : str.split(str3);
            if (split != null && split.length > 0) {
                hashSet.addAll(Arrays.asList(split));
            }
            if (!TextUtils.isEmpty(str2)) {
                strArr = str2.split(str3);
            }
            if (strArr != null && strArr.length > 0) {
                hashSet.addAll(Arrays.asList(strArr));
            }
        } catch (Exception e) {
            p.b(c, ijiami_1011.s.s.s.d(new byte[]{9, 82, SignedBytes.MAX_POWER_OF_TWO, 4, 81, 54, 0, Ascii.ETB, 83, 93, 68, 70, 1, 69, SignedBytes.MAX_POWER_OF_TWO, 12, 70, 92, 65}, "d72c4f") + e.getMessage());
        }
        return hashSet;
    }

    public static boolean a(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
