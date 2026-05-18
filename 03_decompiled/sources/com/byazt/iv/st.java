package com.byazt.iv;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Window;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 111, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Application.ActivityLifecycleCallbacks {
    public static long ix = 0;
    public static long l = 0;
    public static boolean st = false;
    public volatile WeakReference<Activity> ax;
    public volatile WeakReference<Activity> e;
    public volatile Application.ActivityLifecycleCallbacks eb;
    public Handler ek;
    public volatile InterfaceC0195st k;
    public volatile ix re;
    public final AtomicBoolean mi = new AtomicBoolean(false);
    public final HashSet<Integer> dm = new HashSet<>();
    public volatile CopyOnWriteArrayList<WeakReference<com.byazt.xf.st>> lg = new CopyOnWriteArrayList<>();
    public volatile CopyOnWriteArrayList<ix> m = new CopyOnWriteArrayList<>();
    public volatile CopyOnWriteArrayList<InterfaceC0195st> v = new CopyOnWriteArrayList<>();
    public final ArrayList<String> sl = new ArrayList<>();
    public SparseArray<Set<Runnable>> t = new SparseArray<>();

    public interface ix {
        void ix();

        void st();
    }

    @com.byazt.od.st(st = {0, 1, 111, 69})
    public static abstract class l implements InterfaceC0195st {
        @Override // com.byazt.iv.st.InterfaceC0195st
        public void ix(String str, Window window) {
        }

        @Override // com.byazt.iv.st.InterfaceC0195st
        public void st() {
        }

        @Override // com.byazt.iv.st.InterfaceC0195st
        public void st(String str, Window window) {
        }
    }

    /* renamed from: com.byazt.iv.st$st, reason: collision with other inner class name */
    public interface InterfaceC0195st {
        void ix(String str, Window window);

        void st();

        void st(String str, Window window);
    }

    private void dm() {
        if (com.byazt.hv.dm.iy().wy()) {
            return;
        }
        com.byazt.nf.mi.ix(new com.byazt.id.lg("upload_dpl") { // from class: com.byazt.iv.st.7
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.yk.l st2 = com.byazt.hv.ix.st();
                long j = st2.get("save_jump_success_time", 0L);
                if (j <= 0) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis() - j;
                if (currentTimeMillis >= 86400000 || currentTimeMillis <= 0) {
                    return;
                }
                String str = st2.get("save_jump_success_ad_tag", "");
                String str2 = st2.get("save_dpl_success_materialmeta", "");
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                st2.remove("save_dpl_success_materialmeta");
                com.byazt.zc.k.st(currentTimeMillis, str, str2);
            }
        });
    }

    private Handler eb() {
        if (this.ek == null) {
            if (com.byazt.hv.jf.ix().hn()) {
                this.ek = com.byazt.hd.lg.l();
            } else {
                this.ek = com.byazt.hd.lg.ix();
            }
        }
        return this.ek;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(@ForbidWrapParam Activity activity) {
        if (activity != null) {
            this.dm.remove(Integer.valueOf(activity.hashCode()));
        }
        if (this.eb != null) {
            this.eb.onActivityDestroyed(activity);
        }
        Iterator<InterfaceC0195st> it = this.v.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (this.lg != null && this.lg.size() > 0) {
            Iterator<WeakReference<com.byazt.xf.st>> it2 = this.lg.iterator();
            while (it2.hasNext()) {
                WeakReference<com.byazt.xf.st> next = it2.next();
                if (next != null && next.get() != null) {
                    try {
                        next.get().st(activity);
                    } catch (Throwable th) {
                        com.byazt.hd.ax.st(th);
                    }
                }
            }
        }
        if (this.ax != null && this.ax.get() == activity) {
            this.ax = null;
        }
        if (activity != null) {
            int hashCode = activity.hashCode();
            synchronized (this.t) {
                try {
                    Set<Runnable> set = this.t.get(hashCode);
                    if (set != null) {
                        for (Runnable runnable : set) {
                            if (runnable != null) {
                                runnable.run();
                            }
                        }
                        this.t.remove(hashCode);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private void mi() {
        if (!com.byazt.hv.dm.iy().wy() && ix()) {
            com.byazt.id.mi.l(new com.byazt.id.lg("reportSdkUseTime") { // from class: com.byazt.iv.st.6
                @Override // java.lang.Runnable
                public void run() {
                    st.st = false;
                    st.l = System.currentTimeMillis();
                    com.byazt.vl.ax.st().st(st.ix / 1000, st.l / 1000, !com.byazt.hv.q.ix.get() ? 1 : 0);
                    com.byazt.hv.q.ix.set(false);
                }
            });
        }
    }

    private boolean re() {
        Function<SparseArray<Object>, Object> an = com.byazt.hv.dm.iy().an();
        if (an != null) {
            try {
                Object apply = an.apply(com.byazt.kz.k.st().st(2).st(Boolean.class).ix());
                if (apply != null) {
                    return ((Boolean) apply).booleanValue();
                }
                return false;
            } catch (Exception unused) {
            }
        }
        return this.mi.get();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@ForbidWrapParam Activity activity, Bundle bundle) {
        if (this.eb != null) {
            this.eb.onActivityCreated(activity, bundle);
        }
        Iterator<InterfaceC0195st> it = this.v.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@ForbidWrapParam final Activity activity) {
        eb().post(new Runnable() { // from class: com.byazt.iv.st.5
            @Override // java.lang.Runnable
            public void run() {
                st.this.k(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@ForbidWrapParam final Activity activity) {
        eb().post(new Runnable() { // from class: com.byazt.iv.st.3
            @Override // java.lang.Runnable
            public void run() {
                st.this.l(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@ForbidWrapParam final Activity activity) {
        eb().post(new Runnable() { // from class: com.byazt.iv.st.2
            @Override // java.lang.Runnable
            public void run() {
                st.this.ix(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@ForbidWrapParam Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@ForbidWrapParam final Activity activity) {
        final String name = activity.getClass().getName();
        final Window window = activity.getWindow();
        com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.iv.st.1
            @Override // java.lang.Runnable
            public void run() {
                st.this.st(activity, name, window);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@ForbidWrapParam final Activity activity) {
        final String name = activity.getClass().getName();
        final Window window = activity.getWindow();
        eb().post(new Runnable() { // from class: com.byazt.iv.st.4
            @Override // java.lang.Runnable
            public void run() {
                st.this.ix(activity, name, window);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(@ForbidWrapParam Activity activity) {
        if (this.eb != null) {
            this.eb.onActivityPaused(activity);
        }
        Iterator<InterfaceC0195st> it = this.v.iterator();
        while (it.hasNext()) {
            it.next();
        }
        if (com.byazt.hv.dm.iy().wy() || activity == null || activity.getComponentName() == null) {
            return;
        }
        com.byazt.iv.ix.st().l(activity.getComponentName().getClassName());
    }

    private void ix(boolean z) {
        try {
            if (z) {
                if (this.re != null) {
                    this.re.st();
                }
                Iterator<ix> it = this.m.iterator();
                while (it.hasNext()) {
                    ix next = it.next();
                    if (next != null) {
                        next.st();
                    }
                }
                return;
            }
            if (this.re != null) {
                this.re.ix();
            }
            Iterator<ix> it2 = this.m.iterator();
            while (it2.hasNext()) {
                ix next2 = it2.next();
                if (next2 != null) {
                    next2.ix();
                }
            }
        } catch (Exception unused) {
        }
    }

    public WeakReference<Activity> st() {
        return this.ax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(@ForbidWrapParam Activity activity, String str, Window window) {
        if (this.mi.get()) {
            ix(true);
        }
        if (!this.sl.contains(activity.toString())) {
            this.sl.add(activity.toString());
            this.mi.set(false);
            com.byazt.zy.ix.eb();
        }
        if (this.e != null && this.e.get() != null && this.e.get() == activity) {
            dm();
        }
        if (this.k != null) {
            this.k.st(str, window);
        }
        if (this.eb != null) {
            this.eb.onActivityStarted(activity);
        }
        Iterator<InterfaceC0195st> it = this.v.iterator();
        while (it.hasNext()) {
            InterfaceC0195st next = it.next();
            if (next != null) {
                next.st(str, window);
            }
        }
        tp.eb(activity);
    }

    public void l(ix ixVar) {
        this.re = ixVar;
    }

    public void l() {
        if (this.k != null) {
            this.k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(@ForbidWrapParam Activity activity) {
        if (activity != null) {
            this.dm.add(Integer.valueOf(activity.hashCode()));
        }
        if (this.k != null) {
            this.k.st();
        }
        if (this.eb != null) {
            this.eb.onActivityResumed(activity);
        }
        Iterator<InterfaceC0195st> it = this.v.iterator();
        while (it.hasNext()) {
            InterfaceC0195st next = it.next();
            if (next != null) {
                next.st();
            }
        }
        com.byazt.jt.st.st(com.byazt.hv.jf.getContext(), Integer.parseInt("1371"));
        if (!st) {
            ix = System.currentTimeMillis();
            st = true;
        }
        com.byazt.hv.qj.st();
        this.ax = new WeakReference<>(activity);
        if (com.byazt.hv.dm.iy().wy()) {
            return;
        }
        if (activity != null && activity.getComponentName() != null) {
            com.byazt.iv.ix.st().st(activity.getComponentName().getClassName());
        }
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        e.st().st(activity.getIntent());
    }

    public void k() {
        com.byazt.iv.ix.st().ix();
    }

    public boolean st(boolean z) {
        Activity activity;
        Window window;
        WeakReference<Activity> weakReference = this.ax;
        return (weakReference == null || (activity = weakReference.get()) == null || (window = activity.getWindow()) == null) ? z : window.getDecorView().hasWindowFocus();
    }

    public boolean st(@ForbidWrapParam Activity activity) {
        return activity != null && this.dm.contains(Integer.valueOf(activity.hashCode()));
    }

    public void st(InterfaceC0195st interfaceC0195st) {
        this.k = interfaceC0195st;
    }

    public void st(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.eb = activityLifecycleCallbacks;
    }

    public void st(com.byazt.xf.st stVar) {
        this.lg.add(new WeakReference<>(stVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(@ForbidWrapParam Activity activity, String str, Window window) {
        if (this.sl.contains(activity.toString())) {
            this.sl.remove(activity.toString());
            if (this.sl.size() == 0) {
                this.mi.set(true);
                com.byazt.zy.ix.k();
                ix(false);
            }
        }
        this.e = new WeakReference<>(activity);
        if (this.k != null) {
            this.k.ix(str, window);
        }
        if (this.eb != null) {
            this.eb.onActivityStopped(activity);
        }
        Iterator<InterfaceC0195st> it = this.v.iterator();
        while (it.hasNext()) {
            InterfaceC0195st next = it.next();
            if (next != null) {
                next.ix(str, window);
            }
        }
        mi();
        ((com.byazt.ze.v) com.byazt.zx.l.st("kv_store_factory")).store();
    }

    public void st(ix ixVar) {
        if (this.m.contains(ixVar)) {
            return;
        }
        this.m.add(ixVar);
    }

    public boolean st(Activity activity, Runnable runnable) {
        boolean add;
        if (activity == null) {
            return false;
        }
        int hashCode = activity.hashCode();
        synchronized (this.t) {
            try {
                Set<Runnable> set = this.t.get(hashCode);
                if (set == null) {
                    set = new HashSet<>();
                    this.t.put(hashCode, set);
                }
                add = set.add(runnable);
            } catch (Throwable th) {
                throw th;
            }
        }
        return add;
    }

    public boolean ix() {
        return re();
    }

    public boolean ix(com.byazt.xf.st stVar) {
        return this.lg.remove(new WeakReference(stVar));
    }

    public void ix(InterfaceC0195st interfaceC0195st) {
        if (this.v.contains(interfaceC0195st)) {
            return;
        }
        this.v.add(interfaceC0195st);
    }

    public void ix(ix ixVar) {
        if (ixVar != null) {
            this.m.remove(ixVar);
        }
    }
}
