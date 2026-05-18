package com.tianmu.biz.utils;

import android.text.TextUtils;
import java.util.TimeZone;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c1 {

    /* renamed from: a, reason: collision with root package name */
    private static String f10383a;

    public static long a() {
        return com.tianmu.c.p.o.h().c() / 1000;
    }

    public static String b() {
        String str;
        try {
            if (TextUtils.isEmpty(f10383a)) {
                str = TimeZone.getDefault().getDisplayName(false, 0);
                f10383a = str;
            } else {
                str = f10383a;
            }
            return str;
        } catch (AssertionError | Exception unused) {
            return "";
        }
    }

    public static String a(long j) {
        try {
            return String.format("%.6f", Double.valueOf((j / 1000) + ((j % 1000) / 1000.0d)));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(long j) {
        try {
            return String.format("%.9f", Double.valueOf((j / 1000) + ((j % 1000) / 1000.0d)));
        } catch (Exception unused) {
            return null;
        }
    }
}
