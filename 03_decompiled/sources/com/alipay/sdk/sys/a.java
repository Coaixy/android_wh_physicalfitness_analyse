package com.alipay.sdk.sys;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.util.c;
import com.alipay.sdk.util.k;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2390a = "\"&";
    public static final String b = "&";
    public static final String c = "bizcontext=\"";
    public static final String d = "bizcontext=";
    public static final String e = "\"";
    public static final String f = "appkey";
    public static final String g = "ty";
    public static final String h = "sv";
    public static final String i = "an";
    public static final String j = "setting";
    public static final String k = "av";
    public static final String l = "sdk_start_time";
    public static final String m = "extInfo";
    public static final String n = "ap_link_token";
    public static final String o = "act_info";
    public static final String p = "UTF-8";
    public final String q;
    public final long r;
    public final int s;
    public final String t;
    public final com.alipay.sdk.app.statistic.b u;
    private String v;
    private String w;
    private Context x;
    private final ActivityInfo y;

    public a(Context context, String str, String str2) {
        String str3;
        this.v = "";
        this.w = "";
        this.x = null;
        boolean isEmpty = TextUtils.isEmpty(str2);
        this.u = new com.alipay.sdk.app.statistic.b(context, isEmpty);
        String c2 = c(str, this.w);
        this.q = c2;
        this.r = SystemClock.elapsedRealtime();
        this.s = k.d();
        ActivityInfo h2 = k.h(context);
        this.y = h2;
        this.t = str2;
        if (!isEmpty) {
            com.alipay.sdk.app.statistic.a.b(this, com.alipay.sdk.app.statistic.b.b, "eptyp", str2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + c2);
            if (h2 != null) {
                str3 = h2.name + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + h2.launchMode;
            } else {
                str3 = com.igexin.push.core.b.m;
            }
            com.alipay.sdk.app.statistic.a.b(this, com.alipay.sdk.app.statistic.b.b, "actInfo", str3);
            com.alipay.sdk.app.statistic.a.b(this, com.alipay.sdk.app.statistic.b.b, NotificationCompat.CATEGORY_SYSTEM, k.a(this));
        }
        try {
            this.x = context.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.v = packageInfo.versionName;
            this.w = packageInfo.packageName;
        } catch (Exception e2) {
            c.a(e2);
        }
        if (!isEmpty) {
            com.alipay.sdk.app.statistic.a.a(this, com.alipay.sdk.app.statistic.b.b, "u" + k.d());
            com.alipay.sdk.app.statistic.a.b(this, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.K, "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.app.statistic.a.a(context, this, str, this.q);
        }
        if (isEmpty || !com.alipay.sdk.data.a.p().n()) {
            return;
        }
        com.alipay.sdk.data.a.p().a(this, this.x);
    }

    public static a a() {
        return null;
    }

    private JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(n, this.q);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public String b() {
        return this.w;
    }

    public String c() {
        return this.v;
    }

    public Context d() {
        return this.x;
    }

    private boolean b(String str) {
        return !str.contains(f2390a);
    }

    private String c(String str) {
        try {
            String a2 = a(str, "&", d);
            if (TextUtils.isEmpty(a2)) {
                str = str + "&" + b(d, "");
            } else {
                int indexOf = str.indexOf(a2);
                str = str.substring(0, indexOf) + a(a2, d, "", true) + str.substring(indexOf + a2.length());
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    private String d(String str) {
        try {
            String a2 = a(str, f2390a, c);
            if (TextUtils.isEmpty(a2)) {
                return str + "&" + b(c, "\"");
            }
            if (!a2.endsWith("\"")) {
                a2 = a2 + "\"";
            }
            int indexOf = str.indexOf(a2);
            return str.substring(0, indexOf) + a(a2, c, "\"", false) + str.substring(indexOf + a2.length());
        } catch (Throwable unused) {
            return str;
        }
    }

    public String a(String str) {
        return (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) ? str : b(str) ? c(str) : d(str);
    }

    /* renamed from: com.alipay.sdk.sys.a$a, reason: collision with other inner class name */
    public static final class C0076a {

        /* renamed from: a, reason: collision with root package name */
        private static final HashMap<UUID, a> f2391a = new HashMap<>();
        private static final HashMap<String, a> b = new HashMap<>();
        private static final String c = "i_uuid_b_c";

        public static void a(a aVar, Intent intent) {
            if (aVar == null || intent == null) {
                return;
            }
            UUID randomUUID = UUID.randomUUID();
            f2391a.put(randomUUID, aVar);
            intent.putExtra(c, randomUUID);
        }

        public static a a(Intent intent) {
            if (intent == null) {
                return null;
            }
            Serializable serializableExtra = intent.getSerializableExtra(c);
            if (serializableExtra instanceof UUID) {
                return f2391a.remove((UUID) serializableExtra);
            }
            return null;
        }

        public static void a(a aVar, String str) {
            if (aVar == null || TextUtils.isEmpty(str)) {
                return;
            }
            b.put(str, aVar);
        }

        public static a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return b.remove(str);
        }
    }

    private String b(String str, String str2) throws JSONException, UnsupportedEncodingException {
        return str + a("", "") + str2;
    }

    private String a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(str2);
        for (int i2 = 0; i2 < split.length; i2++) {
            if (!TextUtils.isEmpty(split[i2]) && split[i2].startsWith(str3)) {
                return split[i2];
            }
        }
        return null;
    }

    private static String c(String str, String str2) {
        try {
            Locale locale = Locale.getDefault();
            if (str == null) {
                str = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            return String.format("EP%s%s_%s", "1", k.f(String.format(locale, "%s%s%d%s", str, str2, Long.valueOf(System.currentTimeMillis()), UUID.randomUUID().toString())), Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
            return "-";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007d A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:2:0x0000, B:4:0x0024, B:7:0x0036, B:9:0x0055, B:10:0x0074, B:12:0x007d, B:13:0x0080, B:18:0x002f), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0055 A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:2:0x0000, B:4:0x0024, B:7:0x0036, B:9:0x0055, B:10:0x0074, B:12:0x007d, B:13:0x0080, B:18:0x002f), top: B:1:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2d
            r0.<init>()     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = "appkey"
            java.lang.String r2 = "2014052600006128"
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = "ty"
            java.lang.String r2 = "and_lite"
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = "sv"
            java.lang.String r2 = "h.a.3.7.9"
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r4.w     // Catch: java.lang.Throwable -> L2d
            java.lang.String r2 = "setting"
            boolean r1 = r1.contains(r2)     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L2f
            android.content.Context r1 = r4.x     // Catch: java.lang.Throwable -> L2d
            boolean r1 = com.alipay.sdk.util.k.b(r1)     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L36
            goto L2f
        L2d:
            r5 = move-exception
            goto L85
        L2f:
            java.lang.String r1 = "an"
            java.lang.String r2 = r4.w     // Catch: java.lang.Throwable -> L2d
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L2d
        L36:
            java.lang.String r1 = "av"
            java.lang.String r2 = r4.v     // Catch: java.lang.Throwable -> L2d
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = "sdk_start_time"
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2d
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = "extInfo"
            org.json.JSONObject r2 = r4.e()     // Catch: java.lang.Throwable -> L2d
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = "act_info"
            android.content.pm.ActivityInfo r2 = r4.y     // Catch: java.lang.Throwable -> L2d
            if (r2 == 0) goto L72
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r2.<init>()     // Catch: java.lang.Throwable -> L2d
            android.content.pm.ActivityInfo r3 = r4.y     // Catch: java.lang.Throwable -> L2d
            java.lang.String r3 = r3.name     // Catch: java.lang.Throwable -> L2d
            r2.append(r3)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r3 = "|"
            r2.append(r3)     // Catch: java.lang.Throwable -> L2d
            android.content.pm.ActivityInfo r3 = r4.y     // Catch: java.lang.Throwable -> L2d
            int r3 = r3.launchMode     // Catch: java.lang.Throwable -> L2d
            r2.append(r3)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L2d
            goto L74
        L72:
            java.lang.String r2 = "null"
        L74:
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L2d
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L80
            r0.put(r5, r6)     // Catch: java.lang.Throwable -> L2d
        L80:
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L2d
            return r5
        L85:
            com.alipay.sdk.util.c.a(r5)
            java.lang.String r5 = ""
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.sys.a.a(java.lang.String, java.lang.String):java.lang.String");
    }

    private String a(String str, String str2, String str3, boolean z) throws JSONException, UnsupportedEncodingException {
        JSONObject jSONObject;
        String substring = str.substring(str2.length());
        boolean z2 = false;
        String substring2 = substring.substring(0, substring.length() - str3.length());
        if (substring2.length() >= 2 && substring2.startsWith("\"") && substring2.endsWith("\"")) {
            jSONObject = new JSONObject(substring2.substring(1, substring2.length() - 1));
            z2 = true;
        } else {
            jSONObject = new JSONObject(substring2);
        }
        if (!jSONObject.has("appkey")) {
            jSONObject.put("appkey", com.alipay.sdk.cons.a.f);
        }
        if (!jSONObject.has(g)) {
            jSONObject.put(g, "and_lite");
        }
        if (!jSONObject.has(h)) {
            jSONObject.put(h, "h.a.3.7.9");
        }
        if (!jSONObject.has(i) && (!this.w.contains(j) || !k.b(this.x))) {
            jSONObject.put(i, this.w);
        }
        if (!jSONObject.has(k)) {
            jSONObject.put(k, this.v);
        }
        if (!jSONObject.has(l)) {
            jSONObject.put(l, System.currentTimeMillis());
        }
        if (!jSONObject.has(m)) {
            jSONObject.put(m, e());
        }
        String jSONObject2 = jSONObject.toString();
        if (z2) {
            jSONObject2 = "\"" + jSONObject2 + "\"";
        }
        return str2 + jSONObject2 + str3;
    }

    public static HashMap<String, String> a(a aVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (aVar != null) {
            hashMap.put("sdk_ver", "15.7.9");
            hashMap.put("app_name", aVar.w);
            hashMap.put("token", aVar.q);
            hashMap.put("call_type", aVar.t);
            hashMap.put("ts_api_invoke", String.valueOf(aVar.r));
        }
        return hashMap;
    }
}
