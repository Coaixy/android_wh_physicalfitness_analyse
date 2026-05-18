package com.alipay.security.mobile.module.b;

import android.content.Context;
import com.kuaishou.weapon.p0.bo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static a f2430a = new a();

    private a() {
    }

    public static a a() {
        return f2430a;
    }

    public static String a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return bo.e;
        }
    }
}
