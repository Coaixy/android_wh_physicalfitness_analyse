package com.byazt.pk;

import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 166, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public int eb;
    public long ix;
    public long k;
    public String l;
    public int st;

    public int eb() {
        return this.eb;
    }

    public long ix() {
        return this.ix;
    }

    public long k() {
        return this.k;
    }

    public String l() {
        return this.l;
    }

    public void st(eb ebVar) {
        this.st = ebVar.st();
        this.ix = ebVar.ix();
        this.l = ebVar.l();
        this.k = ebVar.k();
        this.eb = ebVar.eb();
    }

    public void ix(long j) {
        this.k = j;
    }

    public void ix(int i) {
        this.eb = i;
    }

    public int st() {
        return this.st;
    }

    public void st(int i) {
        this.st = i;
    }

    public void st(long j) {
        this.ix = j;
    }

    public void st(String str) {
        this.l = str;
    }
}
