package com.byazt.zk;

import com.byazt.tmb.a;
import com.byazt.xo.dm;
import com.byazt.xo.mi;

@com.byazt.od.st(st = {0, 1, 775, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public com.byazt.xo.ix ix;
    public l<dm, mi> l;
    public com.byazt.rg.st st;

    public re(com.byazt.xo.ix ixVar, l<dm, mi> lVar) {
        if (ixVar == null || lVar == null) {
            return;
        }
        this.ix = ixVar;
        this.l = lVar;
        if (ixVar.m() == 1) {
            this.st = new com.byazt.qb.ix();
        } else {
            this.st = new com.byazt.qb.k();
        }
    }

    public void ix() {
        com.byazt.xo.ix ixVar = this.ix;
        if (ixVar == null || this.l == null) {
            return;
        }
        com.byazt.rg.st stVar = this.st;
        if (stVar instanceof com.byazt.qb.ix) {
            stVar.st(ixVar, new l<dm, mi>() { // from class: com.byazt.zk.re.1
                @Override // com.byazt.zk.l
                public void ix(dm dmVar) {
                    if (dmVar != null) {
                        dmVar.eb(true);
                    }
                    re.this.l.ix(dmVar);
                    com.byazt.fq.dm.st(re.this.ix.v());
                }

                @Override // com.byazt.zk.l
                /* renamed from: st, reason: merged with bridge method [inline-methods] */
                public void l(dm dmVar) {
                    if (dmVar != null) {
                        dmVar.eb(false);
                    }
                    re.this.l.l(dmVar);
                }

                @Override // com.byazt.zk.l
                public void st(mi miVar) {
                    re.this.l.st(miVar);
                }
            });
        } else {
            stVar.st(ixVar, new l<dm, mi>() { // from class: com.byazt.zk.re.2
                @Override // com.byazt.zk.l
                public void ix(dm dmVar) {
                    if (dmVar != null) {
                        dmVar.eb(true);
                    }
                    re.this.l.ix(dmVar);
                }

                @Override // com.byazt.zk.l
                /* renamed from: st, reason: merged with bridge method [inline-methods] */
                public void l(dm dmVar) {
                    if (dmVar != null) {
                        dmVar.eb(false);
                    }
                    re.this.l.l(dmVar);
                }

                @Override // com.byazt.zk.l
                public void st(mi miVar) {
                    if (re.this.ix.sl() && re.this.ix.ix() != null) {
                        a.st(re.this.ix.ix(), 1);
                    }
                    new com.byazt.qb.ix().st(re.this.ix, re.this.l);
                }
            });
        }
    }

    public boolean st() {
        return this.st instanceof com.byazt.qb.k;
    }
}
