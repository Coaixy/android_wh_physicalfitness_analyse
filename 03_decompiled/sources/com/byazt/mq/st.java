package com.byazt.mq;

import com.byazt.hd.ax;
import com.byazt.id.mi;
import com.byazt.id.v;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st extends ThreadPoolExecutor {
    public st(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        this(i, i2, j, timeUnit, blockingQueue, threadFactory, com.byazt.yo.st.st);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        st(runnable);
    }

    public int ix() {
        return 0;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setCorePoolSize(int i) {
        try {
            super.setCorePoolSize(i);
        } catch (Exception e) {
            ax.st("BaseThreadPool", e.getMessage());
        } catch (OutOfMemoryError e2) {
            st(null, e2);
        }
    }

    public boolean st() {
        return false;
    }

    public st(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
    }

    private void st(Runnable runnable) {
        try {
            com.byazt.pm.l lVar = runnable instanceof com.byazt.pm.l ? (com.byazt.pm.l) runnable : new com.byazt.pm.l(runnable);
            lVar.ix();
            v vVar = v.ix;
            if (vVar.ax() && (getCorePoolSize() <= getActiveCount() || getQueue().size() > 0)) {
                ax.ix("BaseThreadPool", "crashing drop task :".concat(String.valueOf(runnable)));
                lVar.st(3);
                vVar.sl().submit(lVar);
                return;
            }
            lVar.st(ix());
            super.execute(lVar);
        } catch (InternalError e) {
            ax.l("BaseThreadPool", e);
        } catch (OutOfMemoryError e2) {
            if (v.ix.ix()) {
                mi.st(false);
            }
            st(runnable, e2);
        }
    }

    public void st(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        com.byazt.pm.l.ix = true;
    }
}
