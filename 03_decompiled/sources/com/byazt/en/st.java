package com.byazt.en;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 572, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st implements ThreadFactory {
    public final AtomicInteger ix = new AtomicInteger(1);
    public final ThreadGroup st;

    public st(String str) {
        this.st = new ThreadGroup("tt_img_".concat(String.valueOf(str)));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        com.byazt.yo.l lVar = new com.byazt.yo.l(this.st, runnable, "tt_img_" + this.ix.getAndIncrement());
        if (lVar.isDaemon()) {
            lVar.setDaemon(false);
        }
        return lVar;
    }
}
