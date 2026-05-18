package com.opos.cmn.biz.requeststatistic;

import android.content.Context;
import android.text.TextUtils;
import com.opos.cmn.envdev.api.EnvDevConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {
    public static String a(Context context) {
        String str = "";
        if (context == null) {
            return "";
        }
        try {
            str = EnvDevConfig.getReportErrorUrl(context);
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(str)) {
            return com.opos.cmn.biz.c.b.a.a(context);
        }
        com.opos.cmn.an.f.a.b("Utils", "getReportUrl pub=" + com.opos.cmn.biz.c.b.a.a(context));
        return str;
    }

    public static boolean b(Context context) {
        return com.opos.cmn.biz.c.b.a.a();
    }
}
