package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile b f11810a;

    /* renamed from: a, reason: collision with other field name */
    private Context f80a;

    /* renamed from: a, reason: collision with other field name */
    private a f81a;

    /* renamed from: a, reason: collision with other field name */
    String f82a;

    /* renamed from: a, reason: collision with other field name */
    private Map<String, a> f83a;

    public static class a {

        /* renamed from: a, reason: collision with other field name */
        private Context f84a;

        /* renamed from: a, reason: collision with other field name */
        public String f85a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;

        /* renamed from: a, reason: collision with other field name */
        public boolean f86a = true;

        /* renamed from: b, reason: collision with other field name */
        public boolean f87b = false;

        /* renamed from: a, reason: collision with root package name */
        public int f11811a = 1;

        public a(Context context) {
            this.f84a = context;
        }

        public static a a(Context context, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a(context);
                aVar.f85a = jSONObject.getString("appId");
                aVar.b = jSONObject.getString("appToken");
                aVar.c = jSONObject.getString("regId");
                aVar.d = jSONObject.getString("regSec");
                aVar.e = jSONObject.getString("vName");
                aVar.f86a = jSONObject.getBoolean("valid");
                aVar.f87b = jSONObject.getBoolean("paused");
                aVar.f11811a = jSONObject.getInt("envType");
                aVar.f = jSONObject.getString("regResource");
                return aVar;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        public void b() {
            this.f86a = false;
            b.a(this.f84a).edit().putBoolean("valid", this.f86a).commit();
        }

        public void c(String str, String str2, String str3) {
            this.f85a = str;
            this.b = str2;
            this.f = str3;
        }

        private String a() {
            Context context = this.f84a;
            return com.xiaomi.push.g.m529a(context, context.getPackageName());
        }

        public void b(String str, String str2, String str3) {
            this.c = str;
            this.d = str2;
            this.e = a();
            this.f86a = true;
            this.g = str3;
            SharedPreferences.Editor edit = b.a(this.f84a).edit();
            edit.putString("regId", str);
            edit.putString("regSec", str2);
            edit.putString("vName", a());
            edit.putBoolean("valid", true);
            edit.putString("appRegion", str3);
            edit.commit();
        }

        public static String a(a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", aVar.f85a);
                jSONObject.put("appToken", aVar.b);
                jSONObject.put("regId", aVar.c);
                jSONObject.put("regSec", aVar.d);
                jSONObject.put("vName", aVar.e);
                jSONObject.put("valid", aVar.f86a);
                jSONObject.put("paused", aVar.f87b);
                jSONObject.put("envType", aVar.f11811a);
                jSONObject.put("regResource", aVar.f);
                return jSONObject.toString();
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        /* renamed from: a, reason: collision with other method in class */
        public void m171a() {
            b.a(this.f84a).edit().clear().commit();
            this.f85a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f86a = false;
            this.f87b = false;
            this.g = null;
            this.f11811a = 1;
        }

        public void a(int i) {
            this.f11811a = i;
        }

        public void a(String str, String str2) {
            this.c = str;
            this.d = str2;
            this.e = a();
            this.f86a = true;
        }

        public void a(String str, String str2, String str3) {
            this.f85a = str;
            this.b = str2;
            this.f = str3;
            SharedPreferences.Editor edit = b.a(this.f84a).edit();
            edit.putString("appId", this.f85a);
            edit.putString("appToken", str2);
            edit.putString("regResource", str3);
            edit.commit();
        }

        public void a(boolean z) {
            this.f87b = z;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m172a() {
            return m173a(this.f85a, this.b);
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m173a(String str, String str2) {
            boolean equals = TextUtils.equals(this.f85a, str);
            boolean equals2 = TextUtils.equals(this.b, str2);
            boolean z = !TextUtils.isEmpty(this.c);
            boolean z2 = !TextUtils.isEmpty(this.d);
            boolean z3 = equals && equals2 && z && z2;
            if (!z3) {
                com.xiaomi.channel.commonutils.logger.b.e(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s", Boolean.valueOf(equals), Boolean.valueOf(equals2), Boolean.valueOf(z), Boolean.valueOf(z2)));
            }
            return z3;
        }
    }

    private b(Context context) {
        this.f80a = context;
        c();
    }

    public int a() {
        return this.f81a.f11811a;
    }

    public String b() {
        return this.f81a.b;
    }

    /* renamed from: c, reason: collision with other method in class */
    public String m166c() {
        return this.f81a.c;
    }

    public String d() {
        return this.f81a.d;
    }

    public String e() {
        return this.f81a.f;
    }

    public String f() {
        return this.f81a.g;
    }

    public static SharedPreferences a(Context context) {
        return context.getSharedPreferences("mipush", 0);
    }

    private void c() {
        this.f81a = new a(this.f80a);
        this.f83a = new HashMap();
        SharedPreferences a2 = a(this.f80a);
        this.f81a.f85a = a2.getString("appId", null);
        this.f81a.b = a2.getString("appToken", null);
        this.f81a.c = a2.getString("regId", null);
        this.f81a.d = a2.getString("regSec", null);
        this.f81a.e = a2.getString("vName", null);
        this.f81a.f86a = a2.getBoolean("valid", true);
        this.f81a.f87b = a2.getBoolean("paused", false);
        this.f81a.f11811a = a2.getInt("envType", 1);
        this.f81a.f = a2.getString("regResource", null);
        this.f81a.g = a2.getString("appRegion", null);
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m164b() {
        this.f81a.b();
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m168d() {
        return (TextUtils.isEmpty(this.f81a.f85a) || TextUtils.isEmpty(this.f81a.b) || TextUtils.isEmpty(this.f81a.c) || TextUtils.isEmpty(this.f81a.d)) ? false : true;
    }

    /* renamed from: e, reason: collision with other method in class */
    public boolean m169e() {
        return this.f81a.f87b;
    }

    /* renamed from: f, reason: collision with other method in class */
    public boolean m170f() {
        return !this.f81a.f86a;
    }

    public a a(String str) {
        if (this.f83a.containsKey(str)) {
            return this.f83a.get(str);
        }
        String concat = "hybrid_app_info_".concat(String.valueOf(str));
        SharedPreferences a2 = a(this.f80a);
        if (!a2.contains(concat)) {
            return null;
        }
        a a3 = a.a(this.f80a, a2.getString(concat, ""));
        this.f83a.put(concat, a3);
        return a3;
    }

    public void b(String str) {
        this.f83a.remove(str);
        a(this.f80a).edit().remove("hybrid_app_info_".concat(String.valueOf(str))).commit();
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m167c() {
        return this.f81a.m172a();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static b m158a(Context context) {
        if (f11810a == null) {
            synchronized (b.class) {
                try {
                    if (f11810a == null) {
                        f11810a = new b(context);
                    }
                } finally {
                }
            }
        }
        return f11810a;
    }

    public void b(String str, String str2, String str3) {
        this.f81a.b(str, str2, str3);
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m159a() {
        return this.f81a.f85a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m165b() {
        if (this.f81a.m172a()) {
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("Don't send message before initialization succeeded!");
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m160a() {
        this.f81a.m171a();
    }

    public void a(int i) {
        this.f81a.a(i);
        a(this.f80a).edit().putInt("envType", i).commit();
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m161a(String str) {
        SharedPreferences.Editor edit = a(this.f80a).edit();
        edit.putString("vName", str);
        edit.commit();
        this.f81a.e = str;
    }

    public void a(String str, a aVar) {
        this.f83a.put(str, aVar);
        String a2 = a.a(aVar);
        a(this.f80a).edit().putString("hybrid_app_info_".concat(String.valueOf(str)), a2).commit();
    }

    public void a(String str, String str2, String str3) {
        this.f81a.a(str, str2, str3);
    }

    public void a(boolean z) {
        this.f81a.a(z);
        a(this.f80a).edit().putBoolean("paused", z).commit();
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m162a() {
        Context context = this.f80a;
        return !TextUtils.equals(com.xiaomi.push.g.m529a(context, context.getPackageName()), this.f81a.e);
    }

    public boolean a(String str, String str2) {
        return this.f81a.m173a(str, str2);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m163a(String str, String str2, String str3) {
        a a2 = a(str3);
        return a2 != null && TextUtils.equals(str, a2.f85a) && TextUtils.equals(str2, a2.b);
    }
}
