package com.hihonor.adsdk.common.f;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.ExoPlayer;
import com.hihonor.adsdk.common.f.a0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.Util;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a0 {
    private static final int hnadsa = 60;
    private static volatile d hnadsf = null;
    private static volatile HandlerThread hnadsg = null;
    private static volatile l hnadsh = null;
    private static final int hnadsi = 2000;
    private static ExecutorService hnadsb = hnadsc();
    private static com.hihonor.adsdk.common.d.c hnadsc = new com.hihonor.adsdk.common.d.c();
    private static final AtomicBoolean hnadsd = new AtomicBoolean(false);
    private static final Handler hnadse = new Handler(Looper.getMainLooper());
    public static boolean hnadsj = true;

    public class a implements ThreadFactory {
        final /* synthetic */ String hnadsa;

        public a(String str) {
            this.hnadsa = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "pool-".concat(this.hnadsa).concat("-thread"));
        }
    }

    public class b implements MessageQueue.IdleHandler {
        final /* synthetic */ Runnable hnadsa;

        public b(Runnable runnable) {
            this.hnadsa = runnable;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            this.hnadsa.run();
            return false;
        }
    }

    private static ThreadFactory hnadsa(String str) {
        return new a(str);
    }

    public static void hnadsb(@NonNull Runnable runnable) {
        hnadsb.execute(runnable);
    }

    private static ThreadPoolExecutor hnadsc() {
        return new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("adsdk-business", false));
    }

    public static boolean hnadsd() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static void hnadse(@NonNull Runnable runnable) {
        if (hnadsj) {
            hnadsc.execute(runnable);
        } else {
            hnadsb(runnable);
        }
    }

    public static void hnadsf(Runnable runnable) {
        Handler handler = hnadsf;
        if (handler == null) {
            handler = hnadsa();
        }
        handler.getLooper().getQueue().addIdleHandler(new b(runnable));
    }

    public static synchronized void hnadsg() {
        synchronized (a0.class) {
            if (hnadsd.compareAndSet(true, false) && hnadsg != null) {
                hnadsg.quitSafely();
                hnadsg = null;
                hnadsf = null;
            }
        }
    }

    public static void hnadsh(@NonNull Runnable runnable) {
        if (hnadsd()) {
            hnadsb(runnable);
        } else {
            runnable.run();
        }
    }

    public static void hnadsa(@NonNull Runnable runnable) {
        hnadse.removeCallbacks(runnable);
    }

    public static void hnadsb(Runnable runnable, long j) {
        Handler handler = hnadsf;
        if (handler == null) {
            handler = hnadsa();
        }
        handler.postDelayed(runnable, j);
    }

    public static void hnadsd(Runnable runnable) {
        hnadsa(new com.hihonor.adsdk.common.d.a(runnable), 0L);
    }

    @NonNull
    private static Handler hnadsa() {
        AtomicBoolean atomicBoolean = hnadsd;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                try {
                    if (!atomicBoolean.get()) {
                        com.hihonor.adsdk.common.b.b.hnadsb("ThreadManager", "HandlerThread not init", new Object[0]);
                        hnadsg = new HandlerThread("LOOP_SUB");
                        hnadsg.start();
                        hnadsf = new d(hnadsg.getLooper());
                        hnadsf.hnadsa = hnadsh;
                        atomicBoolean.set(true);
                    }
                } finally {
                }
            }
        }
        return hnadsf;
    }

    public static void hnadsc(Runnable runnable) {
        hnadsa(runnable, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void hnadse() {
        List<Runnable> hnadsa2 = hnadsc.hnadsa();
        if (hnadsa2 == null) {
            return;
        }
        com.hihonor.adsdk.common.b.b.hnadsc("ThreadManager", "getRemainTask:" + hnadsa2.size(), new Object[0]);
        Iterator<Runnable> it = hnadsa2.iterator();
        while (it.hasNext()) {
            hnadsb(it.next());
        }
    }

    public static void hnadsf() {
        hnadsb(new Runnable() { // from class: kd1
            @Override // java.lang.Runnable
            public final void run() {
                a0.hnadse();
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    public static Executor hnadsb() {
        if (hnadsj) {
            return hnadsc;
        }
        return null;
    }

    public static void hnadsg(Runnable runnable) {
        hnadsb(runnable, 0L);
    }

    public static void hnadsa(l lVar) {
        hnadsh = lVar;
        d dVar = hnadsf;
        if (dVar != null) {
            dVar.hnadsa = lVar;
        }
    }

    public static void hnadsa(Runnable runnable, long j) {
        hnadse.postDelayed(runnable, j);
    }
}
