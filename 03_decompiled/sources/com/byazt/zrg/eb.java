package com.byazt.zrg;

import android.view.View;
import com.byazt.hv.jf;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.tmb.ez;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends st {
    public eb(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
    }

    public static int ix(zw zwVar) {
        return 3;
    }

    @Override // com.byazt.zrg.ix
    public void aa() {
        super.aa();
        if (o()) {
            int dw = dw();
            int c = c();
            if (!jf.ix().ci() && !px() && s.l(this.ix, mi()) && dw > ez.mi(this.ix)) {
                this.st.au();
            }
            this.st.l(0);
            if (dm(false)) {
                if (this.g.vr()) {
                    return;
                }
                if (c > tp() || this.ek) {
                    com.byazt.pv.k.st = 0;
                    this.st.rt();
                    if (this.m == null || p() != 7) {
                        return;
                    }
                    this.m.st("0", c, 0, false);
                    return;
                }
                int re = re(true);
                int re2 = re(false);
                com.byazt.pv.k.st = re;
                this.st.rt();
                ix(re);
                if (this.m == null || p() != 7) {
                    return;
                }
                this.m.st(String.valueOf(re2), c, 0, false);
                return;
            }
            if (c > tp() || this.ek) {
                this.st.jz();
                com.byazt.pv.k.st = 0;
                com.byazt.hb.eb ebVar = this.f;
                boolean z = this.ax;
                ebVar.st(z, z ? "领取成功" : "", null, true, true);
                if (this.m == null || p() != 7) {
                    return;
                }
                this.m.st("0", c, 0, false);
                return;
            }
            int re3 = re(true);
            int re4 = re(false);
            com.byazt.pv.k.st = re3;
            boolean z2 = c > this.z.l() || this.st.b();
            com.byazt.hb.eb ebVar2 = this.f;
            boolean z3 = this.ax;
            StringBuilder sb = new StringBuilder();
            sb.append(re4);
            sb.append("s");
            sb.append(this.ax ? "后可领取奖励" : "");
            ebVar2.st(z3, sb.toString(), null, z2, z2);
            ix(re3);
            if (this.m == null || p() != 7) {
                return;
            }
            this.m.st(String.valueOf(re4), c, 0, false);
        }
    }

    @Override // com.byazt.zrg.st
    public int ab() {
        return ix(this.ix);
    }

    @Override // com.byazt.zrg.ix
    public boolean d() {
        return this.ax;
    }

    @Override // com.byazt.zrg.ix
    public boolean dm(boolean z) {
        if (jf.ix().ci()) {
            return false;
        }
        return (z || !s.iy(this.ix)) && !px() && o();
    }

    @Override // com.byazt.zrg.ix
    public boolean ds() {
        return true;
    }

    @Override // com.byazt.zrg.st
    public View lg() {
        if (this.k != 100.0f) {
            return nh();
        }
        if (this.l == 2) {
            int lx = this.ix.lx();
            return lx != 3 ? lx != 33 ? com.byazt.jm.eb.q(this.st) : com.byazt.jm.eb.f(this.st) : com.byazt.jm.eb.iy(this.st);
        }
        int lx2 = this.ix.lx();
        return lx2 != 3 ? lx2 != 33 ? com.byazt.jm.eb.i(this.st) : com.byazt.jm.eb.jf(this.st) : com.byazt.jm.eb.g(this.st);
    }

    @Override // com.byazt.zrg.ix
    public void n() {
        this.lg.eb(8);
        this.lg.re(8);
        this.f.eb(px());
        this.f.ix(this.ix.ye());
        this.st.rt();
    }

    @Override // com.byazt.zrg.ix
    public boolean o() {
        if (!s.l(this.ix, mi())) {
            return false;
        }
        if (s.iy(this.ix)) {
            return true;
        }
        return (jf.ix().ci() || px()) ? false : true;
    }

    @Override // com.byazt.zrg.ix
    public boolean px() {
        if (!jf.ix().ci()) {
            return s.l(this.ix, mi()) && ez.sl(this.ix);
        }
        if (this.ix.po() != 100.0f) {
            return zw.ix(this.ix) || com.byazt.nf.v.st(this.ix);
        }
        if (this.m.re()) {
            return this.m.v();
        }
        return true;
    }

    @Override // com.byazt.zrg.ix
    public boolean s() {
        return false;
    }

    @Override // com.byazt.zrg.ix
    public boolean sp() {
        return false;
    }

    @Override // com.byazt.zrg.st
    public com.byazt.xb.ix st(boolean z) {
        if (this.k != 100.0f) {
            this.lg = new com.byazt.xb.mi(this.st, this.ix, z);
        } else {
            this.lg = new com.byazt.xb.re(this.st, this.ix, z);
        }
        return this.lg;
    }

    @Override // com.byazt.zrg.st
    public int tp() {
        return dm(false) ? (int) Math.min(s.st() / 1000, (int) ez.mi(this.ix)) : s.iy(this.ix) ? super.tp() : (int) ez.mi(this.ix);
    }

    public static boolean st(zw zwVar) {
        return (zwVar == null || zw.ix(zwVar)) ? false : true;
    }
}
