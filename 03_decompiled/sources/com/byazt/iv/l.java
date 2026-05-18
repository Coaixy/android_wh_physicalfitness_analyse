package com.byazt.iv;

@com.byazt.od.st(st = {0, 1, 111, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements com.byazt.fz.l {
    public final float ix;
    public final long l;
    public final float st;

    public l(float f, float f2, long j) {
        this.st = f;
        this.ix = f2;
        this.l = j;
    }

    @Override // com.byazt.fz.l
    public long getLastTime() {
        return this.l;
    }

    @Override // com.byazt.fz.l
    public float getLatitude() {
        return this.st;
    }

    @Override // com.byazt.fz.l
    public float getLongitude() {
        return this.ix;
    }
}
