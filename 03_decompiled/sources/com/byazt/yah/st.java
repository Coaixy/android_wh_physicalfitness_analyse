package com.byazt.yah;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import com.byazt.eox.re;
import com.byazt.hd.ax;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1493, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final Application.ActivityLifecycleCallbacks dm;
    public WeakReference<Activity> eb;
    public l ix;
    public int k;
    public final List<InterfaceC0315st> l;
    public volatile boolean mi;
    public volatile int re;
    public Application st;

    @com.byazt.od.st(st = {0, 1, 1493, 100})
    public static class ix {
        public static final st st = new st();
    }

    public interface l {
    }

    /* renamed from: com.byazt.yah.st$st, reason: collision with other inner class name */
    public interface InterfaceC0315st {
        @MainThread
        void ix();

        @MainThread
        void l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eb() {
        this.re = 1;
        Object[] k = k();
        if (k != null) {
            for (Object obj : k) {
                ((InterfaceC0315st) obj).ix();
            }
        }
    }

    private Object[] k() {
        Object[] array;
        synchronized (this.l) {
            try {
                array = this.l.size() > 0 ? this.l.toArray() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return array;
    }

    private boolean mi() {
        try {
            Application application = this.st;
            if (application == null) {
                return false;
            }
            application.getSystemService("activity");
            return TextUtils.equals(application.getPackageName(), re.k(application));
        } catch (Throwable th) {
            ax.st(th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        this.re = 0;
        Object[] k = k();
        if (k != null) {
            for (Object obj : k) {
                ((InterfaceC0315st) obj).l();
            }
        }
    }

    private st() {
        this.l = new ArrayList();
        this.re = -1;
        this.mi = false;
        this.dm = new Application.ActivityLifecycleCallbacks() { // from class: com.byazt.yah.st.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                st.this.mi = true;
                if (st.this.k != 0 || activity == null) {
                    return;
                }
                st.this.k = activity.hashCode();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                int i = st.this.k;
                st.this.mi = false;
                st.this.k = activity != null ? activity.hashCode() : i;
                if (i == 0) {
                    st.this.eb();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                st.this.eb = new WeakReference(activity);
                int i = st.this.k;
                st.this.k = activity != null ? activity.hashCode() : i;
                st.this.mi = false;
                if (i == 0) {
                    st.this.eb();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                if (activity != null && activity.hashCode() == st.this.k) {
                    st.this.k = 0;
                    st.this.re();
                }
                st.this.mi = false;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    public boolean ix() {
        int i = this.re;
        int i2 = i;
        if (i == -1) {
            ?? mi = mi();
            this.re = mi;
            i2 = mi;
        }
        return i2 == 1;
    }

    public boolean l() {
        return ix() && !this.mi;
    }

    public static st st() {
        return ix.st;
    }

    public void ix(InterfaceC0315st interfaceC0315st) {
        synchronized (this.l) {
            this.l.remove(interfaceC0315st);
        }
    }

    public void st(Context context) {
        if (this.st == null && (context instanceof Application)) {
            synchronized (this) {
                try {
                    if (this.st == null) {
                        Application application = (Application) context;
                        this.st = application;
                        application.registerActivityLifecycleCallbacks(this.dm);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void st(l lVar) {
        this.ix = lVar;
    }

    public void st(InterfaceC0315st interfaceC0315st) {
        if (interfaceC0315st == null) {
            return;
        }
        synchronized (this.l) {
            try {
                if (!this.l.contains(interfaceC0315st)) {
                    this.l.add(interfaceC0315st);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
