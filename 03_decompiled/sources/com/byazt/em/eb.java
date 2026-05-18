package com.byazt.em;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1321, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class eb implements Runnable {
    public final String ix;

    public eb(String str, Object... objArr) {
        this.ix = m.st(str, objArr);
    }

    public abstract void ix();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("csj_" + this.ix);
        try {
            ix();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
