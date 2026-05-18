package com.byazt.orw;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 1150, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static final int dm;
    public static HandlerThread eb = null;
    public static final Object ix = new Object();
    public static Handler k = null;
    public static boolean l = false;
    public static final ThreadPoolExecutor lg;
    public static final Executor m;
    public static final int mi;
    public static Handler re = null;
    public static final /* synthetic */ boolean st = true;

    static {
        st();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        mi = availableProcessors;
        dm = Math.min(availableProcessors, 4);
        lg = lg();
        m = m();
    }

    private static boolean dm() {
        HandlerThread handlerThread = eb;
        return (handlerThread == null || !handlerThread.isAlive() || re == null) ? false : true;
    }

    public static boolean eb() {
        return k().getLooper() == Looper.myLooper();
    }

    public static Looper ix() {
        if (dm()) {
            return eb.getLooper();
        }
        return null;
    }

    public static Handler k() {
        Handler handler;
        synchronized (ix) {
            try {
                if (k == null) {
                    if (l) {
                        throw new RuntimeException("Did not yet override the UI thread");
                    }
                    k = new Handler(Looper.getMainLooper());
                }
                handler = k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static boolean l() {
        return dm() && eb.getLooper() == Looper.myLooper();
    }

    private static ThreadPoolExecutor lg() {
        int i = dm;
        com.byazt.yo.k kVar = new com.byazt.yo.k(i, i, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(1024), st("gm_t_executor:"), new ThreadPoolExecutor.DiscardOldestPolicy() { // from class: com.byazt.orw.eb.2
            @Override // java.util.concurrent.ThreadPoolExecutor.DiscardOldestPolicy, java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                super.rejectedExecution(runnable, threadPoolExecutor);
                com.byazt.kn.st.st().l();
            }
        });
        try {
            kVar.allowCoreThreadTimeOut(true);
        } catch (Exception e) {
            ax.l("ThreadHelper", "stackerror:", e);
        } catch (NoSuchMethodError e2) {
            ax.st(e2);
        }
        return kVar;
    }

    private static Executor m() {
        return new com.byazt.yo.k(2, 2, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), st("gm_t_log_upload:"), new ThreadPoolExecutor.DiscardPolicy());
    }

    public static Executor mi() {
        return m;
    }

    public static Executor re() {
        return lg;
    }

    public static void st() {
        try {
            HandlerThread handlerThread = new HandlerThread("gm_t_main", -19);
            eb = handlerThread;
            handlerThread.start();
            re = new Handler(eb.getLooper());
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public static void ix(Runnable runnable) {
        if (eb()) {
            runnable.run();
            return;
        }
        FutureTask futureTask = new FutureTask(runnable, null);
        st(futureTask);
        try {
            futureTask.get();
        } catch (Exception e) {
            throw new RuntimeException("Exception occured while waiting for runnable", e);
        }
    }

    public static void l(Runnable runnable) {
        if (eb()) {
            runnable.run();
        } else {
            k().post(runnable);
        }
    }

    public static void st(Runnable runnable) {
        if (dm()) {
            if (l()) {
                runnable.run();
                return;
            } else {
                re.post(runnable);
                return;
            }
        }
        st();
    }

    public static void k(Runnable runnable) {
        st(lg, runnable);
    }

    public static void st(Runnable runnable, long j) {
        if (dm()) {
            re.postDelayed(runnable, j);
        } else {
            st();
        }
    }

    public static ThreadFactory st(final String str) {
        return new ThreadFactory() { // from class: com.byazt.orw.eb.1
            public final AtomicInteger ix = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new com.byazt.yo.l(runnable, str + " # " + this.ix.getAndIncrement());
            }
        };
    }

    public static <T> FutureTask<T> st(FutureTask<T> futureTask) {
        k().post(futureTask);
        return futureTask;
    }

    public static ExecutorService st(String str, int i, RejectedExecutionHandler rejectedExecutionHandler) {
        return new com.byazt.yo.k(1, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(i), st("gm_t_single_".concat(String.valueOf(str))), rejectedExecutionHandler);
    }

    private static boolean st(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
            return true;
        } catch (Throwable th) {
            ax.l("ThreadHelper", "stackerror:", th);
            return false;
        }
    }
}
