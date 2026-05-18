package com.byazt.el;

import com.byazt.el.ix;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 1687, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static final PriorityBlockingQueue<Runnable> eb;
    public static final int ix;
    public static final PriorityBlockingQueue<Runnable> k;
    public static final int l;
    public static final int st;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        st = availableProcessors;
        ix = (availableProcessors / 2) + 1 < 4 ? 4 : (availableProcessors / 2) + 1;
        l = (availableProcessors / 2) + 1 >= 4 ? (availableProcessors / 2) + 1 : 4;
        k = new PriorityBlockingQueue<>();
        eb = new PriorityBlockingQueue<>();
    }

    public static ThreadPoolExecutor ix() {
        int i = l;
        return new com.byazt.yo.k(i, i, 1L, TimeUnit.SECONDS, eb, new k(ix.st.NORMAL, "tt-default-thread-"));
    }

    public static ScheduledExecutorService l() {
        return com.byazt.id.l.l(new k(ix.st.LOW, "tt-delay-thread-"));
    }

    public static ThreadPoolExecutor st() {
        int i = ix;
        return new com.byazt.yo.k(i, i, 1L, TimeUnit.SECONDS, k, new k(ix.st.NORMAL, "tt-api-thread-"));
    }
}
