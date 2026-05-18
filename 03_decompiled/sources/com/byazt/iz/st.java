package com.byazt.iz;

import androidx.annotation.Nullable;

@com.byazt.od.st(st = {0, 1, 1384, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public String ix;
    public int st;

    public st(int i, String str) {
        this.st = i;
        this.ix = str;
    }

    @Nullable
    public String ix() {
        return this.ix;
    }

    public int st() {
        return this.st;
    }

    public String toString() {
        return "GMCustomAdError{mCode=" + this.st + ", mMessage='" + this.ix + "'}";
    }
}
