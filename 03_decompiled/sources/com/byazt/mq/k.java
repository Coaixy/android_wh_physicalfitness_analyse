package com.byazt.mq;

import com.byazt.hd.ax;
import com.byazt.id.mi;
import com.byazt.id.v;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends st {
    public ScheduledFuture<?> st;

    public k(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory);
    }

    private void eb() {
        BlockingQueue<Runnable> queue = getQueue();
        int dm = v.ix.dm();
        if (getCorePoolSize() == dm || queue == null || queue.size() != 0) {
            return;
        }
        setCorePoolSize(dm);
    }

    public static boolean k() {
        ThreadPoolExecutor lg = v.ix.lg();
        if (lg.getQueue().size() != 0 || lg.isShutdown() || lg.isTerminated()) {
            return false;
        }
        int activeCount = lg.getActiveCount();
        int corePoolSize = lg.getCorePoolSize();
        return activeCount < corePoolSize + (-1) && com.byazt.pm.l.st.get() < corePoolSize / 2;
    }

    private boolean re() {
        BlockingQueue<Runnable> queue = getQueue();
        int corePoolSize = getCorePoolSize();
        int i = corePoolSize * 2;
        int min = Math.min(corePoolSize + 4, mi.st);
        if (corePoolSize >= min || queue == null || queue.size() < i) {
            return false;
        }
        try {
            setCorePoolSize(min);
            return true;
        } catch (Exception e) {
            ax.st("BizCoreThreadPool", e.getMessage());
            return false;
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        if (mi.eb()) {
            eb();
        }
    }

    @Override // com.byazt.mq.st, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (mi.eb()) {
            re();
        }
        super.execute(runnable);
    }

    @Override // com.byazt.mq.st
    public int ix() {
        return 2;
    }

    public void l() {
        ScheduledFuture<?> scheduledFuture = this.st;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b A[RETURN] */
    @Override // com.byazt.mq.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(java.lang.Runnable r3, java.lang.OutOfMemoryError r4) {
        /*
            r2 = this;
            super.st(r3, r4)
            r0 = 0
            if (r3 == 0) goto Lf
            java.util.concurrent.BlockingQueue r1 = r2.getQueue()     // Catch: java.lang.Throwable -> L18
            boolean r3 = r1.offer(r3)     // Catch: java.lang.Throwable -> L18
            goto L13
        Lf:
            r3 = 1
            com.byazt.id.mi.st(r0)     // Catch: java.lang.Throwable -> L17
        L13:
            r2.allowCoreThreadTimeOut(r0)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = r3
        L18:
            r3 = r0
        L19:
            if (r3 == 0) goto L1c
            return
        L1c:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.mq.k.st(java.lang.Runnable, java.lang.OutOfMemoryError):void");
    }

    @Override // com.byazt.mq.st
    public boolean st() {
        BlockingQueue<Runnable> queue = getQueue();
        return queue != null && queue.size() > getCorePoolSize() * 2;
    }
}
