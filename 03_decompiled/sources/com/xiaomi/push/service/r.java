package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private static r f12404a;

    /* renamed from: a, reason: collision with other field name */
    private Context f1041a;

    /* renamed from: a, reason: collision with other field name */
    private List<String> f1042a = new ArrayList();
    private final List<String> b = new ArrayList();
    private final List<String> c = new ArrayList();

    private r(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f1041a = applicationContext;
        if (applicationContext == null) {
            this.f1041a = context;
        }
        SharedPreferences sharedPreferences = this.f1041a.getSharedPreferences("mipush_app_info", 0);
        for (String str : sharedPreferences.getString("unregistered_pkg_names", "").split(",")) {
            if (TextUtils.isEmpty(str)) {
                this.f1042a.add(str);
            }
        }
        for (String str2 : sharedPreferences.getString("disable_push_pkg_names", "").split(",")) {
            if (!TextUtils.isEmpty(str2)) {
                this.b.add(str2);
            }
        }
        for (String str3 : sharedPreferences.getString("disable_push_pkg_names_cache", "").split(",")) {
            if (!TextUtils.isEmpty(str3)) {
                this.c.add(str3);
            }
        }
    }

    public static r a(Context context) {
        if (f12404a == null) {
            f12404a = new r(context);
        }
        return f12404a;
    }

    public void b(String str) {
        synchronized (this.b) {
            try {
                if (!this.b.contains(str)) {
                    this.b.add(str);
                    this.f1041a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", com.xiaomi.push.bc.a(this.b, ",")).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(String str) {
        synchronized (this.c) {
            try {
                if (!this.c.contains(str)) {
                    this.c.add(str);
                    this.f1041a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", com.xiaomi.push.bc.a(this.c, ",")).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(String str) {
        synchronized (this.f1042a) {
            try {
                if (this.f1042a.contains(str)) {
                    this.f1042a.remove(str);
                    this.f1041a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", com.xiaomi.push.bc.a(this.f1042a, ",")).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(String str) {
        synchronized (this.b) {
            try {
                if (this.b.contains(str)) {
                    this.b.remove(str);
                    this.f1041a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", com.xiaomi.push.bc.a(this.b, ",")).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(String str) {
        synchronized (this.c) {
            try {
                if (this.c.contains(str)) {
                    this.c.remove(str);
                    this.f1041a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", com.xiaomi.push.bc.a(this.c, ",")).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str) {
        synchronized (this.f1042a) {
            try {
                if (!this.f1042a.contains(str)) {
                    this.f1042a.add(str);
                    this.f1041a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", com.xiaomi.push.bc.a(this.f1042a, ",")).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m830b(String str) {
        boolean contains;
        synchronized (this.b) {
            contains = this.b.contains(str);
        }
        return contains;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m831c(String str) {
        boolean contains;
        synchronized (this.c) {
            contains = this.c.contains(str);
        }
        return contains;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m829a(String str) {
        boolean contains;
        synchronized (this.f1042a) {
            contains = this.f1042a.contains(str);
        }
        return contains;
    }
}
