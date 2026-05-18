package com.byazt.nf;

import android.os.Looper;
import com.byazt.hv.jf;
import com.byazt.hv.q;
import java.util.concurrent.ScheduledExecutorService;

@com.byazt.od.st(st = {0, 1, 788, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static void ix(com.byazt.id.lg lgVar) {
        com.byazt.id.mi.l(lgVar);
    }

    public static void k(Runnable runnable) {
        st(runnable, (ScheduledExecutorService) null);
    }

    public static void l(Runnable runnable) {
        if (jf.ix().hn()) {
            com.byazt.hd.lg.l().post(runnable);
        } else {
            runnable.run();
        }
    }

    public static boolean st() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static void ix(Runnable runnable) {
        if (jf.ix().sv() || Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            q.re().post(runnable);
        }
    }

    public static void st(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            q.re().post(runnable);
        }
    }

    public static void st(Runnable runnable, long j) {
        q.re().postDelayed(runnable, j);
    }

    public static Looper ix() {
        return jf.ix().hn() ? com.byazt.hd.lg.l().getLooper() : Looper.getMainLooper();
    }

    public static void st(com.byazt.id.lg lgVar) {
        com.byazt.id.mi.ix(lgVar);
    }

    public static void st(final Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        if (!st()) {
            if (runnable != null) {
                runnable.run();
            }
        } else if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(runnable);
        } else {
            com.byazt.id.mi.ix(new com.byazt.id.lg("") { // from class: com.byazt.nf.mi.1
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            });
        }
    }
}
