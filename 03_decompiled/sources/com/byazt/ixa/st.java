package com.byazt.ixa;

import com.byazt.hv.dm;

@com.byazt.od.st(st = {0, 1, 684, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public Boolean st = null;
    public Boolean ix = null;
    public Boolean l = null;

    public boolean ix() {
        if (this.ix == null) {
            com.byazt.cy.k f = dm.iy().f();
            this.ix = Boolean.valueOf(f == null || f.k());
        }
        return this.ix.booleanValue();
    }

    public boolean l() {
        if (this.l == null) {
            com.byazt.cy.k f = dm.iy().f();
            this.l = Boolean.valueOf(f == null || f.st());
        }
        return this.l.booleanValue();
    }

    public boolean st() {
        if (this.st == null) {
            com.byazt.cy.k f = dm.iy().f();
            this.st = Boolean.valueOf(f == null || f.l());
        }
        return this.st.booleanValue();
    }
}
