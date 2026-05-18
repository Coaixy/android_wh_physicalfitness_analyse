package com.byazt.yo;

import com.byazt.id.v;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 440, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends st {
    public k(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, new com.byazt.pm.st(blockingQueue), new com.byazt.pm.k(threadFactory, 2));
        st();
    }

    private ExecutorService ix() {
        com.byazt.id.k kVar = com.byazt.id.k.st;
        return kVar.st("PThreadPoolExecutor", kVar.st(getQueue()));
    }

    private void st() {
        if (v.ix.eb()) {
            if (!allowsCoreThreadTimeOut()) {
                setKeepAliveTime(st(20L), TimeUnit.SECONDS);
                try {
                    super.allowCoreThreadTimeOut(true);
                } catch (Throwable unused) {
                }
            }
            com.byazt.id.k.st.st(this);
        }
    }

    @Override // com.byazt.yo.st, java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public void allowCoreThreadTimeOut(boolean z) {
    }

    @Override // com.byazt.yo.st, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor, com.byazt.id.ix
    public void execute(Runnable runnable) {
        if (!v.ix.eb()) {
            super.execute(runnable);
            return;
        }
        try {
            super.execute(runnable);
        } catch (OutOfMemoryError e) {
            ExecutorService ix = ix();
            if (ix == null) {
                throw e;
            }
            ix.execute(runnable);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void finalize() {
        super.finalize();
        shutdown();
        com.byazt.id.k.st.ix(this);
    }

    @Override // com.byazt.yo.st, java.util.concurrent.ThreadPoolExecutor, com.byazt.id.ix
    public void setThreadFactory(ThreadFactory threadFactory) {
        super.setThreadFactory(new com.byazt.pm.k(threadFactory, 2));
    }

    @Override // com.byazt.yo.st, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public void shutdown() {
        super.shutdown();
        com.byazt.id.k.st.ix(this);
    }

    @Override // com.byazt.yo.st, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public List shutdownNow() {
        com.byazt.id.k.st.ix(this);
        return super.shutdownNow();
    }

    @Override // com.byazt.yo.st, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public <T> Future<T> submit(Callable<T> callable) {
        if (!v.ix.eb()) {
            return super.submit(callable);
        }
        try {
            return super.submit(callable);
        } catch (OutOfMemoryError e) {
            ExecutorService ix = ix();
            if (ix != null) {
                return ix.submit(callable);
            }
            throw e;
        }
    }

    public k(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, i2, j, timeUnit, new com.byazt.pm.st(blockingQueue), new com.byazt.pm.k(threadFactory, 2), rejectedExecutionHandler);
        st();
    }

    private long st(long j) {
        long min = Math.min(j, getKeepAliveTime(TimeUnit.SECONDS));
        if (min > 1) {
            return min;
        }
        return 1L;
    }

    @Override // com.byazt.yo.st, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public <T> Future<T> submit(Runnable runnable, T t) {
        if (v.ix.eb()) {
            try {
                return super.submit(runnable, t);
            } catch (OutOfMemoryError e) {
                ExecutorService ix = ix();
                if (ix != null) {
                    return ix.submit(runnable, t);
                }
                throw e;
            }
        }
        return super.submit(runnable, t);
    }

    @Override // com.byazt.yo.st, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.byazt.id.ix
    public Future submit(Runnable runnable) {
        if (v.ix.eb()) {
            try {
                return super.submit(runnable);
            } catch (OutOfMemoryError e) {
                ExecutorService ix = ix();
                if (ix != null) {
                    return ix.submit(runnable);
                }
                throw e;
            }
        }
        return super.submit(runnable);
    }
}
