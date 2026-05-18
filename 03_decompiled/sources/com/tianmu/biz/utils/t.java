package com.tianmu.biz.utils;

import java.text.SimpleDateFormat;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class t {
    static {
        new SimpleDateFormat("yyyy-MM-dd");
    }

    public static long a() {
        return System.currentTimeMillis();
    }

    public static long b() {
        return System.currentTimeMillis() / 1000;
    }
}
