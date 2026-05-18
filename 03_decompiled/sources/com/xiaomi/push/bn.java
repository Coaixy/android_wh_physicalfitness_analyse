package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bn {

    /* renamed from: a, reason: collision with root package name */
    private static volatile bn f12079a;

    /* renamed from: a, reason: collision with other field name */
    private Context f188a;

    private bn(Context context) {
        this.f188a = context;
    }

    public synchronized long a(String str, String str2, long j) {
        try {
        } catch (Throwable unused) {
            return j;
        }
        return this.f188a.getSharedPreferences(str, 4).getLong(str2, j);
    }

    public static bn a(Context context) {
        if (f12079a == null) {
            synchronized (bn.class) {
                try {
                    if (f12079a == null) {
                        f12079a = new bn(context);
                    }
                } finally {
                }
            }
        }
        return f12079a;
    }

    public synchronized String a(String str, String str2, String str3) {
        try {
        } catch (Throwable unused) {
            return str3;
        }
        return this.f188a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m270a(String str, String str2, long j) {
        SharedPreferences.Editor edit = this.f188a.getSharedPreferences(str, 4).edit();
        edit.putLong(str2, j);
        edit.commit();
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m271a(String str, String str2, String str3) {
        SharedPreferences.Editor edit = this.f188a.getSharedPreferences(str, 4).edit();
        edit.putString(str2, str3);
        edit.commit();
    }
}
