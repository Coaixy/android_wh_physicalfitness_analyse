package com.byazt.zja;

@com.byazt.od.st(st = {0, 1, 1517, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public float ix;
    public float st;

    public k(float f, float f2) {
        this.st = f;
        this.ix = f2;
    }

    public float ix() {
        return this.ix;
    }

    public float st() {
        return this.st;
    }

    public String toString() {
        return st() + "x" + ix();
    }

    public boolean ix(float f, float f2) {
        return this.st == f && this.ix == f2;
    }

    public void st(float f, float f2) {
        this.st = f;
        this.ix = f2;
    }

    public k() {
        this(1.0f, 1.0f);
    }
}
