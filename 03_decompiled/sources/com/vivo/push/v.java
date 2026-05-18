package com.vivo.push;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    private int f11731a;
    private String b;

    public v(int i) {
        this.f11731a = -1;
        if (i < 0) {
            throw new IllegalArgumentException("PushCommand: the value of command must > 0.");
        }
        this.f11731a = i;
    }

    public static long c() {
        return 0L;
    }

    private void e(d dVar) {
        dVar.a("command", this.f11731a);
        dVar.a("client_pkgname", this.b);
        c(dVar);
    }

    public final String a() {
        return this.b;
    }

    public final int b() {
        return this.f11731a;
    }

    public abstract void c(d dVar);

    public abstract void d(d dVar);

    public boolean d() {
        return false;
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public final void a(Intent intent) {
        d a2 = d.a(intent);
        if (a2 == null) {
            com.vivo.push.util.t.b("PushCommand", "bundleWapper is null");
            return;
        }
        a(a2);
        Bundle b = a2.b();
        if (b != null) {
            intent.putExtras(b);
        }
    }

    public final void b(Intent intent) {
        d a2 = d.a(intent);
        if (a2 == null) {
            com.vivo.push.util.t.b("PushCommand", "bundleWapper is null");
            return;
        }
        a2.a("method", this.f11731a);
        e(a2);
        Bundle b = a2.b();
        if (b != null) {
            intent.putExtras(b);
        }
    }

    public final void a(d dVar) {
        String a2 = x.a(this.f11731a);
        if (a2 == null) {
            a2 = "";
        }
        dVar.a("method", a2);
        e(dVar);
    }

    public final void b(d dVar) {
        String a2 = dVar.a();
        if (TextUtils.isEmpty(a2)) {
            a2 = dVar.a("client_pkgname");
        }
        this.b = a2;
        d(dVar);
    }

    public final void a(String str) {
        this.b = str;
    }
}
