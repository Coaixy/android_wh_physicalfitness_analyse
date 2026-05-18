package com.byazt.uc;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 1298, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t extends com.byazt.uj.sl {
    public int ix;
    public int l;
    public String st;

    public t(String str) {
        this.st = str;
    }

    @Override // com.byazt.uj.sl
    public boolean eb() {
        return !TextUtils.isEmpty(this.st);
    }

    @Override // com.byazt.uj.sl
    public int ix() {
        return this.ix;
    }

    @Override // com.byazt.uj.sl
    public double k() {
        return 0.0d;
    }

    @Override // com.byazt.uj.sl
    public String l() {
        return !TextUtils.isEmpty(this.st) ? this.st : "";
    }

    @Override // com.byazt.uj.sl
    public int st() {
        return this.l;
    }

    public t(String str, int i, int i2) {
        this.st = str;
        this.ix = i;
        this.l = i2;
    }
}
