package com.byazt.id;

import com.byazt.hd.ax;
import com.huawei.hms.framework.common.BundleUtil;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 116, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static final k st = new k();
    public final List<WeakReference<ThreadPoolExecutor>> ix = new ArrayList();
    public st k;
    public ix l;

    public interface ix {
    }

    public interface st {
    }

    private k() {
        ix().schedule(new Runnable() { // from class: com.byazt.id.k.4
            @Override // java.lang.Runnable
            public void run() {
            }
        }, 1L, TimeUnit.MINUTES);
    }

    private ScheduledExecutorService ix() {
        return v.ix.sl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        List<ThreadPoolExecutor> st2 = st(null, false, false);
        if (st2 == null || st2.size() == 0) {
            return;
        }
        if (this.l != null) {
            eb.st();
        }
        HashMap hashMap = new HashMap();
        for (ThreadPoolExecutor threadPoolExecutor : st2) {
            if (threadPoolExecutor != null) {
                ThreadFactory threadFactory = threadPoolExecutor.getThreadFactory();
                if (threadFactory instanceof m) {
                    hashMap.put(((m) threadFactory).st + BundleUtil.UNDERLINE_TAG + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else if (threadFactory instanceof com.byazt.pm.k) {
                    hashMap.put(((com.byazt.pm.k) threadFactory).st() + BundleUtil.UNDERLINE_TAG + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else {
                    hashMap.put(threadFactory.getClass().getName() + BundleUtil.UNDERLINE_TAG + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                }
                st(threadPoolExecutor);
            }
        }
        if (this.l != null) {
            eb.st();
        }
    }

    public synchronized void ix(com.byazt.yo.k kVar) {
        Iterator<WeakReference<ThreadPoolExecutor>> it = this.ix.iterator();
        while (it.hasNext()) {
            if (it.next().get() == kVar) {
                it.remove();
            }
        }
    }

    public synchronized void st(com.byazt.yo.k kVar) {
        ix(kVar);
        this.ix.add(new WeakReference<>(kVar));
    }

    public String st(BlockingQueue blockingQueue) {
        if (blockingQueue instanceof com.byazt.pm.st) {
            return ((com.byazt.pm.st) blockingQueue).st();
        }
        return blockingQueue.getClass().getName();
    }

    public ThreadPoolExecutor st(String str, String str2) {
        List<ThreadPoolExecutor> st2 = st(str2, false, true);
        st(st2, str);
        ThreadPoolExecutor threadPoolExecutor = st2.size() > 0 ? st2.get(0) : null;
        st();
        return threadPoolExecutor;
    }

    private synchronized List<ThreadPoolExecutor> st(String str, boolean z, boolean z2) {
        ArrayList arrayList;
        ThreadPoolExecutor threadPoolExecutor;
        boolean z3;
        try {
            arrayList = new ArrayList();
            for (WeakReference<ThreadPoolExecutor> weakReference : this.ix) {
                if (weakReference != null && (threadPoolExecutor = weakReference.get()) != null) {
                    BlockingQueue<Runnable> queue = threadPoolExecutor.getQueue();
                    if (queue instanceof com.byazt.pm.st) {
                        z3 = ((com.byazt.pm.st) queue).ix() instanceof PriorityBlockingQueue;
                    } else {
                        z3 = queue instanceof PriorityBlockingQueue;
                    }
                    if (!threadPoolExecutor.isShutdown() && !threadPoolExecutor.isTerminated() && !threadPoolExecutor.isTerminating() && threadPoolExecutor.getQueue().isEmpty() && (str == null || !z3)) {
                        if (threadPoolExecutor.getActiveCount() < threadPoolExecutor.getPoolSize()) {
                            arrayList.add(threadPoolExecutor);
                            if (z) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            if (z2 && !z) {
                try {
                    Collections.sort(arrayList, new Comparator<ThreadPoolExecutor>() { // from class: com.byazt.id.k.1
                        @Override // java.util.Comparator
                        /* renamed from: st, reason: merged with bridge method [inline-methods] */
                        public int compare(ThreadPoolExecutor threadPoolExecutor2, ThreadPoolExecutor threadPoolExecutor3) {
                            int poolSize = threadPoolExecutor2.getPoolSize() - threadPoolExecutor2.getActiveCount();
                            int poolSize2 = threadPoolExecutor3.getPoolSize() - threadPoolExecutor3.getActiveCount();
                            if (poolSize2 > poolSize) {
                                return 1;
                            }
                            return poolSize > poolSize2 ? -1 : 0;
                        }
                    });
                } catch (Exception e) {
                    ax.st(e);
                }
            }
            arrayList.size();
            this.ix.size();
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public void st() {
        if (v.ix.st()) {
            ix().schedule(new Runnable() { // from class: com.byazt.id.k.2
                @Override // java.lang.Runnable
                public void run() {
                    k.this.l();
                }
            }, 100L, TimeUnit.MILLISECONDS);
        }
    }

    private void st(final ThreadPoolExecutor threadPoolExecutor) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        final long keepAliveTime = threadPoolExecutor.getKeepAliveTime(timeUnit);
        final boolean allowsCoreThreadTimeOut = threadPoolExecutor.allowsCoreThreadTimeOut();
        threadPoolExecutor.setKeepAliveTime(1L, timeUnit);
        if (allowsCoreThreadTimeOut) {
            threadPoolExecutor.allowCoreThreadTimeOut(false);
        }
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        ix().schedule(new Runnable() { // from class: com.byazt.id.k.3
            @Override // java.lang.Runnable
            public void run() {
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                long j = keepAliveTime;
                if (j == 0) {
                    j = 60;
                }
                threadPoolExecutor2.setKeepAliveTime(j, TimeUnit.NANOSECONDS);
                threadPoolExecutor.allowCoreThreadTimeOut(allowsCoreThreadTimeOut);
            }
        }, 10L, TimeUnit.MILLISECONDS);
    }

    private void st(List<ThreadPoolExecutor> list, String str) {
        if (list == null || list.size() == 0 || this.k == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        for (ThreadPoolExecutor threadPoolExecutor : list) {
            if (threadPoolExecutor != null) {
                ThreadFactory threadFactory = threadPoolExecutor.getThreadFactory();
                if (threadFactory instanceof m) {
                    hashMap.put(((m) threadFactory).st + BundleUtil.UNDERLINE_TAG + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else if (threadFactory instanceof com.byazt.pm.k) {
                    hashMap.put(((com.byazt.pm.k) threadFactory).st() + BundleUtil.UNDERLINE_TAG + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                } else {
                    hashMap.put(threadFactory.getClass().getName() + BundleUtil.UNDERLINE_TAG + threadPoolExecutor.hashCode(), Integer.valueOf(threadPoolExecutor.getPoolSize()));
                }
            }
        }
        HashMap hashMap2 = new HashMap();
        ThreadGroup ix2 = eb.ix();
        int activeCount = ix2.activeCount();
        Thread[] threadArr = new Thread[activeCount + (activeCount / 2)];
        int enumerate = ix2.enumerate(threadArr);
        for (int i = 0; i < enumerate; i++) {
            Thread thread = threadArr[i];
            Thread.State state = thread.getState();
            if (state == Thread.State.BLOCKED || state == Thread.State.WAITING || state == Thread.State.TIMED_WAITING) {
                String replaceAll = thread.getName().replaceAll("[0-9]", "");
                Integer num = (Integer) hashMap2.get(replaceAll);
                hashMap2.put(replaceAll, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
    }

    public void st(String str) {
        List<ThreadPoolExecutor> st2 = st(null, false, true);
        if (st2 == null || st2.size() == 0) {
            return;
        }
        st(st2, str);
        st2.size();
        ThreadPoolExecutor threadPoolExecutor = st2.get(0);
        if (threadPoolExecutor != null) {
            st(threadPoolExecutor);
        }
        st();
    }
}
