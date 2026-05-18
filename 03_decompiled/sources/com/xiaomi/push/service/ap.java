package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ap {

    /* renamed from: a, reason: collision with root package name */
    private static ap f12363a;

    /* renamed from: a, reason: collision with other field name */
    private int f980a = 0;

    /* renamed from: a, reason: collision with other field name */
    private Context f981a;

    private ap(Context context) {
        this.f981a = context.getApplicationContext();
    }

    @SuppressLint({"NewApi"})
    public int a() {
        int i = this.f980a;
        if (i != 0) {
            return i;
        }
        try {
            this.f980a = Settings.Global.getInt(this.f981a.getContentResolver(), "device_provisioned", 0);
        } catch (Exception unused) {
        }
        return this.f980a;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a, reason: collision with other method in class */
    public Uri m784a() {
        return Settings.Global.getUriFor("device_provisioned");
    }

    public static ap a(Context context) {
        if (f12363a == null) {
            f12363a = new ap(context);
        }
        return f12363a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m785a() {
        String str = com.xiaomi.push.y.f1080a;
        return str.contains("xmsf") || str.contains("xiaomi") || str.contains("miui");
    }
}
