package com.tianmu.c.m.a.g;

import android.annotation.SuppressLint;
import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class s implements com.tianmu.c.m.a.c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10727a;
    private Class<?> b;
    private Object c;

    @SuppressLint({"PrivateApi"})
    public s(Context context) {
        this.f10727a = context;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            this.b = cls;
            this.c = cls.newInstance();
        } catch (Exception e) {
            com.tianmu.c.m.a.e.a(e);
        }
    }

    private String b() {
        return (String) this.b.getMethod("getOAID", Context.class).invoke(this.c, this.f10727a);
    }

    @Override // com.tianmu.c.m.a.c
    public void a(com.tianmu.c.m.a.b bVar) {
        Exception e;
        if (this.f10727a == null || bVar == null) {
            return;
        }
        if (this.b == null || this.c == null) {
            e = new com.tianmu.c.m.a.d("Xiaomi IdProvider not exists");
        } else {
            try {
                String b = b();
                if (b == null || b.length() == 0) {
                    throw new com.tianmu.c.m.a.d("OAID query failed");
                }
                com.tianmu.c.m.a.e.a("OAID query success: " + b);
                bVar.a(b);
                return;
            } catch (Exception e2) {
                e = e2;
                com.tianmu.c.m.a.e.a(e);
            }
        }
        bVar.a(e);
    }

    @Override // com.tianmu.c.m.a.c
    public boolean a() {
        return this.c != null;
    }
}
