package com.byazt.um;

import com.byazt.mr.g;
import com.byazt.mr.re;

@com.byazt.od.st(st = {0, 1, 43, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements re {
    public boolean ix;
    public g k;
    public boolean l;
    public String st;

    public l(String str, boolean z, boolean z2, g gVar) {
        this.st = str;
        this.ix = z;
        this.l = z2;
        this.k = gVar;
    }

    @Override // com.byazt.mr.re
    public boolean ix() {
        return this.ix;
    }

    @Override // com.byazt.mr.re
    public g k() {
        return this.k;
    }

    @Override // com.byazt.mr.re
    public boolean l() {
        return this.l;
    }

    @Override // com.byazt.mr.re
    public String st() {
        return this.st;
    }
}
