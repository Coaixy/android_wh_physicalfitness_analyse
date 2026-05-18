package com.geetest.core;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class w5 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4389a;
    public final a5 b;
    public final a c;

    @FunctionalInterface
    public interface a {
        String a(IBinder iBinder) throws c5, RemoteException;
    }

    public w5(Context context, a5 a5Var, a aVar) {
        if (context instanceof Application) {
            this.f4389a = context;
        } else {
            this.f4389a = context.getApplicationContext();
        }
        this.b = a5Var;
        this.c = aVar;
    }

    public static void a(Context context, Intent intent, a5 a5Var, a aVar) {
        w5 w5Var = new w5(context, a5Var, aVar);
        try {
            if (!w5Var.f4389a.bindService(intent, w5Var, 1)) {
                throw new c5("Service binding failed");
            }
            Objects.toString(intent);
        } catch (Exception unused) {
            ((y4) w5Var.b).b.countDown();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        componentName.getClassName();
        try {
            try {
                try {
                    String a2 = this.c.a(iBinder);
                    if (a2 == null || a2.length() == 0) {
                        throw new c5("OAID/AAID acquire failed");
                    }
                    y4 y4Var = (y4) this.b;
                    y4Var.f4396a[0] = a2;
                    y4Var.b.countDown();
                    this.f4389a.unbindService(this);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Service has been unbound: ");
                    sb.append(componentName.getClassName());
                } catch (Exception unused) {
                    ((y4) this.b).b.countDown();
                    this.f4389a.unbindService(this);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Service has been unbound: ");
                    sb2.append(componentName.getClassName());
                }
            } catch (Throwable th) {
                try {
                    this.f4389a.unbindService(this);
                    componentName.getClassName();
                } catch (Exception unused2) {
                }
                throw th;
            }
        } catch (Exception unused3) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        componentName.getClassName();
    }
}
