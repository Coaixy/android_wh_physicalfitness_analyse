package com.byazt.hd;

import android.os.Build;
import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 874, 25})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class dw {
    public static volatile String st;

    public static String st() {
        if (!TextUtils.isEmpty(st)) {
            return st;
        }
        String str = Build.MODEL;
        st = str;
        return str;
    }
}
