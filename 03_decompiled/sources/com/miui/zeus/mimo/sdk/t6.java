package com.miui.zeus.mimo.sdk;

import androidx.annotation.NonNull;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class t6 {

    /* renamed from: a, reason: collision with root package name */
    public ScheduledThreadPoolExecutor f6892a;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f6893a;

        public a(t6 t6Var, Runnable runnable) {
            this.f6893a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            p8.b.post(this.f6893a);
        }
    }

    public void a() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f6892a;
        if (scheduledThreadPoolExecutor != null) {
            scheduledThreadPoolExecutor.shutdownNow();
            this.f6892a = null;
        }
    }

    public void a(long j, long j2, @NonNull Runnable runnable) {
        a();
        if (this.f6892a == null) {
            this.f6892a = new ScheduledThreadPoolExecutor(1);
        }
        this.f6892a.scheduleAtFixedRate(new a(this, runnable), j, j2, TimeUnit.MILLISECONDS);
    }
}
