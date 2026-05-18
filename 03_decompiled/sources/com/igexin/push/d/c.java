package com.igexin.push.d;

import android.content.Intent;
import android.os.Bundle;
import com.igexin.push.f.b.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6241a = "ConnectModelCoordinator";
    private static final long i = 20000;
    private static final long j = 200000;
    public boolean b;
    public long c;
    public int d;
    public com.igexin.push.d.b e;
    private int f;
    private int g;
    private int h;
    private long k;
    private a l;

    public enum a {
        WIFI,
        MOBILE
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final c f6245a = new c(0);

        private b() {
        }
    }

    private c() {
        this.f = com.igexin.push.config.d.x;
        this.g = com.igexin.push.config.d.z;
        this.e = new d();
        this.l = com.igexin.push.g.c.b() ? a.WIFI : a.MOBILE;
    }

    private com.igexin.push.d.b e() {
        return this.e;
    }

    private static c f() {
        return b.f6245a;
    }

    private void g() {
        this.c = System.currentTimeMillis();
        if (!this.b) {
            b();
            return;
        }
        com.igexin.c.a.c.a.a(f6241a, "loginRsp| enter polling");
        this.e = new e();
        d.a.f6273a.g();
        this.d = 0;
    }

    private void h() {
        com.igexin.push.d.b bVar;
        if (!this.b || (bVar = this.e) == null || (bVar instanceof d)) {
            return;
        }
        this.e = new d();
    }

    private static void i() {
        a(0);
    }

    private static void j() {
        a(1);
    }

    public final synchronized void a() {
        try {
            a aVar = com.igexin.push.g.c.b() ? a.WIFI : a.MOBILE;
            if (aVar != this.l) {
                com.igexin.c.a.c.a.a(f6241a, "net type changed " + this.l + "->" + aVar);
                com.igexin.c.a.c.a.a("ConnectModelCoordinator|net type changed " + this.l + "->" + aVar, new Object[0]);
                b();
                this.l = aVar;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b() {
        com.igexin.c.a.c.a.a("ConnectModelCoordinator|reset current mdl = normal", new Object[0]);
        com.igexin.push.d.b bVar = this.e;
        if (bVar != null && !(bVar instanceof d)) {
            this.e = new d();
        }
        d.a.f6273a.i();
        this.d = 0;
        this.h = 0;
        this.b = false;
        com.igexin.push.core.e.f.a().b(this.b);
    }

    public final synchronized void c() {
        if (this.b) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.c;
        if (currentTimeMillis > 20000 && currentTimeMillis < j) {
            this.h++;
            com.igexin.c.a.c.a.a(f6241a, "read len = -1, interval = " + currentTimeMillis + ", tcpDisconnectSuccess =" + this.h);
            com.igexin.c.a.c.a.a("ConnectModelCoordinator|read len = -1, interval = " + currentTimeMillis + ", tcpDisconnectSuccess =" + this.h, new Object[0]);
            if (this.h >= this.f) {
                com.igexin.c.a.c.a.a(f6241a, "enter polling mode #####");
                com.igexin.c.a.c.a.a("ConnectModelCoordinator|enter polling mode ####", new Object[0]);
                a(0);
                this.b = true;
                this.e = new e();
                d.a.f6273a.g();
                com.igexin.push.core.e.f.a().b(this.b);
            }
        }
    }

    public final synchronized void d() {
        if (this.b) {
            this.d++;
            com.igexin.c.a.c.a.a(f6241a, "polling mode, cur heartbeat = " + this.d);
            com.igexin.c.a.c.a.a("ConnectModelCoordinator|polling mode, cur heartbeat =" + this.d, new Object[0]);
            if (this.d >= this.g) {
                com.igexin.c.a.c.a.a(f6241a, "enter normal mode #####");
                com.igexin.c.a.c.a.a("ConnectModelCoordinator|enter normal mode ####", new Object[0]);
                a(1);
                com.igexin.push.core.e.a(f6241a, 0L);
                b();
            }
        }
    }

    public /* synthetic */ c(byte b2) {
        this();
    }

    private static void a(int i2) {
        if (com.igexin.push.core.e.l == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("com.igexin.sdk.action.polling");
            Bundle bundle = new Bundle();
            bundle.putInt("code", i2);
            intent.putExtras(bundle);
            intent.setPackage(com.igexin.push.core.e.l.getPackageName());
            com.igexin.push.core.e.l.sendBroadcast(intent);
        } catch (Throwable th) {
            com.igexin.c.a.c.a.a(f6241a, th.toString());
        }
    }

    private void a(boolean z) {
        this.b = z;
        com.igexin.c.a.c.a.a("ConnectModelCoordinator|init, current is polling mdl = ".concat(String.valueOf(z)), new Object[0]);
        if (z) {
            d.a.f6273a.g();
        }
    }
}
