package com.xiaomi.onetrack.api;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.DeviceUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class r implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f11908a;
    private int b = 0;
    private int c;
    private long d;
    private boolean e;
    private boolean f;

    public r(m mVar) {
        this.f11908a = mVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f11908a.a(activity.getClass().getName(), this.c == System.identityHashCode(activity) ? SystemClock.elapsedRealtime() - this.d : 0L);
        if (com.xiaomi.onetrack.util.p.f12021a) {
            com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{123, 86, 92, 108, 74, 89, 2, 14, 123, 93, 71}, "489888"), ijiami_1011.s.s.s.d(new byte[]{10, 8, 117, 5, 68, 12, Ascii.ETB, 12, 70, 73, 103, 7, 16, Ascii.NAK, 81, 2, 10}, "ef4f0e") + activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f11908a.e(this.f);
        this.c = System.identityHashCode(activity);
        this.d = SystemClock.elapsedRealtime();
        this.f11908a.a(activity.getClass().getName(), this.e);
        if (com.xiaomi.onetrack.util.p.f12021a) {
            com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{41, 11, 93, 49, 66, 84, 2, 14, 123, 93, 71}, "fe8e05"), ijiami_1011.s.s.s.d(new byte[]{92, 91, 34, 90, 68, 88, Ascii.ETB, 12, 70, 73, 101, 3, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 14, 92, 84, 11}, "35c901") + activity.getLocalClassName() + ijiami_1011.s.s.s.d(new byte[]{67, 81, 65, 32, Ascii.SYN, Ascii.DC2, 50, 17, 83, 66, 67, 92}, "c82afb") + this.e);
        }
        this.e = false;
        this.f11908a.f();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        j jVar;
        if (this.b == 0) {
            jVar = this.f11908a.b;
            jVar.a(1);
            this.e = true;
            this.f = false;
            DeviceUtil.a();
        } else {
            this.e = false;
        }
        this.b++;
        com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{125, 10, 92, 99, Ascii.ETB, 86, 2, 14, 123, 93, 71}, "2d97e7"), ijiami_1011.s.s.s.d(new byte[]{95, 13, 119, 90, 17, 91, Ascii.ETB, 12, 70, 73, 100, Ascii.DC2, 81, 17, 66, 92, 1, 8, 65}, "0c69e2") + activity.getLocalClassName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        j jVar;
        int i = this.b - 1;
        this.b = i;
        if (i == 0) {
            jVar = this.f11908a.b;
            jVar.a(2);
            this.f11908a.l();
            this.f = true;
            this.e = false;
        } else {
            this.f = false;
        }
        this.f11908a.e(this.f);
        com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{44, 15, 6, 53, 19, 88, 2, 14, 123, 93, 71}, "cacaa9"), ijiami_1011.s.s.s.d(new byte[]{13, 86, 112, 1, SignedBytes.MAX_POWER_OF_TWO, 81, Ascii.ETB, 12, 70, 73, 100, Ascii.DC2, 13, 72, 65, 7, 80, 2, 65}, "b81b48") + activity.getLocalClassName());
    }
}
