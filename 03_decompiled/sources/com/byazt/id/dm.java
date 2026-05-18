package com.byazt.id;

import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

@com.byazt.od.st(st = {0, 1, 116, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm<V> extends FutureTask<V> implements Comparable<dm<V>> {
    public int ix;
    public int st;

    public dm(Callable<V> callable, int i, int i2) {
        super(callable);
        this.st = i == -1 ? 5 : i;
        this.ix = i2;
    }

    @Override // java.lang.Comparable
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compareTo(dm dmVar) {
        if (st() < dmVar.st()) {
            return 1;
        }
        return st() > dmVar.st() ? -1 : 0;
    }

    public int st() {
        return this.st;
    }
}
