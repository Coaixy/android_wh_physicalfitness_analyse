package com.byazt.pm;

import com.byazt.id.v;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

@com.byazt.od.st(st = {0, 1, 688, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements com.byazt.id.ix {
    public volatile long dm;
    public int eb;
    public final BlockingQueue<Runnable> ix;
    public final Condition k;
    public final ReentrantLock l;
    public volatile int lg;
    public final ThreadPoolExecutor m;
    public volatile RejectedExecutionHandler mi;
    public volatile ThreadFactory re;
    public volatile int sl;
    public final AtomicInteger st = new AtomicInteger(st(-536870912, 0));
    public ThreadPoolExecutor t;
    public boolean v;

    public re(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler, ThreadPoolExecutor threadPoolExecutor) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.l = reentrantLock;
        this.k = reentrantLock.newCondition();
        if (i < 0 || i2 <= 0 || i2 < i || j < 0) {
            throw new IllegalArgumentException();
        }
        if (blockingQueue == null || threadFactory == null || rejectedExecutionHandler == null) {
            throw null;
        }
        this.lg = i;
        this.sl = i2;
        this.ix = blockingQueue;
        this.dm = timeUnit.toNanos(j);
        this.re = threadFactory;
        this.mi = rejectedExecutionHandler;
        this.m = threadPoolExecutor;
    }

    private boolean eb(int i) {
        return this.st.compareAndSet(i, i - 1);
    }

    private static int ix(int i) {
        return i & 536870911;
    }

    private boolean k(int i) {
        return this.st.compareAndSet(i, i + 1);
    }

    private static boolean l(int i) {
        return i < 0;
    }

    private boolean mi(int i) {
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return com.byazt.mq.k.k();
        }
        return false;
    }

    private void re(int i) {
        int i2;
        do {
            i2 = this.st.get();
            if (l(i2, i)) {
                return;
            }
        } while (!this.st.compareAndSet(i2, st(i, ix(i2))));
    }

    private static int st(int i) {
        return i & (-536870912);
    }

    @Override // com.byazt.id.ix
    public void allowCoreThreadTimeOut(boolean z) {
        this.v = true;
    }

    @Override // com.byazt.id.ix
    public boolean allowsCoreThreadTimeOut() {
        return this.v;
    }

    @Override // com.byazt.id.ix
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        ReentrantLock reentrantLock = this.l;
        reentrantLock.lock();
        while (!l(this.st.get(), 1610612736)) {
            try {
                if (nanos <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                nanos = this.k.awaitNanos(nanos);
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
        return true;
    }

    @Override // com.byazt.id.ix
    public void execute(Runnable runnable) {
        l lVar;
        if (runnable == null) {
            return;
        }
        if (runnable instanceof l) {
            lVar = (l) runnable;
            lVar.st(this);
        } else {
            lVar = new l(runnable, this);
        }
        st(lVar);
    }

    public void finalize() {
        shutdown();
    }

    @Override // com.byazt.id.ix
    public int getActiveCount() {
        return ix(this.st.get());
    }

    @Override // com.byazt.id.ix
    public long getCompletedTaskCount() {
        return 0L;
    }

    @Override // com.byazt.id.ix
    public int getCorePoolSize() {
        return this.lg;
    }

    @Override // com.byazt.id.ix
    public long getKeepAliveTime(TimeUnit timeUnit) {
        return timeUnit.convert(this.dm, TimeUnit.NANOSECONDS);
    }

    @Override // com.byazt.id.ix
    public int getLargestPoolSize() {
        return 0;
    }

    @Override // com.byazt.id.ix
    public int getMaximumPoolSize() {
        return this.sl;
    }

    @Override // com.byazt.id.ix
    public int getPoolSize() {
        if (l(this.st.get(), 1073741824)) {
            return 0;
        }
        return ix(this.st.get());
    }

    @Override // com.byazt.id.ix
    public BlockingQueue<Runnable> getQueue() {
        return this.ix;
    }

    @Override // com.byazt.id.ix
    public RejectedExecutionHandler getRejectedExecutionHandler() {
        return this.mi;
    }

    @Override // com.byazt.id.ix
    public long getTaskCount() {
        return 0L;
    }

    @Override // com.byazt.id.ix
    public ThreadFactory getThreadFactory() {
        return this.re;
    }

    @Override // com.byazt.id.ix
    public boolean isShutdown() {
        return !l(this.st.get());
    }

    @Override // com.byazt.id.ix
    public boolean isTerminated() {
        return l(this.st.get(), 1610612736);
    }

    @Override // com.byazt.id.ix
    public boolean isTerminating() {
        int i = this.st.get();
        return !l(i) && ix(i, 1610612736);
    }

    @Override // com.byazt.id.ix
    public int prestartAllCoreThreads() {
        return 0;
    }

    @Override // com.byazt.id.ix
    public boolean prestartCoreThread() {
        return false;
    }

    @Override // com.byazt.id.ix
    public void purge() {
        BlockingQueue<Runnable> blockingQueue = this.ix;
        try {
            Iterator<Runnable> it = blockingQueue.iterator();
            while (it.hasNext()) {
                Runnable next = it.next();
                if ((next instanceof Future) && ((Future) next).isCancelled()) {
                    it.remove();
                }
            }
        } catch (ConcurrentModificationException unused) {
            for (Object obj : blockingQueue.toArray()) {
                if ((obj instanceof Future) && ((Future) obj).isCancelled()) {
                    blockingQueue.remove(obj);
                }
            }
        }
        ix();
    }

    @Override // com.byazt.id.ix
    public boolean remove(Runnable runnable) {
        boolean remove = this.ix.remove(runnable);
        ix();
        return remove;
    }

    @Override // com.byazt.id.ix
    public void setCorePoolSize(int i) {
    }

    @Override // com.byazt.id.ix
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (j == 0 && allowsCoreThreadTimeOut()) {
            throw new IllegalArgumentException("Core threads must have nonzero keep alive times");
        }
        this.dm = timeUnit.toNanos(j);
    }

    @Override // com.byazt.id.ix
    public void setMaximumPoolSize(int i) {
        if (i <= 0 || i < this.lg) {
            throw new IllegalArgumentException();
        }
        this.sl = i;
        this.st.get();
    }

    @Override // com.byazt.id.ix
    public void setRejectedExecutionHandler(RejectedExecutionHandler rejectedExecutionHandler) {
        rejectedExecutionHandler.getClass();
        this.mi = rejectedExecutionHandler;
    }

    @Override // com.byazt.id.ix
    public void setThreadFactory(ThreadFactory threadFactory) {
        threadFactory.getClass();
        this.re = threadFactory;
    }

    @Override // com.byazt.id.ix
    public void shutdown() {
        ReentrantLock reentrantLock = this.l;
        reentrantLock.lock();
        try {
            re(0);
            reentrantLock.unlock();
            ix();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.byazt.id.ix
    public List<Runnable> shutdownNow() {
        ReentrantLock reentrantLock = this.l;
        reentrantLock.lock();
        try {
            re(536870912);
            List<Runnable> k = k();
            reentrantLock.unlock();
            ix();
            return k;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.byazt.id.ix
    public Future<?> submit(Runnable runnable) {
        if (runnable == null) {
            return null;
        }
        FutureTask futureTask = new FutureTask(runnable, null);
        execute(futureTask);
        return futureTask;
    }

    @Override // com.byazt.id.ix
    public String toString() {
        int i = this.st.get();
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + "[" + (ix(i, 0) ? "Running" : l(i, 1610612736) ? "Terminated" : "Shutting down") + ", runnable name = , core size = " + this.lg + ", max size = " + this.sl + ", worker count = " + ix(i) + ", queued tasks = " + this.ix.size() + "]";
    }

    private void eb() {
        ReentrantLock reentrantLock = this.l;
        reentrantLock.lock();
        try {
            l();
            ix();
        } finally {
            reentrantLock.unlock();
        }
    }

    private static boolean ix(int i, int i2) {
        return i < i2;
    }

    private List<Runnable> k() {
        BlockingQueue<Runnable> blockingQueue = this.ix;
        ArrayList arrayList = new ArrayList();
        blockingQueue.drainTo(arrayList);
        if (!blockingQueue.isEmpty()) {
            for (Runnable runnable : (Runnable[]) blockingQueue.toArray(new Runnable[0])) {
                if (blockingQueue.remove(runnable)) {
                    if (runnable instanceof l) {
                        arrayList.add(((l) runnable).l);
                    } else {
                        arrayList.add(runnable);
                    }
                }
            }
        }
        return arrayList;
    }

    private static boolean l(int i, int i2) {
        return i >= i2;
    }

    private static int st(int i, int i2) {
        return i | i2;
    }

    private void l() {
        while (!eb(this.st.get())) {
        }
    }

    public final void ix() {
        while (true) {
            int i = this.st.get();
            if (l(i) || l(i, 1073741824)) {
                return;
            }
            if ((st(i) == 0 && !this.ix.isEmpty()) || ix(i) != 0) {
                return;
            }
            ReentrantLock reentrantLock = this.l;
            reentrantLock.lock();
            try {
                if (this.st.compareAndSet(i, st(1073741824, 0))) {
                    this.st.set(st(1610612736, 0));
                    this.k.signalAll();
                    return;
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public ThreadPoolExecutor st() {
        if (this.t == null) {
            this.t = v.ix.m();
        }
        return this.t;
    }

    @Override // com.byazt.id.ix
    public <T> Future<T> submit(Callable<T> callable) {
        if (callable == null) {
            return null;
        }
        FutureTask futureTask = new FutureTask(callable);
        execute(futureTask);
        return futureTask;
    }

    @Override // com.byazt.id.ix
    public <T> Future<T> submit(Runnable runnable, T t) {
        if (runnable == null) {
            return null;
        }
        FutureTask futureTask = new FutureTask(runnable, t);
        execute(futureTask);
        return futureTask;
    }

    public final void st(Runnable runnable) {
        this.mi.rejectedExecution(runnable, this.m);
    }

    private void st(l lVar) {
        int i = this.st.get();
        if (ix(i) < this.lg) {
            if (ix((Runnable) lVar, true)) {
                v.ix.mi();
                return;
            }
            i = this.st.get();
        }
        if (ix(i) == 0) {
            if (ix((Runnable) lVar, false)) {
                v.ix.mi();
                return;
            }
            i = this.st.get();
        }
        if (l(i) && this.ix.offer(lVar)) {
            if (!l(this.st.get()) && remove(lVar)) {
                st(lVar.st());
                v.ix.mi();
                return;
            } else {
                v.ix.mi();
                return;
            }
        }
        if (ix(i) < this.sl && ix((Runnable) lVar, false)) {
            v.ix.mi();
        } else {
            st(lVar.st());
            v.ix.mi();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0083, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean ix(java.lang.Runnable r6, boolean r7) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicInteger r0 = r5.st
            int r0 = r0.get()
            int r1 = st(r0)
            r2 = 0
            if (r1 < 0) goto L1a
            if (r1 != 0) goto L19
            if (r6 != 0) goto L19
            java.util.concurrent.BlockingQueue<java.lang.Runnable> r3 = r5.ix
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L1a
        L19:
            return r2
        L1a:
            int r3 = ix(r0)
            r4 = 536870911(0x1fffffff, float:1.0842021E-19)
            if (r3 >= r4) goto L83
            if (r7 == 0) goto L28
            int r4 = r5.lg
            goto L2a
        L28:
            int r4 = r5.sl
        L2a:
            if (r3 < r4) goto L2d
            goto L83
        L2d:
            boolean r0 = r5.k(r0)
            if (r0 != 0) goto L40
            java.util.concurrent.atomic.AtomicInteger r0 = r5.st
            int r0 = r0.get()
            int r3 = st(r0)
            if (r3 != r1) goto L0
            goto L1a
        L40:
            java.util.concurrent.locks.ReentrantLock r7 = r5.l     // Catch: java.lang.Throwable -> L79
            r7.lock()     // Catch: java.lang.Throwable -> L79
            java.util.concurrent.atomic.AtomicInteger r0 = r5.st     // Catch: java.lang.Throwable -> L6d
            int r0 = r0.get()     // Catch: java.lang.Throwable -> L6d
            int r0 = st(r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 < 0) goto L55
            if (r0 != 0) goto L70
            if (r6 != 0) goto L70
        L55:
            java.util.concurrent.ThreadPoolExecutor r0 = r5.st()     // Catch: java.lang.Throwable -> L6d
            r0.execute(r6)     // Catch: java.lang.Throwable -> L6d
            java.util.concurrent.atomic.AtomicInteger r6 = r5.st     // Catch: java.lang.Throwable -> L6d
            int r6 = r6.get()     // Catch: java.lang.Throwable -> L6d
            int r6 = ix(r6)     // Catch: java.lang.Throwable -> L6d
            int r0 = r5.eb     // Catch: java.lang.Throwable -> L6d
            if (r6 <= r0) goto L6f
            r5.eb = r6     // Catch: java.lang.Throwable -> L6d
            goto L6f
        L6d:
            r6 = move-exception
            goto L7b
        L6f:
            r2 = 1
        L70:
            r7.unlock()     // Catch: java.lang.Throwable -> L79
            if (r2 != 0) goto L78
            r5.eb()
        L78:
            return r2
        L79:
            r6 = move-exception
            goto L7f
        L7b:
            r7.unlock()     // Catch: java.lang.Throwable -> L79
            throw r6     // Catch: java.lang.Throwable -> L79
        L7f:
            r5.eb()
            throw r6
        L83:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.pm.re.ix(java.lang.Runnable, boolean):boolean");
    }

    public void st(Runnable runnable, boolean z) {
        int i = this.st.get();
        int ix = ix(runnable);
        if (ix(i, 536870912)) {
            do {
                Runnable poll = this.ix.poll();
                if (poll != null) {
                    if (mi(ix) && (poll instanceof l)) {
                        l lVar = (l) poll;
                        lVar.ix();
                        lVar.st(ix);
                        lVar.st((re) null);
                        poll.run();
                    } else {
                        st().execute(poll);
                        return;
                    }
                } else {
                    l();
                    return;
                }
            } while (ix(i, 536870912));
            ix();
            return;
        }
        ix();
    }

    private int ix(Runnable runnable) {
        if (runnable instanceof l) {
            return ((l) runnable).k();
        }
        return 0;
    }
}
