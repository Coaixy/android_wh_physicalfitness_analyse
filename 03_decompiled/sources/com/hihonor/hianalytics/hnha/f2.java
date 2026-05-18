package com.hihonor.hianalytics.hnha;

import android.content.Context;
import android.text.TextUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class f2 {
    public static Long a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return Long.valueOf(new SimpleDateFormat("yyyyMMddHHmmssSSS").parse(str).getTime());
        } catch (ParseException unused) {
            j2.g("V1Common", "timestampAdapter: convertBisdkTime failed to parse time");
            return -1L;
        }
    }

    public static void b(Context context) {
        com.hihonor.hianalytics.util.p.b("global_v2", "v1cacheHandleFlag", true);
    }

    public static boolean a(Context context) {
        return com.hihonor.hianalytics.util.p.a("global_v2", "v1cacheHandleFlag", false);
    }
}
