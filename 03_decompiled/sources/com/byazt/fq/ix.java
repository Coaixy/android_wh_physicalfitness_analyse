package com.byazt.fq;

import com.byazt.hd.e;
import com.byazt.hv.jf;
import com.byazt.tmb.dm;
import com.byazt.ve.re;

@com.byazt.od.st(st = {0, 1, 268, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public re.st eb;
    public int k;
    public dm.k re;
    public int st = 0;
    public long ix = 0;
    public int l = -1;

    public boolean ix() {
        dm.k kVar;
        if (this.ix <= 0 || this.st != 3) {
            return false;
        }
        re.st stVar = this.eb;
        ix((stVar == null || (kVar = this.re) == null) ? -1 : stVar.st(kVar.eb(), this.re));
        this.l = 2;
        return true;
    }

    public int st(int i) {
        int l;
        double d;
        this.k = i;
        int dm = jf.ix().dm(i);
        if (dm > 0 && dm <= 3) {
            dm.l st = com.byazt.tmb.dm.st();
            int lg = st == null ? 0 : st.lg();
            dm.k v = st == null ? null : st.v();
            this.re = v;
            if (v != null && lg == 5) {
                if (v.ix() > 0) {
                    try {
                        d = Double.parseDouble(com.byazt.ad.st.st().st("DeviceRate", "bytebench_value"));
                    } catch (Exception unused) {
                        d = 0.0d;
                    }
                    if (d > 0.0d && d < this.re.ix()) {
                        this.st = 1;
                        return 1;
                    }
                }
                if (this.re.l() > 0 && ((l = e.l(jf.getContext())) == 2 ? (this.re.l() & 1) != 0 : !(l == 3 ? (this.re.l() & 2) == 0 : l == 4 ? (this.re.l() & 16) == 0 : l == 5 ? (this.re.l() & 4) == 0 : l != 6 || (this.re.l() & 8) == 0))) {
                    this.st = 2;
                    return 1;
                }
                this.eb = com.byazt.ve.re.st(String.valueOf(i), this.re);
                if (this.re.k() > 0) {
                    this.st = 3;
                    int st2 = this.eb.st(this.re.k(), this.re);
                    if (st2 > 0) {
                        this.ix = System.currentTimeMillis() - (st2 * 60000);
                        return 1;
                    }
                    if (st2 == 0) {
                        return 1;
                    }
                }
                this.st = 4;
                ix(this.eb.st(this.re.eb(), this.re));
                return 2;
            }
        }
        return dm;
    }

    private void ix(int i) {
        if (i > 0) {
            this.ix = System.currentTimeMillis() - (i * 60000);
        } else if (i == 0) {
            this.ix = 0L;
        } else {
            this.ix = System.currentTimeMillis();
        }
    }

    public boolean st() {
        return this.st == 4;
    }
}
