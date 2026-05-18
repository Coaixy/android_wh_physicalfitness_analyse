package com.geetest.core;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class b6 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4277a;
    public Class<?> b;
    public Object c;

    public b6(Context context) {
        this.f4277a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.b = cls;
            this.c = cls.newInstance();
        } catch (Exception unused) {
        }
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        return this.c != null;
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4277a == null || a5Var == null) {
            return;
        }
        Class<?> cls = this.b;
        if (cls == null || this.c == null) {
            new c5("Xiaomi IdProvider not exists");
            ((y4) a5Var).b.countDown();
            return;
        }
        try {
            String str = (String) cls.getMethod("getOAID", Context.class).invoke(this.c, this.f4277a);
            if (str == null || str.length() == 0) {
                throw new c5("OAID query failed");
            }
            y4 y4Var = (y4) a5Var;
            y4Var.f4396a[0] = str;
            y4Var.b.countDown();
        } catch (Exception unused) {
            ((y4) a5Var).b.countDown();
        }
    }
}
