package com.oplus.instant.router.g;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.umeng.analytics.pro.bm;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static volatile String f7115a;
    private static String b = "com." + b() + ".instant.platform";
    private static String c = "com." + b() + ".instant.platform.tv";

    public static String a() {
        return "1.4.0_22030b1_230523";
    }

    private static String b() {
        return a.a("bmVhcm1l");
    }

    public static int c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(d(context), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            d.a("VersionUtil", e);
            return -1;
        }
    }

    public static String d(Context context) {
        if (!TextUtils.isEmpty(f7115a)) {
            return f7115a;
        }
        f7115a = j(context);
        return f7115a;
    }

    public static int e(Context context) {
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(d(context), 128);
            if (applicationInfo != null && (obj = applicationInfo.metaData.get(bm.aj)) != null && (obj instanceof Integer)) {
                return Integer.parseInt(String.valueOf(obj).substring(0, 4));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static String f(Context context) {
        int e = e(context);
        int h = h(context);
        int i = i(context);
        if (-1 == e || -1 == h || -1 == i) {
            return "-1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(h);
        sb.append("/");
        sb.append(e);
        sb.append("/");
        sb.append(i);
        try {
            return URLEncoder.encode(sb.toString(), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return sb.toString();
        }
    }

    private static int g(Context context) {
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(d(context), 128);
            if (applicationInfo != null && (obj = applicationInfo.metaData.get("platformVersion")) != null && (obj instanceof Integer)) {
                return ((Integer) obj).intValue();
            }
        } catch (Exception e) {
            d.a("VersionUtil", e);
        }
        return -1;
    }

    private static int h(Context context) {
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(d(context), 128);
            if (applicationInfo != null && (obj = applicationInfo.metaData.get(bm.aj)) != null && (obj instanceof Integer)) {
                return ((Integer) obj).intValue();
            }
        } catch (Exception e) {
            d.a("VersionUtil", e);
        }
        return -1;
    }

    private static int i(Context context) {
        Object obj;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(d(context), 128);
            if (applicationInfo != null && (obj = applicationInfo.metaData.get("biz_version")) != null && (obj instanceof Integer)) {
                return ((Integer) obj).intValue();
            }
        } catch (Exception e) {
            d.a("VersionUtil", e);
        }
        return -1;
    }

    private static String j(Context context) {
        return com.oplus.instant.router.a.a() ? c(context, "com.oplus.instant.platform") ? "com.oplus.instant.platform" : c(context, b) ? b : "" : com.oplus.instant.router.a.b() ? c(context, "com.oplus.instant.platform.tv") ? "com.oplus.instant.platform.tv" : c(context, c) ? c : "" : "";
    }

    public static String a(Context context) {
        if (b(context)) {
            int g = g(context);
            int h = h(context);
            int i = i(context);
            if (-1 != g && -1 != h && -1 != i) {
                StringBuilder sb = new StringBuilder();
                sb.append(h);
                sb.append("/");
                sb.append(g);
                sb.append("/");
                sb.append(i);
                try {
                    return URLEncoder.encode(sb.toString(), "UTF-8");
                } catch (UnsupportedEncodingException unused) {
                    return sb.toString();
                }
            }
        }
        return "-1";
    }

    public static boolean b(Context context) {
        return !TextUtils.isEmpty(d(context));
    }

    private static boolean c(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 128) != null;
        } catch (Exception e) {
            d.a("VersionUtil", e);
            return false;
        }
    }

    private static boolean a(Context context, int i) {
        return g(context) >= i;
    }

    public static boolean b(Context context, String str) {
        if (TextUtils.isEmpty(str) || !str.contains("min")) {
            return true;
        }
        Uri parse = Uri.parse(str);
        return parse != null && (TextUtils.isEmpty(parse.getQueryParameter("min")) || a(context, str));
    }

    public static boolean a(Context context, String str) {
        Uri parse;
        if (!TextUtils.isEmpty(str) && (parse = Uri.parse(str)) != null) {
            String queryParameter = parse.getQueryParameter("min");
            if (!TextUtils.isEmpty(queryParameter)) {
                try {
                    int parseInt = Integer.parseInt(queryParameter);
                    if (parseInt >= 100) {
                        return a(context, parseInt);
                    }
                    return false;
                } catch (NumberFormatException e) {
                    d.a("VersionUtil", e);
                }
            }
        }
        return false;
    }
}
