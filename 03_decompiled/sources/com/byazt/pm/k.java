package com.byazt.pm;

import com.byazt.id.m;
import com.byazt.id.v;
import java.util.concurrent.ThreadFactory;

@com.byazt.od.st(st = {0, 1, 688, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements ThreadFactory {
    public final int ix;
    public final ThreadFactory st;

    public k(ThreadFactory threadFactory, int i) {
        if (threadFactory == null) {
            this.st = new m("default");
        } else {
            this.st = threadFactory;
        }
        this.ix = i;
    }

    public boolean ix() {
        return v.ix.ix(this.ix);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = this.st.newThread(runnable);
        return ix() ? new mi(newThread) : newThread;
    }

    public final String st() {
        return this.st.getClass().getName();
    }
}
