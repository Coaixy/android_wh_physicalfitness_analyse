package com.bun.miitmdid;

import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public Class<?> f3764a;

    @Nullable
    public Object b;
    public String c;
    public Class<?>[] d;
    public Object[] e;

    @Nullable
    public Class<?> f;
    public boolean g = false;

    public h(Class<?> cls, @Nullable Object obj, String str, Class<?>[] clsArr, Object[] objArr) {
        this.f3764a = cls;
        this.b = obj;
        this.c = str;
        this.d = clsArr;
        this.e = objArr;
    }

    public native Object a();

    @Nullable
    public Class<?> b() {
        return this.f;
    }

    public native boolean c();

    public h(Class<?> cls, @Nullable Object obj, String str, Class<?>[] clsArr, Object[] objArr, Class<?> cls2) {
        this.f3764a = cls;
        this.b = obj;
        this.c = str;
        this.d = clsArr;
        this.e = objArr;
        this.f = cls2;
    }
}
