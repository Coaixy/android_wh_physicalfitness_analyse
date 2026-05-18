package com.opos.cmn.b.a;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static String a(Date date) {
        if (date != null) {
            try {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS").format(date);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("DateTool", "getTimeToMil", e);
            }
        }
        return "";
    }

    public static String b() {
        try {
            return a(a());
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("DateTool", "getNowTimeToMil", e);
            return "";
        }
    }

    public static long c() {
        return System.currentTimeMillis();
    }

    public static Date a() {
        return new Date();
    }
}
