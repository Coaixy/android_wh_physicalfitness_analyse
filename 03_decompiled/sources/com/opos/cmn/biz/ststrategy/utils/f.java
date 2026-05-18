package com.opos.cmn.biz.ststrategy.utils;

import android.content.Context;
import android.text.TextUtils;
import com.opos.cmn.envdev.api.EnvDevConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static final String f7360a = "f";

    public static String a(Context context) {
        String str = "";
        if (context == null) {
            return "";
        }
        try {
            str = EnvDevConfig.getSTConfigUrl(context);
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(str)) {
            return "https://stg-data.ads.heytapmobi.com/proxy/strategy/";
        }
        com.opos.cmn.an.f.a.b(f7360a, "getSTConfigUrl pub=https://stg-data.ads.heytapmobi.com/proxy/strategy/");
        return str;
    }

    public static boolean b(Context context) {
        boolean z = false;
        if (context != null) {
            try {
                if (com.opos.cmn.biz.a.d.a(context).equalsIgnoreCase(d.b(context))) {
                    z = true;
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c(f7360a, "", e);
            }
        }
        com.opos.cmn.an.f.a.b(f7360a, "isLastRegion=" + z);
        return z;
    }

    public static boolean a(String str) {
        return str == null || "".equals(str.trim());
    }
}
