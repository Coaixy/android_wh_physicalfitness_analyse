package com.cmic.data.sdk.log;

import com.tianmu.http.constant.HttpConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e {
    public static String a() {
        return a("da.mmarket.com/udata_v5/");
    }

    public static String b() {
        return HttpConstant.HTTPS;
    }

    public static String c() {
        return a("log2.cmpassport.com:9443");
    }

    private static String a(String str) {
        if (str.contains("http")) {
            return str;
        }
        return b() + str;
    }
}
