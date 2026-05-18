package com.byazt.id;

import com.huawei.hms.framework.common.BundleUtil;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 116, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m implements ThreadFactory {
    public final ThreadGroup ix;
    public final AtomicInteger k;
    public int l;
    public final String st;

    public m(String str) {
        this(5, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread st = st(this.ix, runnable, this.st + BundleUtil.UNDERLINE_TAG + this.k.getAndIncrement());
        if (st.isDaemon()) {
            st.setDaemon(false);
        }
        int i = this.l;
        if (i > 10) {
            this.l = 10;
        } else if (i <= 0) {
            this.l = 1;
        }
        st.setPriority(this.l);
        return st;
    }

    public Thread st(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new com.byazt.yo.l(threadGroup, runnable, str);
    }

    public m(int i, String str) {
        this.k = new AtomicInteger(1);
        this.l = i;
        this.ix = new ThreadGroup("csj_g_" + str);
        StringBuilder sb = new StringBuilder("csj_");
        sb.append(v.ix.re() ? "p" : "");
        sb.append(str);
        this.st = sb.toString();
    }
}
