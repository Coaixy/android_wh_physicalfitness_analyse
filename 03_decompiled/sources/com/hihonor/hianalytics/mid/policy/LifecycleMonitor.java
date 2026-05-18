package com.hihonor.hianalytics.mid.policy;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.hihonor.hianalytics.hnha.j2;
import com.hihonor.hianalytics.hnha.p2;
import com.hihonor.hianalytics.hnha.r3;
import com.hihonor.hianalytics.hnha.s3;
import com.hihonor.hianalytics.hnha.t3;
import com.hihonor.hianalytics.mid.policy.LifecycleMonitor;
import com.hihonor.hianalytics.util.SystemUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class LifecycleMonitor implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    private boolean f5143a = false;
    private boolean b = false;
    private int c = 0;
    private Object d = null;
    private WeakReference<Activity> e = null;

    /* renamed from: com.hihonor.hianalytics.mid.policy.LifecycleMonitor$1, reason: invalid class name */
    public class AnonymousClass1 implements LifecycleObserver {
        public AnonymousClass1(LifecycleMonitor lifecycleMonitor) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a() {
            p2.e().a();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        private void onAppBackground() {
            j2.a("LifecycleMonitor", "onAppBackground");
            SystemUtils.a(true);
            t3.f(new r3() { // from class: com.hihonor.hianalytics.mid.policy.OooO00o
                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleMonitor.AnonymousClass1.a();
                }
            });
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        private void onAppForeground() {
            SystemUtils.a(false);
            j2.a("LifecycleMonitor", "onAppForeground");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (!this.f5143a || b()) {
            return;
        }
        if (SystemUtils.getApp() != null) {
            SystemUtils.getApp().registerActivityLifecycleCallbacks(this);
            this.c = 0;
            this.b = true;
        } else {
            if (this.c < 2) {
                t3.b(new s3(new Runnable() { // from class: g00
                    @Override // java.lang.Runnable
                    public final void run() {
                        LifecycleMonitor.this.a();
                    }
                }), 100L);
                this.c++;
                return;
            }
            try {
                Class.forName("androidx.lifecycle.ProcessLifecycleOwner");
                if (this.d == null) {
                    this.d = new AnonymousClass1(this);
                }
                ProcessLifecycleOwner.get().getLifecycle().addObserver((LifecycleObserver) this.d);
            } catch (Throwable th) {
                j2.g("LifecycleMonitor", "checkToUpdateByLifecycle failEx=" + SystemUtils.getDesensitizedException(th));
            }
        }
    }

    private boolean b() {
        return this.b || this.d != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c() {
        p2.e().a();
    }

    public synchronized void d() {
        if (this.f5143a) {
            return;
        }
        this.f5143a = true;
        t3.e(new r3() { // from class: f00
            @Override // java.lang.Runnable
            public final void run() {
                LifecycleMonitor.this.a();
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        j2.a("LifecycleMonitor", "onActivityCreated activity=" + activity + ",savedInstanceState=" + bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        j2.a("LifecycleMonitor", "onActivityDestroyed activity=" + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
        j2.a("LifecycleMonitor", "onActivityPaused activity=" + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        j2.a("LifecycleMonitor", "onActivityResumed activity=" + activity);
        this.e = new WeakReference<>(activity);
        SystemUtils.a(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        j2.a("LifecycleMonitor", "onActivitySaveInstanceState activity=" + activity + ",outState=" + bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        j2.a("LifecycleMonitor", "onActivityStarted activity=" + activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        j2.a("LifecycleMonitor", "onActivityStopped activity=" + activity);
        WeakReference<Activity> weakReference = this.e;
        Activity activity2 = weakReference == null ? null : weakReference.get();
        if (activity2 == null || activity2.equals(activity)) {
            SystemUtils.a(true);
            t3.f(new r3() { // from class: h00
                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleMonitor.c();
                }
            });
        }
    }
}
