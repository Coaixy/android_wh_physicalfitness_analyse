package com.tianmu.biz.utils;

import android.annotation.SuppressLint;
import android.app.Application;
import com.yfanads.android.qapp.Val;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {
    private static final h b = new h();

    /* renamed from: a, reason: collision with root package name */
    private Application f10385a;

    private h() {
    }

    public static h b() {
        return b;
    }

    @SuppressLint({"PrivateApi"})
    public Application a() {
        try {
            if (this.f10385a == null) {
                this.f10385a = (Application) Class.forName(Val.AT).getMethod("currentApplication", null).invoke(null, null);
            }
            return this.f10385a;
        } catch (Exception e) {
            e.printStackTrace();
            f0.a("splash get application context failed");
            return null;
        }
    }
}
