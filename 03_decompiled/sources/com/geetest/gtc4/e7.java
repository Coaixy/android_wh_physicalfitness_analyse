package com.geetest.gtc4;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class e7 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Application f4450a;
    public final b7 b;
    public final d7 c;

    public e7(Context context, b7 b7Var, d7 d7Var) {
        if (context instanceof Application) {
            this.f4450a = (Application) context;
        } else {
            this.f4450a = (Application) context.getApplicationContext();
        }
        this.b = b7Var;
        this.c = d7Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Application application;
        String a2;
        try {
            try {
                try {
                    this.c.getClass();
                    a2 = d7.a(iBinder);
                } catch (Exception unused) {
                    this.b.b.countDown();
                    application = this.f4450a;
                }
                if (TextUtils.isEmpty(a2)) {
                    throw new IllegalStateException("getDeviceId failed");
                }
                b7 b7Var = this.b;
                b7Var.f4435a.set(a2);
                b7Var.b.countDown();
                application = this.f4450a;
                application.unbindService(this);
            } catch (Throwable th) {
                try {
                    this.f4450a.unbindService(this);
                } catch (Exception unused2) {
                }
                throw th;
            }
        } catch (Exception unused3) {
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
