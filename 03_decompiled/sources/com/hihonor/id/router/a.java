package com.hihonor.id.router;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import defpackage.ha1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ ServiceConnection f5161a;

    public a(ServiceConnection serviceConnection) {
        this.f5161a = serviceConnection;
    }

    @Override // com.hihonor.id.router.e
    public final void b(final ComponentName componentName) {
        Handler handler;
        handler = c.f5163a;
        final ServiceConnection serviceConnection = this.f5161a;
        handler.post(new Runnable() { // from class: com.hihonor.id.router.OooO00o
            @Override // java.lang.Runnable
            public final void run() {
                serviceConnection.onBindingDied(componentName);
            }
        });
    }

    @Override // com.hihonor.id.router.e
    public final void c(final ComponentName componentName) {
        Handler handler;
        if (Build.VERSION.SDK_INT >= 28) {
            handler = c.f5163a;
            final ServiceConnection serviceConnection = this.f5161a;
            handler.post(new Runnable() { // from class: com.hihonor.id.router.OooO0O0
                @Override // java.lang.Runnable
                public final void run() {
                    ha1.OooO00o(serviceConnection, componentName);
                }
            });
        }
    }

    @Override // com.hihonor.id.router.e
    public final void a(final ComponentName componentName, final IBinder iBinder) {
        Handler handler;
        handler = c.f5163a;
        final ServiceConnection serviceConnection = this.f5161a;
        handler.post(new Runnable() { // from class: com.hihonor.id.router.OooO0OO
            @Override // java.lang.Runnable
            public final void run() {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
        });
    }

    @Override // com.hihonor.id.router.e
    public final void a(final ComponentName componentName) {
        Handler handler;
        handler = c.f5163a;
        final ServiceConnection serviceConnection = this.f5161a;
        handler.post(new Runnable() { // from class: com.hihonor.id.router.OooO0o
            @Override // java.lang.Runnable
            public final void run() {
                serviceConnection.onServiceDisconnected(componentName);
            }
        });
    }
}
