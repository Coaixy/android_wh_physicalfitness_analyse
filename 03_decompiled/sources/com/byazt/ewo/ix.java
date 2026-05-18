package com.byazt.ewo;

import com.byazt.tmb.g;

@com.byazt.od.st(st = {0, 1, 2012, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends st {
    public boolean re = false;
    public int mi = 0;
    public int dm = -1;

    private boolean eb() {
        int k = k();
        this.k = k;
        return k != -1;
    }

    public void l(boolean z) {
        this.re = z;
    }

    public void st(int i) {
        this.mi = i;
    }

    @Override // com.byazt.ewo.st
    public boolean l() {
        this.k = 1;
        boolean z = re.k;
        int t = g.t(this.ix);
        if (z) {
            t = 0;
            re.k = false;
        }
        if (this.eb) {
            return eb();
        }
        if (this.re) {
            int i = this.mi;
            if (i == 2) {
                return eb();
            }
            if (t == 2 && i == 1) {
                return eb();
            }
        }
        if (t == 0) {
            return eb();
        }
        return true;
    }
}
