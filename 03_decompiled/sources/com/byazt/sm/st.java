package com.byazt.sm;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 1055, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Application.ActivityLifecycleCallbacks {
    public static volatile boolean st = false;
    public int ix = 0;
    public InterfaceC0271st k;
    public volatile WeakReference<Activity> l;

    /* renamed from: com.byazt.sm.st$st, reason: collision with other inner class name */
    public interface InterfaceC0271st {
        void ix();

        void st();
    }

    public Activity ix() {
        if (this.l == null) {
            return null;
        }
        return this.l.get();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.l = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.ix++;
        st = false;
        InterfaceC0271st interfaceC0271st = this.k;
        if (interfaceC0271st != null) {
            interfaceC0271st.ix();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.ix - 1;
        this.ix = i;
        if (i == 0) {
            st = true;
            InterfaceC0271st interfaceC0271st = this.k;
            if (interfaceC0271st != null) {
                interfaceC0271st.st();
            }
        }
    }

    public Boolean st() {
        return Boolean.valueOf(st);
    }

    public void st(InterfaceC0271st interfaceC0271st) {
        this.k = interfaceC0271st;
    }
}
