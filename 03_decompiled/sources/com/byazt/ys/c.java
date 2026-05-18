package com.byazt.ys;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 999, 169})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c {
    public static void st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            st(str2);
        }
    }

    private static void st(String str) {
        throw new IllegalArgumentException(str);
    }
}
