package com.byazt.gc;

import android.os.Handler;
import android.os.HandlerThread;
import com.byazt.ip.re;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class st {
    public static volatile st st;
    public volatile ThreadPoolExecutor ix = null;
    public final Handler l;

    private st() {
        HandlerThread handlerThread = new HandlerThread("csj_api_main");
        handlerThread.start();
        this.l = new Handler(handlerThread.getLooper());
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                st = new st();
            }
        }
        return st;
    }

    public Handler ix() {
        return this.l;
    }

    public ExecutorService l() {
        if (this.ix == null) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, Integer.MAX_VALUE, 1000L, TimeUnit.MILLISECONDS, new SynchronousQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            this.ix = threadPoolExecutor;
        }
        return this.ix;
    }

    public void st(Runnable runnable) {
        if (runnable != null) {
            try {
                this.l.post(runnable);
            } catch (Throwable th) {
                re.st(th);
            }
        }
    }

    public void st(ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor != null) {
            if (this.ix != null) {
                re.ix("ApiThread", "setPluginExecutor: 释放掉api层的线程池");
                st(threadPoolExecutor, this.ix);
            }
            this.ix = threadPoolExecutor;
        }
    }

    private void st(ExecutorService executorService, final ThreadPoolExecutor threadPoolExecutor) {
        executorService.execute(new Runnable() { // from class: com.byazt.gc.st.1
            @Override // java.lang.Runnable
            public void run() {
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                if (threadPoolExecutor2 == null) {
                    return;
                }
                try {
                    threadPoolExecutor2.setKeepAliveTime(1L, TimeUnit.MILLISECONDS);
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    while (true) {
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException unused) {
                        }
                        if (threadPoolExecutor.getQueue().size() <= 0 && threadPoolExecutor.getActiveCount() == 0) {
                            threadPoolExecutor.shutdown();
                            return;
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        });
    }
}
