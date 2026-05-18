package com.tianmu.apilib.utils;

import android.content.SharedPreferences;
import com.tianmu.TianmuSDK;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static g f10331a;

    private g() {
    }

    public static g a() {
        if (f10331a == null) {
            synchronized (g.class) {
                try {
                    if (f10331a == null) {
                        f10331a = new g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10331a;
    }

    private SharedPreferences b(String str) {
        if (str == null) {
            return TianmuSDK.getInstance().getContext().getSharedPreferences("cn.admobiletop.adsuyi", 0);
        }
        return TianmuSDK.getInstance().getContext().getSharedPreferences("cn.admobiletop.adsuyi." + str, 0);
    }

    public boolean a(String str) {
        return a(null, str);
    }

    public boolean a(String str, String str2) {
        try {
            return b(str).getBoolean(str2, false);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
