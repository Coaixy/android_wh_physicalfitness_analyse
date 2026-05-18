package com.byazt.zrc;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 52, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements ThreadFactory {
    public final AtomicInteger ix;
    public final boolean l;
    public final String st;

    public st(String str) {
        this(str, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        com.byazt.yo.l lVar = new com.byazt.yo.l(runnable, this.st + "-" + this.ix.incrementAndGet());
        if (!this.l) {
            if (lVar.isDaemon()) {
                lVar.setDaemon(false);
            }
            if (lVar.getPriority() != 5) {
                lVar.setPriority(5);
            }
        }
        return lVar;
    }

    public st(String str, boolean z) {
        this.ix = new AtomicInteger();
        this.st = str;
        this.l = z;
    }
}
