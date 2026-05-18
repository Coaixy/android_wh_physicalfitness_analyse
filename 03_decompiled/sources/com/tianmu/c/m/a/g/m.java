package com.tianmu.c.m.a.g;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class m implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10720a;
    private final com.tianmu.c.m.a.b b;
    private final a c;

    @FunctionalInterface
    public interface a {
        String a(IBinder iBinder);
    }

    private m(Context context, com.tianmu.c.m.a.b bVar, a aVar) {
        this.f10720a = context instanceof Application ? context : context.getApplicationContext();
        this.b = bVar;
        this.c = aVar;
    }

    public static void a(Context context, Intent intent, com.tianmu.c.m.a.b bVar, a aVar) {
        new m(context, bVar, aVar).a(intent);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String a2;
        com.tianmu.c.m.a.e.a("Service has been connected: " + componentName.getClassName());
        try {
            try {
                try {
                    a2 = this.c.a(iBinder);
                } catch (Throwable th) {
                    try {
                        this.f10720a.unbindService(this);
                        com.tianmu.c.m.a.e.a("Service has been unbound: " + componentName.getClassName());
                    } catch (Exception e) {
                        com.tianmu.c.m.a.e.a(e);
                    }
                    throw th;
                }
            } catch (Exception e2) {
                com.tianmu.c.m.a.e.a(e2);
                this.b.a(e2);
                this.f10720a.unbindService(this);
                com.tianmu.c.m.a.e.a("Service has been unbound: " + componentName.getClassName());
            }
            if (a2 == null || a2.length() == 0) {
                throw new com.tianmu.c.m.a.d("OAID/AAID acquire failed");
            }
            com.tianmu.c.m.a.e.a("OAID/AAID acquire success: " + a2);
            this.b.a(a2);
            this.f10720a.unbindService(this);
            com.tianmu.c.m.a.e.a("Service has been unbound: " + componentName.getClassName());
        } catch (Exception e3) {
            com.tianmu.c.m.a.e.a(e3);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        com.tianmu.c.m.a.e.a("Service has been disconnected: " + componentName.getClassName());
    }

    private void a(Intent intent) {
        try {
            if (!this.f10720a.bindService(intent, this, 1)) {
                throw new com.tianmu.c.m.a.d("Service binding failed");
            }
            com.tianmu.c.m.a.e.a("Service has been bound: " + intent);
        } catch (Exception e) {
            this.b.a(e);
        }
    }
}
