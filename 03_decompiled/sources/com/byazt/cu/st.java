package com.byazt.cu;

import com.baidu.mobads.sdk.internal.bn;

@com.byazt.od.st(st = {0, 1, 1847, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public int ix;
    public int st;

    public st(int i, int i2, long j) {
        if (i2 < i) {
            throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
        }
        this.st = i;
        this.ix = i2;
    }

    public static st l() {
        return new st(1, 100, bn.e);
    }

    public int ix() {
        return this.ix;
    }

    public int st() {
        return this.st;
    }

    public static st st(int i, int i2) {
        return new st(i, i2, bn.e);
    }

    public static st st(int i, int i2, long j) {
        return new st(i, i2, j);
    }
}
