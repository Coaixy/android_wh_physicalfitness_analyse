package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static volatile o f12292a;

    /* renamed from: a, reason: collision with other field name */
    private Context f883a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f884a = new Handler(Looper.getMainLooper());

    /* renamed from: a, reason: collision with other field name */
    private Map<String, Map<String, String>> f885a = new HashMap();

    private o(Context context) {
        this.f883a = context;
    }

    private synchronized void b(String str, String str2, String str3) {
        try {
            if (this.f885a == null) {
                this.f885a = new HashMap();
            }
            Map<String, String> map = this.f885a.get(str);
            if (map == null) {
                map = new HashMap<>();
            }
            map.put(str2, str3);
            this.f885a.put(str, map);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static o a(Context context) {
        if (f12292a == null) {
            synchronized (o.class) {
                try {
                    if (f12292a == null) {
                        f12292a = new o(context);
                    }
                } finally {
                }
            }
        }
        return f12292a;
    }

    private synchronized String a(String str, String str2) {
        if (this.f885a != null && !TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Map<String, String> map = this.f885a.get(str);
                    if (map == null) {
                        return "";
                    }
                    return map.get(str2);
                } catch (Throwable unused) {
                    return "";
                }
            }
        }
        return "";
    }

    public synchronized String a(String str, String str2, String str3) {
        String a2 = a(str, str2);
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        return this.f883a.getSharedPreferences(str, 4).getString(str2, str3);
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m718a(final String str, final String str2, final String str3) {
        b(str, str2, str3);
        this.f884a.post(new Runnable() { // from class: com.xiaomi.push.o.1
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor edit = o.this.f883a.getSharedPreferences(str, 4).edit();
                edit.putString(str2, str3);
                edit.commit();
            }
        });
    }
}
