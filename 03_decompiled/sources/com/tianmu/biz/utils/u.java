package com.tianmu.biz.utils;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private static String f10395a = "TIANMU_ID_SAVE_KEY";

    public static String a(Context context) {
        try {
            return t0.a(context, f10395a);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            t0.b(context, f10395a, str);
        } catch (Exception unused) {
        }
    }
}
