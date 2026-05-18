package com.byazt.np;

import com.alipay.sdk.util.f;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1457, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements Comparable<eb> {
    public double ix;
    public int k;
    public int l;
    public String st;

    public eb(String str, double d, int i, int i2) {
        this.st = str;
        this.ix = d;
        this.l = i;
        this.k = i2;
    }

    public double ix() {
        return this.ix;
    }

    public int k() {
        return this.k;
    }

    public int l() {
        return this.l;
    }

    public String st() {
        return this.st;
    }

    public String toString() {
        return "{mCsjRitId:" + this.st + ",mEcpm:" + this.ix + ",mLoadSort:" + this.l + ",mShowSort:" + this.k + f.d;
    }

    @Override // java.lang.Comparable
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compareTo(eb ebVar) {
        if (ebVar == null) {
            return 1;
        }
        if (this.ix > ebVar.ix()) {
            return -1;
        }
        if (this.ix < ebVar.ix() || this.l > ebVar.l()) {
            return 1;
        }
        if (this.l < ebVar.l()) {
            return -1;
        }
        if (this.k > ebVar.k()) {
            return 1;
        }
        return this.k < ebVar.k() ? -1 : 0;
    }
}
