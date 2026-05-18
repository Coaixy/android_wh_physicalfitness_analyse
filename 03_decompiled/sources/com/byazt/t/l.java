package com.byazt.t;

import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.id.lg;
import com.byazt.t.ix;
import com.byazt.t.re;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 71, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static volatile l eb;
    public volatile com.byazt.v.ix dm;
    public final SparseArray<Map<String, com.byazt.t.ix>> ix;
    public final ExecutorService k;
    public final ix<Runnable> l;
    public final HashSet<st> lg;
    public final ix.InterfaceC0279ix m;
    public volatile com.byazt.v.l mi;
    public volatile com.byazt.f.l re;
    public volatile boolean sl;
    public volatile int st = 163840;
    public volatile String v;

    @com.byazt.od.st(st = {0, 1, 71, 877})
    public static final class ix<T> extends LinkedBlockingDeque<T> {
        public ThreadPoolExecutor st;

        private ix() {
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public boolean offer(T t) {
            synchronized (this) {
                try {
                    int poolSize = this.st.getPoolSize();
                    int activeCount = this.st.getActiveCount();
                    int maximumPoolSize = this.st.getMaximumPoolSize();
                    if (activeCount < poolSize || poolSize >= maximumPoolSize) {
                        return offerFirst(t);
                    }
                    if (k.eb) {
                        ax.st("TAG_PROXY_TT", "create new preloader thread");
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void st(ThreadPoolExecutor threadPoolExecutor) {
            synchronized (this) {
                try {
                    if (this.st != null) {
                        throw new IllegalStateException("You can only call setExecutor() once!");
                    }
                    if (threadPoolExecutor == null) {
                        throw new NullPointerException("executor argument can't be null!");
                    }
                    this.st = threadPoolExecutor;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 71, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static final class st {
        public final Map<String, String> eb;
        public final boolean ix;
        public final String k;
        public final int l;
        public final String[] re;
        public final boolean st;

        public st(boolean z, boolean z2, int i, String str, Map<String, String> map, String[] strArr) {
            this.st = z;
            this.ix = z2;
            this.l = i;
            this.k = str;
            this.eb = map;
            this.re = strArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || st.class != obj.getClass()) {
                return false;
            }
            st stVar = (st) obj;
            if (this.st == stVar.st && this.ix == stVar.ix && this.l == stVar.l) {
                return this.k.equals(stVar.k);
            }
            return false;
        }

        public int hashCode() {
            return ((((((this.st ? 1 : 0) * 31) + (this.ix ? 1 : 0)) * 31) + this.l) * 31) + this.k.hashCode();
        }
    }

    private l() {
        SparseArray<Map<String, com.byazt.t.ix>> sparseArray = new SparseArray<>(2);
        this.ix = sparseArray;
        this.lg = new HashSet<>();
        this.m = new ix.InterfaceC0279ix() { // from class: com.byazt.t.l.1
            @Override // com.byazt.t.ix.InterfaceC0279ix
            public void st(com.byazt.t.ix ixVar) {
                int eb2 = ixVar.eb();
                synchronized (l.this.ix) {
                    try {
                        Map map = (Map) l.this.ix.get(eb2);
                        if (map != null) {
                            map.remove(ixVar.dm);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                boolean z = k.eb;
            }
        };
        ix<Runnable> ixVar = new ix<>();
        this.l = ixVar;
        ExecutorService st2 = st(ixVar);
        this.k = st2;
        ixVar.st((ThreadPoolExecutor) st2);
        sparseArray.put(0, new HashMap());
        sparseArray.put(1, new HashMap());
    }

    public void ix() {
        com.byazt.s.st.st(new lg("cancelAll") { // from class: com.byazt.t.l.3
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<com.byazt.t.ix> arrayList = new ArrayList();
                synchronized (l.this.ix) {
                    try {
                        int size = l.this.ix.size();
                        for (int i = 0; i < size; i++) {
                            Map map = (Map) l.this.ix.get(l.this.ix.keyAt(i));
                            if (map != null) {
                                arrayList.addAll(map.values());
                                map.clear();
                            }
                        }
                        l.this.l.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                for (com.byazt.t.ix ixVar : arrayList) {
                    ixVar.st();
                    if (k.eb) {
                        ax.ix("TAG_PROXY_Preloader", "PreloadTask: " + ixVar + ", canceled!!!");
                    }
                }
            }
        });
    }

    public void st(com.byazt.v.l lVar) {
        this.mi = lVar;
    }

    public void st(com.byazt.f.l lVar) {
        this.re = lVar;
    }

    public void st(int i) {
        if (i > 0) {
            this.st = i;
        }
        if (k.eb) {
            ax.st("TAG_PROXY_Preloader", "MaxPreloadSize: ".concat(String.valueOf(i)));
        }
    }

    public static l st() {
        if (eb == null) {
            synchronized (l.class) {
                try {
                    if (eb == null) {
                        eb = new l();
                    }
                } finally {
                }
            }
        }
        return eb;
    }

    public void st(boolean z, boolean z2, int i, String str, String... strArr) {
        st(z, z2, i, str, null, strArr);
    }

    public void st(boolean z, boolean z2, int i, String str, Map<String, String> map, String... strArr) {
        SparseArray<Map<String, com.byazt.t.ix>> sparseArray;
        ArrayList arrayList;
        boolean z3 = k.eb;
        com.byazt.v.st stVar = z ? this.dm : this.mi;
        com.byazt.f.l lVar = this.re;
        if (stVar == null || lVar == null) {
            if (z3) {
                ax.k("TAG_PROXY_Preloader", "cache or videoProxyDB null in Preloader!!!");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            return;
        }
        int i2 = i <= 0 ? this.st : i;
        String st2 = z2 ? str : com.byazt.k.ix.st(str);
        File k = stVar.k(st2);
        if (k != null && k.length() >= i2) {
            if (z3) {
                ax.st("TAG_PROXY_Preloader", "no need preload, file size: " + k.length() + ", need preload size: " + i2);
                return;
            }
            return;
        }
        SparseArray<Map<String, com.byazt.t.ix>> sparseArray2 = this.ix;
        synchronized (sparseArray2) {
            try {
                Map<String, com.byazt.t.ix> map2 = this.ix.get(z ? 1 : 0);
                if (!map2.containsKey(st2)) {
                    int i3 = i2;
                    sparseArray = sparseArray2;
                    try {
                        st stVar2 = new st(z, z2, i2, str, map, strArr);
                        String str2 = this.v;
                        if (str2 != null) {
                            int i4 = k.l;
                            if (i4 == 3) {
                                synchronized (this.lg) {
                                    this.lg.add(stVar2);
                                }
                                if (z3) {
                                    ax.ix("TAG_PROXY_Preloader", "cancel preload: " + str + ", add to pending queue");
                                }
                                return;
                            }
                            if (i4 == 2) {
                                if (z3) {
                                    ax.ix("TAG_PROXY_Preloader", "cancel preload: ".concat(String.valueOf(str)));
                                }
                                return;
                            } else if (i4 == 1 && this.sl == z && str2.equals(st2)) {
                                if (z3) {
                                    ax.ix("TAG_PROXY_Preloader", "cancel preload: " + str + ", it is playing");
                                }
                                return;
                            }
                        }
                        List<re.ix> st3 = com.byazt.s.st.st(com.byazt.s.st.st(map));
                        if (st3 != null) {
                            arrayList = new ArrayList(st3.size());
                            int size = st3.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                re.ix ixVar = st3.get(i5);
                                if (ixVar != null) {
                                    arrayList.add(new re.ix(ixVar.st, ixVar.ix));
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        com.byazt.t.ix st4 = new ix.st().st(stVar).st(lVar).st(str).ix(st2).st(new dm(com.byazt.s.st.st(strArr))).st((List<re.ix>) arrayList).st(i3).st(this.m).st(stVar2).st();
                        map2.put(st2, st4);
                        this.k.execute(st4);
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                sparseArray = sparseArray2;
            }
        }
    }

    public void st(String str) {
        st(false, false, str);
    }

    public void st(final boolean z, final boolean z2, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.s.st.st(new lg("cancel b b S") { // from class: com.byazt.t.l.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.t.ix ixVar;
                synchronized (l.this.ix) {
                    try {
                        Map map = (Map) l.this.ix.get(com.byazt.f.ix.st(z));
                        if (map != null) {
                            ixVar = (com.byazt.t.ix) map.remove(z2 ? str : com.byazt.k.ix.st(str));
                        } else {
                            ixVar = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (ixVar != null) {
                    ixVar.st();
                }
            }
        });
    }

    private static ExecutorService st(final ix<Runnable> ixVar) {
        int i;
        int st2 = com.byazt.s.st.st();
        if (st2 <= 0) {
            st2 = 1;
        } else if (st2 > 4) {
            i = 4;
            return new com.byazt.yo.k(0, i, 60L, TimeUnit.SECONDS, ixVar, new ThreadFactory() { // from class: com.byazt.t.l.4
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    com.byazt.yo.l lVar = new com.byazt.yo.l(runnable) { // from class: com.byazt.t.l.4.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            try {
                                Process.setThreadPriority(10);
                            } catch (Throwable th) {
                                ax.st(th);
                            }
                            super.run();
                        }
                    };
                    lVar.setName("csj_video_preload_" + lVar.getId());
                    lVar.setDaemon(true);
                    if (k.eb) {
                        ax.st("TAG_PROXY_Preloader", "new preload thead: " + lVar.getName());
                    }
                    return lVar;
                }
            }, new RejectedExecutionHandler() { // from class: com.byazt.t.l.5
                @Override // java.util.concurrent.RejectedExecutionHandler
                public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                    try {
                        ix.this.offerFirst(runnable);
                        if (k.eb) {
                            ax.st("TAG_PROXY_TT", "task rejected in preloader, put first!!!");
                        }
                    } catch (Throwable th) {
                        ax.st(th);
                    }
                }
            });
        }
        i = st2;
        return new com.byazt.yo.k(0, i, 60L, TimeUnit.SECONDS, ixVar, new ThreadFactory() { // from class: com.byazt.t.l.4
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                com.byazt.yo.l lVar = new com.byazt.yo.l(runnable) { // from class: com.byazt.t.l.4.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            Process.setThreadPriority(10);
                        } catch (Throwable th) {
                            ax.st(th);
                        }
                        super.run();
                    }
                };
                lVar.setName("csj_video_preload_" + lVar.getId());
                lVar.setDaemon(true);
                if (k.eb) {
                    ax.st("TAG_PROXY_Preloader", "new preload thead: " + lVar.getName());
                }
                return lVar;
            }
        }, new RejectedExecutionHandler() { // from class: com.byazt.t.l.5
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                try {
                    ix.this.offerFirst(runnable);
                    if (k.eb) {
                        ax.st("TAG_PROXY_TT", "task rejected in preloader, put first!!!");
                    }
                } catch (Throwable th) {
                    ax.st(th);
                }
            }
        });
    }
}
