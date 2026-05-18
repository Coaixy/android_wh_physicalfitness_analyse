package com.opos.cmn.an.f.c;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private Class<?> f7246a;

    public c(Class<?> cls) {
        this.f7246a = cls;
    }

    public Method a(String str, Class<?>... clsArr) {
        try {
            if (this.f7246a == null || TextUtils.isEmpty(str)) {
                return null;
            }
            return this.f7246a.getDeclaredMethod(str, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }
}
