package com.cmic.data.sdk.log;

import android.app.Application;
import android.content.SharedPreferences;
import com.yfanads.android.qapp.Val;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class q {
    private static final Map<String, q> b = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences f3997a;

    private q(String str, int i) {
        this.f3997a = a().getSharedPreferences(str, i);
    }

    public static q a(String str) {
        return a(str, 0);
    }

    private static boolean b(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static q a(String str, int i) {
        if (b(str)) {
            str = "spUtils";
        }
        Map<String, q> map = b;
        q qVar = map.get(str);
        if (qVar == null) {
            synchronized (q.class) {
                try {
                    qVar = map.get(str);
                    if (qVar == null) {
                        qVar = new q(str, i);
                        map.put(str, qVar);
                    }
                } finally {
                }
            }
        }
        return qVar;
    }

    public void a(String str, String str2, boolean z) {
        if (z) {
            this.f3997a.edit().putString(str, str2).commit();
        } else {
            this.f3997a.edit().putString(str, str2).apply();
        }
    }

    public String a(String str, String str2) {
        return this.f3997a.getString(str, str2);
    }

    private static Application a() {
        try {
            Class<?> cls = Class.forName(Val.AT);
            Object invoke = cls.getMethod("getApplication", null).invoke(cls.getMethod(Val.CAT, null).invoke(null, null), null);
            if (invoke != null) {
                return (Application) invoke;
            }
            throw new NullPointerException("u should init first");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            throw new NullPointerException("u should init first");
        }
    }
}
