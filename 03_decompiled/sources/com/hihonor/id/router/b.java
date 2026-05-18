package com.hihonor.id.router;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import defpackage.ha1;
import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
final class b extends d {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Executor f5162a;
    final /* synthetic */ ServiceConnection b;

    public b(Executor executor, ServiceConnection serviceConnection) {
        this.f5162a = executor;
        this.b = serviceConnection;
    }

    @Override // com.hihonor.id.router.e
    public final void b(final ComponentName componentName) {
        Executor executor = this.f5162a;
        final ServiceConnection serviceConnection = this.b;
        executor.execute(new Runnable() { // from class: com.hihonor.id.router.OooOO0
            @Override // java.lang.Runnable
            public final void run() {
                serviceConnection.onBindingDied(componentName);
            }
        });
    }

    @Override // com.hihonor.id.router.e
    public final void c(final ComponentName componentName) {
        if (Build.VERSION.SDK_INT >= 28) {
            Executor executor = this.f5162a;
            final ServiceConnection serviceConnection = this.b;
            executor.execute(new Runnable() { // from class: com.hihonor.id.router.OooOO0O
                @Override // java.lang.Runnable
                public final void run() {
                    ha1.OooO00o(serviceConnection, componentName);
                }
            });
        }
    }

    @Override // com.hihonor.id.router.e
    public final void a(final ComponentName componentName, final IBinder iBinder) {
        Executor executor = this.f5162a;
        final ServiceConnection serviceConnection = this.b;
        executor.execute(new Runnable() { // from class: com.hihonor.id.router.OooOOO0
            @Override // java.lang.Runnable
            public final void run() {
                serviceConnection.onServiceConnected(componentName, iBinder);
            }
        });
    }

    @Override // com.hihonor.id.router.e
    public final void a(final ComponentName componentName) {
        Executor executor = this.f5162a;
        final ServiceConnection serviceConnection = this.b;
        executor.execute(new Runnable() { // from class: com.hihonor.id.router.OooO
            @Override // java.lang.Runnable
            public final void run() {
                serviceConnection.onServiceDisconnected(componentName);
            }
        });
    }
}
