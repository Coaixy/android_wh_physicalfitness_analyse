package com.byazt.mq;

import com.byazt.hd.ax;
import com.byazt.id.v;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends st {
    public AtomicInteger st;

    public ix(int i, int i2, long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, new SynchronousQueue(), threadFactory);
        this.st = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        Runnable poll;
        super.afterExecute(runnable, th);
        BlockingQueue<Runnable> queue = v.ix.lg().getQueue();
        if (queue.size() == 0) {
            return;
        }
        int maximumPoolSize = getMaximumPoolSize();
        if (this.st.get() >= Math.max(getCorePoolSize(), maximumPoolSize / 4)) {
            return;
        }
        try {
            this.st.getAndIncrement();
            int activeCount = getActiveCount();
            while (activeCount < maximumPoolSize / 2 && !isShutdown() && !isTerminated() && !isTerminating() && (poll = queue.poll()) != null) {
                if (poll instanceof com.byazt.pm.l) {
                    com.byazt.pm.l lVar = (com.byazt.pm.l) poll;
                    lVar.st(ix());
                    lVar.ix();
                }
                poll.run();
                activeCount = getActiveCount();
            }
        } finally {
            this.st.getAndDecrement();
        }
    }

    @Override // com.byazt.mq.st, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable instanceof l) {
            super.execute(runnable);
            return;
        }
        if (st(runnable)) {
            return;
        }
        if (!st()) {
            super.execute(runnable);
            return;
        }
        if (runnable instanceof com.byazt.pm.l) {
            ((com.byazt.pm.l) runnable).st(false);
        } else {
            runnable = new l(runnable);
        }
        v.ix.lg().execute(runnable);
    }

    @Override // com.byazt.mq.st
    public int ix() {
        return 1;
    }

    @Override // com.byazt.mq.st
    public void st(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        super.st(runnable, outOfMemoryError);
        if (runnable != null) {
            if (runnable instanceof com.byazt.pm.l) {
                ((com.byazt.pm.l) runnable).st(false);
            } else {
                runnable = new l(runnable);
            }
            v.ix.lg().execute(runnable);
        }
        try {
            allowCoreThreadTimeOut(false);
        } catch (Exception e) {
            ax.l("BigThreadPool", e);
        }
    }

    @Override // com.byazt.mq.st
    public boolean st() {
        return getActiveCount() >= getMaximumPoolSize();
    }

    private boolean st(Runnable runnable) {
        com.byazt.pm.l lVar;
        if (!k.k()) {
            return false;
        }
        if (runnable instanceof com.byazt.pm.l) {
            lVar = (com.byazt.pm.l) runnable;
            if (!lVar.l()) {
                return false;
            }
        } else {
            lVar = new l(runnable);
        }
        com.byazt.pm.l.st.incrementAndGet();
        lVar.st(false);
        v.ix.lg().execute(lVar);
        return true;
    }
}
