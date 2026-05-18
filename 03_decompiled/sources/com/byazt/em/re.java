package com.byazt.em;

@com.byazt.od.st(st = {0, 1, 1321, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class re {
    public boolean eb;
    public int ix;
    public boolean k;
    public int l;
    public re mi;
    public re re;
    public final byte[] st;

    public re() {
        this.st = new byte[8192];
        this.eb = true;
        this.k = false;
    }

    public final re ix() {
        re reVar = this.re;
        re reVar2 = reVar != this ? reVar : null;
        re reVar3 = this.mi;
        if (reVar3 != null) {
            reVar3.re = reVar;
        }
        re reVar4 = this.re;
        if (reVar4 != null) {
            reVar4.mi = reVar3;
        }
        this.re = null;
        this.mi = null;
        return reVar2;
    }

    public final re st() {
        this.k = true;
        return new re(this.st, this.ix, this.l, true, false);
    }

    public final re st(re reVar) {
        reVar.mi = this;
        reVar.re = this.re;
        this.re.mi = reVar;
        this.re = reVar;
        return reVar;
    }

    public re(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.st = bArr;
        this.ix = i;
        this.l = i2;
        this.k = z;
        this.eb = z2;
    }
}
