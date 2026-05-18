package com.igexin.push.core.i;

import android.app.Activity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    protected Long f6204a = Long.valueOf(System.currentTimeMillis());
    protected Activity b;
    protected String c;

    private Activity n() {
        return this.b;
    }

    public final Long a() {
        return this.f6204a;
    }

    public final String b() {
        return this.c;
    }

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public abstract void g();

    public abstract void h();

    public abstract void i();

    public abstract boolean j();

    public abstract void k();

    public abstract boolean l();

    public abstract void m();

    public final void a(Activity activity) {
        this.b = activity;
    }

    private void a(Long l) {
        this.f6204a = l;
    }

    private void a(String str) {
        this.c = str;
    }
}
