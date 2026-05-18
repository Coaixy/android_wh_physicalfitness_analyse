package com.xiaomi.push.service;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class aj {

    /* renamed from: a, reason: collision with root package name */
    private static long f12350a = 0;

    /* renamed from: a, reason: collision with other field name */
    private static String f959a = "";

    public static String a() {
        if (TextUtils.isEmpty(f959a)) {
            f959a = com.xiaomi.push.bc.a(4);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f959a);
        long j = f12350a;
        f12350a = 1 + j;
        sb.append(j);
        return sb.toString();
    }

    public static String b() {
        return com.xiaomi.push.bc.a(32);
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 32) {
            return str;
        }
        try {
            return "BlockId_" + str.substring(8);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("Exception occurred when filtering registration packet id for log. ".concat(String.valueOf(e)));
            return "UnexpectedId";
        }
    }
}
