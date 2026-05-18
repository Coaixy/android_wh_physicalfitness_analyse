package com.opos.cmn.biz.monitor;

import android.content.Context;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static final String f7330a = "e";

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f7331a;
        public final boolean b;

        public a(String str, boolean z) {
            this.f7331a = str;
            this.b = z;
        }
    }

    public static a a(Context context, String str, MonitorEvent monitorEvent) {
        String str2 = str;
        for (String str3 : c.f7329a) {
            String b = b(context, str3, monitorEvent);
            if (b != null) {
                str2 = a(str2, str3, b(b));
            }
        }
        return new a(str2, a(str));
    }

    public static String b(Context context) {
        String b = com.opos.cmn.an.h.e.a.b(context);
        return ("none".equals(b) || TextUtils.isEmpty(b)) ? "UNKNOWN" : b;
    }

    private static String c(Context context) {
        try {
            return System.getProperty("http.agent");
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c(f7330a, "getUA", e);
            return "";
        }
    }

    public static String a(Context context) {
        String h = com.opos.cmn.an.h.c.a.h(context);
        return ("none".equals(h) || TextUtils.isEmpty(h)) ? "UNKNOWN" : h.toUpperCase();
    }

    private static String b(Context context, String str, MonitorEvent monitorEvent) {
        String str2;
        String str3;
        int h;
        str.hashCode();
        switch (str) {
            case "$c$":
                return com.opos.cmn.an.c.b.b();
            case "$h$":
                try {
                    return String.valueOf(com.opos.cmn.an.h.f.a.c(context));
                } catch (Exception e) {
                    e = e;
                    str2 = f7330a;
                    str3 = "get height fail";
                    com.opos.cmn.an.f.a.b(str2, str3, e);
                    return String.valueOf(0);
                }
            case "$m$":
                return com.opos.cmn.an.c.c.a();
            case "$t$":
                return String.valueOf(System.currentTimeMillis());
            case "$w$":
                try {
                    return String.valueOf(com.opos.cmn.an.h.f.a.b(context));
                } catch (Exception e2) {
                    e = e2;
                    str2 = f7330a;
                    str3 = "get width fail";
                    com.opos.cmn.an.f.a.b(str2, str3, e);
                    return String.valueOf(0);
                }
            case "$as$":
                return monitorEvent.i();
            case "$av$":
                return com.opos.cmn.an.h.d.a.c(context, context.getPackageName());
            case "$bd$":
                return com.opos.cmn.biz.a.b.a(context);
            case "$ca$":
                return b(context);
            case "$ci$":
                h = monitorEvent.h();
                return String.valueOf(h);
            case "$cp$":
                return monitorEvent.f();
            case "$cr$":
                return monitorEvent.g();
            case "$ct$":
            case "$rf$":
                return "";
            case "$dx$":
                h = monitorEvent.b();
                return String.valueOf(h);
            case "$dy$":
                h = monitorEvent.c();
                return String.valueOf(h);
            case "$jr$":
                return monitorEvent.j();
            case "$nt$":
                return a(context);
            case "$os$":
                return "android";
            case "$ov$":
                return com.opos.cmn.an.c.c.c();
            case "$rg$":
                return com.opos.cmn.biz.a.d.a(context);
            case "$ua$":
                return c(context);
            case "$ux$":
                h = monitorEvent.d();
                return String.valueOf(h);
            case "$uy$":
                h = monitorEvent.e();
                return String.valueOf(h);
            case "$lan$":
                return com.opos.cmn.an.c.b.a();
            case "$pkg$":
                return context.getPackageName();
            case "$progress$":
                h = monitorEvent.a();
                return String.valueOf(h);
            case "$ckid$":
                return UUID.randomUUID().toString() + System.currentTimeMillis();
            case "__CONTENT__":
                return monitorEvent.k();
            default:
                return null;
        }
    }

    public static String a(String str, String str2, String str3) {
        return a(str, str2, str3, -1, false);
    }

    private static String b(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() <= 0) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    private static String a(String str, String str2, String str3, int i, boolean z) {
        String str4;
        int i2;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str3 == null || i == 0) {
            return str;
        }
        if (z) {
            str4 = str.toLowerCase();
            str2 = str2.toLowerCase();
        } else {
            str4 = str;
        }
        int i3 = 0;
        int indexOf = str4.indexOf(str2, 0);
        if (indexOf == -1) {
            return str;
        }
        int length = str2.length();
        int length2 = str3.length() - length;
        if (length2 < 0) {
            length2 = 0;
        }
        if (i < 0) {
            i2 = 16;
        } else {
            i2 = 64;
            if (i <= 64) {
                i2 = i;
            }
        }
        StringBuilder sb = new StringBuilder(str.length() + (length2 * i2));
        while (indexOf != -1) {
            sb.append(str.substring(i3, indexOf));
            sb.append(str3);
            i3 = indexOf + length;
            i--;
            if (i == 0) {
                break;
            }
            indexOf = str4.indexOf(str2, i3);
        }
        sb.append(str.substring(i3));
        return sb.toString();
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.indexOf("mix_in") >= 0;
    }
}
