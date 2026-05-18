package com.byazt.leu;

@com.byazt.od.st(st = {0, 1, 577, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends BaseException {
    public final long ix;
    public final long st;

    public k(long j, long j2) {
        super(1006, String.format("space is not enough required space is : %s but available space is :%s", String.valueOf(j2), String.valueOf(j)));
        this.st = j;
        this.ix = j2;
    }

    public long ix() {
        return this.ix;
    }

    public long st() {
        return this.st;
    }
}
