package com.alipay.sdk.tid;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alipay.sdk.encrypt.e;
import com.alipay.sdk.util.c;
import java.util.Random;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2393a = "alipay_tid_storage";
    public static final String b = "tidinfo";
    public static final String c = "tid";
    public static final String d = "client_key";
    public static final String e = "timestamp";
    public static final String f = "vimei";
    public static final String g = "vimsi";
    private static Context h;
    private static a n;
    private String i;
    private String j;
    private long k;
    private String l;
    private String m;
    private boolean o = false;

    public static synchronized a a(Context context) {
        a aVar;
        synchronized (a.class) {
            try {
                if (n == null) {
                    n = new a();
                }
                if (h == null) {
                    n.b(context);
                }
                aVar = n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    private void b(Context context) {
        if (context != null) {
            h = context.getApplicationContext();
        }
        if (this.o) {
            return;
        }
        this.o = true;
        k();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void k() {
        /*
            r9 = this;
            java.lang.String r0 = ""
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 0
            java.lang.String r3 = "alipay_tid_storage"
            java.lang.String r4 = "tidinfo"
            r5 = 1
            java.lang.String r3 = com.alipay.sdk.tid.a.C0077a.a(r3, r4, r5)     // Catch: java.lang.Exception -> L4f
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L4f
            if (r4 != 0) goto L53
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L4f
            r4.<init>(r3)     // Catch: java.lang.Exception -> L4f
            java.lang.String r3 = "tid"
            java.lang.String r3 = r4.optString(r3, r0)     // Catch: java.lang.Exception -> L4f
            java.lang.String r5 = "client_key"
            java.lang.String r5 = r4.optString(r5, r0)     // Catch: java.lang.Exception -> L4b
            java.lang.String r6 = "timestamp"
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L48
            long r6 = r4.optLong(r6, r7)     // Catch: java.lang.Exception -> L48
            java.lang.Long r1 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> L48
            java.lang.String r6 = "vimei"
            java.lang.String r6 = r4.optString(r6, r0)     // Catch: java.lang.Exception -> L48
            java.lang.String r7 = "vimsi"
            java.lang.String r2 = r4.optString(r7, r0)     // Catch: java.lang.Exception -> L46
            goto L5a
        L46:
            r0 = move-exception
            goto L57
        L48:
            r0 = move-exception
            r6 = r2
            goto L57
        L4b:
            r0 = move-exception
            r5 = r2
        L4d:
            r6 = r5
            goto L57
        L4f:
            r0 = move-exception
            r3 = r2
            r5 = r3
            goto L4d
        L53:
            r0 = r2
            r5 = r0
            r6 = r5
            goto L5c
        L57:
            com.alipay.sdk.util.c.a(r0)
        L5a:
            r0 = r2
            r2 = r3
        L5c:
            java.lang.String r3 = "mspl"
            java.lang.String r4 = "tid_str: load"
            com.alipay.sdk.util.c.a(r3, r4)
            boolean r3 = r9.a(r2, r5, r6, r0)
            if (r3 == 0) goto L6d
            r9.l()
            goto L7b
        L6d:
            r9.i = r2
            r9.j = r5
            long r1 = r1.longValue()
            r9.k = r1
            r9.l = r6
            r9.m = r0
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.tid.a.k():void");
    }

    private void l() {
        this.i = "";
        this.j = f();
        this.k = System.currentTimeMillis();
        this.l = m();
        this.m = m();
        C0077a.b(f2393a, b);
    }

    private String m() {
        return Long.toHexString(System.currentTimeMillis()) + (new Random().nextInt(9000) + 1000);
    }

    private void n() {
    }

    private void o() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tid", this.i);
            jSONObject.put(d, this.j);
            jSONObject.put("timestamp", this.k);
            jSONObject.put(f, this.l);
            jSONObject.put(g, this.m);
            C0077a.a(f2393a, b, jSONObject.toString(), true);
        } catch (Exception e2) {
            c.a(e2);
        }
    }

    public String c() {
        return this.l;
    }

    public String d() {
        return this.m;
    }

    public boolean e() {
        return TextUtils.isEmpty(this.i) || TextUtils.isEmpty(this.j) || TextUtils.isEmpty(this.l) || TextUtils.isEmpty(this.m);
    }

    public String f() {
        String hexString = Long.toHexString(System.currentTimeMillis());
        return hexString.length() > 10 ? hexString.substring(hexString.length() - 10) : hexString;
    }

    public void g() {
        c.a(com.alipay.sdk.cons.a.x, "tid_str: del");
        l();
    }

    public boolean h() {
        return e();
    }

    public Long i() {
        return Long.valueOf(this.k);
    }

    /* renamed from: com.alipay.sdk.tid.a$a, reason: collision with other inner class name */
    public static class C0077a {
        public static boolean a(String str, String str2) {
            if (a.h == null) {
                return false;
            }
            return a.h.getSharedPreferences(str, 0).contains(str2);
        }

        public static void b(String str, String str2) {
            if (a.h == null) {
                return;
            }
            a.h.getSharedPreferences(str, 0).edit().remove(str2).apply();
        }

        public static String c(String str, String str2) {
            return a(str, str2, true);
        }

        public static boolean d(String str, String str2) {
            if (a.h == null) {
                return false;
            }
            return a.h.getSharedPreferences(str, 0).contains(str2);
        }

        public static String a(String str, String str2, boolean z) {
            if (a.h == null) {
                return null;
            }
            String string = a.h.getSharedPreferences(str, 0).getString(str2, null);
            if (!TextUtils.isEmpty(string) && z) {
                string = e.b(a(), string, string);
                if (TextUtils.isEmpty(string)) {
                    c.a(com.alipay.sdk.cons.a.x, "tid_str: pref failed");
                }
            }
            c.a(com.alipay.sdk.cons.a.x, "tid_str: from local");
            return string;
        }

        public static void a(String str, String str2, String str3) {
            a(str, str2, str3, true);
        }

        public static void a(String str, String str2, String str3, boolean z) {
            if (a.h == null) {
                return;
            }
            SharedPreferences sharedPreferences = a.h.getSharedPreferences(str, 0);
            if (z) {
                String a2 = a();
                String a3 = e.a(a2, str3, str3);
                if (TextUtils.isEmpty(a3)) {
                    String.format("LocalPreference::putLocalPreferences failed %s，%s", str3, a2);
                }
                str3 = a3;
            }
            sharedPreferences.edit().putString(str2, str3).apply();
        }

        private static String a() {
            String str;
            try {
                str = a.h.getApplicationContext().getPackageName();
            } catch (Throwable th) {
                c.a(th);
                str = "";
            }
            return (str + "0000000000000000000000000000").substring(0, 24);
        }
    }

    public String b() {
        return this.j;
    }

    public String a() {
        return this.i;
    }

    private boolean a(String str, String str2, String str3, String str4) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4);
    }

    public void a(String str, String str2) {
        c.a(com.alipay.sdk.cons.a.x, "tid_str: save");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.i = str;
        this.j = str2;
        this.k = System.currentTimeMillis();
        o();
        n();
    }

    private void a(String str, String str2, String str3, String str4, Long l) {
        if (a(str, str2, str3, str4)) {
            return;
        }
        this.i = str;
        this.j = str2;
        this.l = str3;
        this.m = str4;
        if (l == null) {
            this.k = System.currentTimeMillis();
        } else {
            this.k = l.longValue();
        }
        o();
    }
}
