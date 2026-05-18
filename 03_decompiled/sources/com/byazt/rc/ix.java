package com.byazt.rc;

import androidx.annotation.Nullable;

@com.byazt.od.st(st = {0, 1, 1425, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public int eb;
    public String ix;
    public String k;
    public String l;
    public String re;
    public String st;

    public int eb() {
        return this.eb;
    }

    @Nullable
    public String ix() {
        return this.st;
    }

    @Nullable
    public String k() {
        return this.l;
    }

    @Nullable
    public String l() {
        return this.ix;
    }

    @Nullable
    public String re() {
        return this.re;
    }

    @Nullable
    public String st() {
        return this.k;
    }

    public String toString() {
        return "{mediationRit='" + this.st + "', adnName='" + this.ix + "', customAdnName='" + this.l + "', adType='" + this.k + "', errCode=" + this.eb + ", errMsg=" + this.re + '}';
    }

    public ix eb(String str) {
        this.re = str;
        return this;
    }

    public ix ix(String str) {
        this.st = str;
        return this;
    }

    public ix k(String str) {
        this.l = str;
        return this;
    }

    public ix l(String str) {
        this.ix = str;
        return this;
    }

    public ix st(String str) {
        this.k = str;
        return this;
    }

    public ix st(int i) {
        this.eb = i;
        return this;
    }
}
