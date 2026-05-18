package com.byazt.bgu;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public int ix;
    public String l;
    public int st;

    public mi(int i) {
        this(i, 0, null);
    }

    public int getType() {
        return this.st;
    }

    public String ix() {
        return this.l;
    }

    public int st() {
        return this.ix;
    }

    public mi(int i, int i2) {
        this(i, i2, null);
    }

    public mi(int i, String str) {
        this(i, 0, str);
    }

    public mi(int i, int i2, String str) {
        this.st = i;
        this.ix = i2;
        this.l = str;
    }
}
