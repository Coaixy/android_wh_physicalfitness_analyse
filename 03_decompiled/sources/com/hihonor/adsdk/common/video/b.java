package com.hihonor.adsdk.common.video;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    private static volatile AtomicBoolean hnadsa = new AtomicBoolean(false);
    private static volatile Handler hnadsb;
    private static volatile HandlerThread hnadsc;

    private static synchronized void hnadsa() {
        synchronized (b.class) {
            if (!hnadsa.get()) {
                com.hihonor.adsdk.common.b.b.hnadsb("ThreadManager", "excutor not init", new Object[0]);
                hnadsb();
            }
        }
    }

    public static synchronized void hnadsb() {
        synchronized (b.class) {
            if (hnadsa.compareAndSet(false, true)) {
                hnadsc = new HandlerThread("MEDIA_THREAD");
                hnadsc.start();
                hnadsb = new Handler(hnadsc.getLooper());
            }
        }
    }

    public static synchronized void hnadsa(Runnable runnable) {
        synchronized (b.class) {
            hnadsa(runnable, 0L);
        }
    }

    public static synchronized void hnadsa(Runnable runnable, long j) {
        synchronized (b.class) {
            hnadsa();
            hnadsb.postDelayed(runnable, j);
        }
    }
}
