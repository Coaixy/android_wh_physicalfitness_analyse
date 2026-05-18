package com.byazt.hd;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 874, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f {
    private static void ix(String str) {
        throw new IllegalArgumentException(str);
    }

    public static void st(Object obj, String str) {
        if (obj == null) {
            ix(str);
        }
    }

    public static void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ix(str2);
        }
    }

    public static void st(boolean z, String str) {
        if (z) {
            return;
        }
        ix(str);
    }

    public static void st(String str) {
        ix(str);
    }
}
