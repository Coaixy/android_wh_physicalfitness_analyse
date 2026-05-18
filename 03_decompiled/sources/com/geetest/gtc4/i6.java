package com.geetest.gtc4;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class i6 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4470a;
    public final i3 b;
    public final h6 c;

    public i6(Context context, i3 i3Var, h6 h6Var) {
        if (context instanceof Application) {
            this.f4470a = context;
        } else {
            this.f4470a = context.getApplicationContext();
        }
        this.b = i3Var;
        this.c = h6Var;
    }

    public static void a(Context context, Intent intent, i3 i3Var, h6 h6Var) {
        i6 i6Var = new i6(context, i3Var, h6Var);
        try {
            if (!i6Var.f4470a.bindService(intent, i6Var, 1)) {
                throw new e6("Service binding failed");
            }
            Objects.toString(intent);
        } catch (Exception unused) {
            i6Var.b.b.countDown();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String a2;
        componentName.getClassName();
        try {
            try {
                try {
                    a2 = this.c.a(iBinder);
                } catch (Exception unused) {
                    this.b.b.countDown();
                    this.f4470a.unbindService(this);
                }
                if (a2 == null || a2.isEmpty()) {
                    throw new e6("OAID/AAID acquire failed");
                }
                i3 i3Var = this.b;
                i3Var.f4468a.set(a2);
                i3Var.b.countDown();
                this.f4470a.unbindService(this);
                componentName.getClassName();
            } catch (Exception unused2) {
            }
        } catch (Throwable th) {
            try {
                this.f4470a.unbindService(this);
                componentName.getClassName();
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClassName();
    }
}
