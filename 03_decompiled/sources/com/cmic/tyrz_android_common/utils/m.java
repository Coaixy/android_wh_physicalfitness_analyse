package com.cmic.tyrz_android_common.utils;

import android.app.Application;
import android.content.SharedPreferences;
import com.yfanads.android.qapp.Val;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m {
    private static final Map<String, m> b = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences f4041a;

    private m(String str, int i) {
        this.f4041a = a().getSharedPreferences(str, i);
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
            e = e;
            e.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (IllegalAccessException e2) {
            e = e2;
            e.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (NoSuchMethodException e3) {
            e = e3;
            e.printStackTrace();
            throw new NullPointerException("u should init first");
        } catch (InvocationTargetException e4) {
            e = e4;
            e.printStackTrace();
            throw new NullPointerException("u should init first");
        }
    }

    public void b(String str, String str2) {
        a(str, str2, false);
    }

    public static m a(String str) {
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

    public static m a(String str, int i) {
        if (b(str)) {
            str = "spUtils";
        }
        Map<String, m> map = b;
        m mVar = map.get(str);
        if (mVar == null) {
            synchronized (m.class) {
                try {
                    mVar = map.get(str);
                    if (mVar == null) {
                        mVar = new m(str, i);
                        map.put(str, mVar);
                    }
                } finally {
                }
            }
        }
        return mVar;
    }

    public String a(String str, String str2) {
        return this.f4041a.getString(str, str2);
    }

    public void a(String str, String str2, boolean z) {
        if (z) {
            this.f4041a.edit().putString(str, str2).commit();
        } else {
            this.f4041a.edit().putString(str, str2).apply();
        }
    }
}
