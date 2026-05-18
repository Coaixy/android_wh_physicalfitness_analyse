package com.byazt.im;

import java.text.SimpleDateFormat;
import java.util.Date;

@com.byazt.od.st(st = {0, 1, 1552, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public long eb;
    public String ix;
    public String k;
    public String l;
    public String st;

    public void ix(String str) {
        this.ix = str;
    }

    public void k(String str) {
        this.k = str;
    }

    public void l(String str) {
        this.l = str;
    }

    public void st(String str) {
        this.st = str;
    }

    public String toString() {
        return "MediationBehaviorDbData{primeRit='" + this.st + "', adnRit='" + this.ix + "', adnName='" + this.l + "', adAction='" + this.k + "', timeStamp=" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(this.eb)) + '}';
    }

    public String st() {
        return this.k;
    }

    public void st(long j) {
        this.eb = j;
    }
}
