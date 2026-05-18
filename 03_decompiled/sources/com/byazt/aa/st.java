package com.byazt.aa;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.oeb.m;
import com.byazt.oyg.dm;
import com.byazt.un.re;
import com.byazt.yw.k;
import java.util.HashSet;

@com.byazt.od.st(st = {0, 1, 1133, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements Application.ActivityLifecycleCallbacks {
    public static long eb = 0;
    public static dm ix = null;
    public static String k = null;
    public static long l = 0;
    public static final HashSet<Integer> lg = new HashSet<>(8);
    public static int mi = -1;
    public static String re;
    public static int st;
    public final re dm;

    public st(re reVar) {
        this.dm = reVar;
    }

    public static dm st(String str, String str2, long j, String str3) {
        dm dmVar = new dm();
        if (TextUtils.isEmpty(str2)) {
            dmVar.ax = str;
        } else {
            dmVar.ax = str + ":" + str2;
        }
        dmVar.ix = j;
        dmVar.sl = -1L;
        if (str3 == null) {
            str3 = "";
        }
        dmVar.t = str3;
        k.st(dmVar);
        return dmVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        lg.add(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        lg.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        dm dmVar = ix;
        if (dmVar != null) {
            k = dmVar.ax;
            long currentTimeMillis = System.currentTimeMillis();
            l = currentTimeMillis;
            st(ix, currentTimeMillis);
            ix = null;
            if (activity.isChild()) {
                return;
            }
            mi = -1;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        dm st2 = st(activity.getClass().getName(), "", System.currentTimeMillis(), k);
        ix = st2;
        st2.q = !lg.remove(Integer.valueOf(activity.hashCode())) ? 1 : 0;
        if (activity.isChild()) {
            return;
        }
        try {
            mi = activity.getWindow().getDecorView().hashCode();
        } catch (Exception e) {
            m.ix(e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        st++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (k != null) {
            int i = st - 1;
            st = i;
            if (i <= 0) {
                k = null;
                re = null;
                eb = 0L;
                l = 0L;
            }
        }
    }

    public static dm st(dm dmVar, long j) {
        dm dmVar2 = (dm) dmVar.clone();
        dmVar2.ix = j;
        long j2 = j - dmVar.ix;
        if (j2 >= 0) {
            dmVar2.sl = j2;
        } else {
            m.ix((Throwable) null);
        }
        k.st(dmVar2);
        return dmVar2;
    }
}
