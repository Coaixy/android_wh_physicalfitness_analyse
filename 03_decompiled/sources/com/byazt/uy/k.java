package com.byazt.uy;

import com.byazt.hv.dm;
import com.byazt.iv.st;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 1456, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements st.ix {
    public long ix;
    public long l;
    public long st;

    public k() {
        dm.iy().st(this);
    }

    public void eb() {
        this.ix = 0L;
        this.l = 0L;
        this.st = 0L;
    }

    @Override // com.byazt.iv.st.ix
    public void ix() {
        k();
    }

    public void k() {
        if (this.ix == 0) {
            return;
        }
        this.st += System.currentTimeMillis() - this.ix;
        this.ix = 0L;
        this.l = 0L;
    }

    public void l() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.ix;
        if (j != 0) {
            this.st += currentTimeMillis - j;
        }
        this.ix = currentTimeMillis;
    }

    public long st(TimeUnit timeUnit) {
        return timeUnit != null ? timeUnit.convert(this.st, TimeUnit.MILLISECONDS) : this.st;
    }

    @Override // com.byazt.iv.st.ix
    public void st() {
        l();
    }
}
