package com.byazt.jj;

@com.byazt.od.st(st = {0, 1, 1578, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix implements Runnable {
    public final String ix;

    public ix(String str, Object... objArr) {
        this.ix = l.st(str, objArr);
    }

    public abstract void l();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("csj_" + this.ix);
        try {
            l();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
