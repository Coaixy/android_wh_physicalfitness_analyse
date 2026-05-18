package com.byazt.pk;

@com.byazt.od.st(st = {0, 1, 166, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public String ix;
    public String k;
    public long l;
    public String st;

    public st(String str, String str2, long j) {
        this(str, str2, j, null);
    }

    public String ix() {
        return this.k;
    }

    public long st() {
        return this.l;
    }

    public String toString() {
        return "AdnLoadFailShowBean{slotId='" + this.st + "', adnName='" + this.ix + "', effectiveTime=" + this.l + '}';
    }

    public st(String str, String str2, long j, String str3) {
        this.st = str2;
        this.ix = str;
        this.l = j;
        this.k = str3;
    }
}
