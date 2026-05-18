package com.byazt.zrg;

import android.view.View;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.x;
import com.byazt.ps.ix;
import com.byazt.tmb.b;
import com.byazt.tmb.q;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.byazt.zv.RewardJointEndCardFrameLayout;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends st {
    public int ab;
    public boolean mp;
    public int wy;

    public mi(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
        this.ab = 0;
        this.wy = 0;
        this.mp = false;
    }

    public static boolean st(zw zwVar) {
        return x.l(zwVar);
    }

    @Override // com.byazt.zrg.ix
    public void aa() {
        if (q.t(this.ix)) {
            return;
        }
        int c = c();
        int i = this.ab;
        int i2 = i - c;
        if (c >= i) {
            this.f.st(false, null, null, true, true);
            if (!q.t(this.ix)) {
                this.st.sl();
            }
        } else {
            int i3 = this.wy;
            if (i3 >= i) {
                this.f.st(false, String.valueOf(i2), null, false, false);
            } else if (c >= i3) {
                this.f.st(false, String.valueOf(i2), "跳过", false, true);
            } else {
                this.f.st(false, String.valueOf(i2), (this.wy - c) + "s后可跳过", false, false);
            }
        }
        this.st.l(0);
    }

    @Override // com.byazt.zrg.st
    public int ab() {
        return ix(this.ix);
    }

    @Override // com.byazt.zrg.st
    public void ax() {
        super.ax();
        this.st.yq();
    }

    @Override // com.byazt.zrg.ix
    public boolean d() {
        return q.k(this.ix);
    }

    @Override // com.byazt.zrg.st
    public void dm() {
        super.dm();
        com.byazt.xj.ix.st().st(this.ix);
    }

    @Override // com.byazt.zrg.st
    public void ek() {
        super.ek();
        com.byazt.xj.ix.st().ix(this.ix);
    }

    @Override // com.byazt.zrg.st
    public void ix(boolean z) {
        super.ix(z);
    }

    @Override // com.byazt.zrg.st
    public int j() {
        if (q.t(this.ix) || this.ab == 0) {
            return 0;
        }
        return Math.max(0, ((int) Math.min((this.ab * this.ix.fk()) / 100.0f, 27.0f)) - c());
    }

    @Override // com.byazt.zrg.st, com.byazt.zrg.ix
    public void l() {
        this.f.st(4);
        this.g.ix();
        this.st.f();
        if (q.t(this.ix)) {
            this.f.ix(true);
        }
        this.ab = x.eb(this.ix);
        this.wy = x.re(this.ix);
        if (q.k(this.ix)) {
            this.st.re();
        }
    }

    @Override // com.byazt.zrg.st
    public View lg() {
        return com.byazt.jm.eb.st(this.st);
    }

    @Override // com.byazt.zrg.st
    public View m() {
        if (q.k(this.ix)) {
            this.v = new RewardJointEndCardFrameLayout(this.st, this.ix);
        }
        return super.m();
    }

    @Override // com.byazt.zrg.st
    public int mi(boolean z) {
        int i;
        if (q.t(this.ix) || (i = this.ab) == 0) {
            return 0;
        }
        return Math.max(0, ((int) Math.min(i, 27.0f)) - c());
    }

    @Override // com.byazt.zrg.st
    public boolean mp() {
        if (by() > 0) {
            return false;
        }
        if (!q.k(this.ix) && b.st(this.ix) == 0) {
            return this.g.jf();
        }
        return true;
    }

    @Override // com.byazt.zrg.ix
    public void n() {
        this.f.st(true);
        this.lg.re(8);
        if (q.st(this.ix)) {
            qm();
        } else {
            this.f.eb(true);
            this.f.ix(this.ix.ye());
        }
    }

    @Override // com.byazt.zrg.ix
    public boolean o() {
        return s.iy(this.ix);
    }

    @Override // com.byazt.zrg.ix
    public boolean px() {
        return q.k(this.ix) && zw.ix(this.ix);
    }

    public void qm() {
        int lu = this.ix.lu();
        if (lu == 0) {
            this.lg.eb(0);
            this.f.eb(true);
            this.f.ix(this.ix.ye());
        } else {
            if (lu != 1) {
                if (lu != 3) {
                    return;
                }
                this.f.eb(false);
                this.f.ix(false);
                this.f.st(false, null, null, true, true);
                return;
            }
            this.lg.eb(0);
            this.f.ix(this.ix.ye());
            if (q.k(this.ix)) {
                this.f.eb(zw.ix(this.ix));
            } else {
                this.f.eb(com.byazt.nf.v.st(this.ix));
            }
        }
    }

    @Override // com.byazt.zrg.st
    public boolean re() {
        return false;
    }

    @Override // com.byazt.zrg.ix
    public boolean s() {
        return true;
    }

    @Override // com.byazt.zrg.ix
    public boolean sp() {
        return true;
    }

    public static int ix(zw zwVar) {
        return q.st(zwVar) ? 6 : 0;
    }

    @Override // com.byazt.zrg.st
    public ix.st st(zw zwVar, final com.byazt.ps.m mVar) {
        if (this.jf.eb()) {
            return new ix.st(false, 0, "");
        }
        this.st.uh();
        this.st.yq();
        com.byazt.ps.dm dmVar = new com.byazt.ps.dm(this.st, zwVar);
        dmVar.st(this.g.jf());
        dmVar.st(yq());
        return dmVar.ix(new com.byazt.ps.m() { // from class: com.byazt.zrg.mi.1
            @Override // com.byazt.ps.m
            public void ix() {
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.ix();
                }
            }

            @Override // com.byazt.ps.m
            public void st() {
                com.byazt.ps.m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.st();
                }
                mi.this.st.tp();
            }
        });
    }
}
