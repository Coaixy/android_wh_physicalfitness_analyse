package com.byazt.zrg;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.x;
import com.byazt.ps.ix;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v extends st {
    public int ab;
    public com.byazt.zc.mi mp;
    public int wy;

    public v(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
        this.ab = 0;
        this.wy = 0;
        com.byazt.zc.mi miVar = new com.byazt.zc.mi(zwVar);
        this.mp = miVar;
        miVar.st(true);
    }

    public static boolean st(zw zwVar) {
        return zwVar.ab() == 1 && q.st(zwVar);
    }

    @Override // com.byazt.zrg.ix
    public void aa() {
        int c = c();
        int max = Math.max(0, this.ab - c);
        if (!this.g.vr()) {
            int i = this.ab;
            if (c >= i) {
                if (com.byazt.gx.m.l(this.ix)) {
                    com.byazt.hb.eb ebVar = this.f;
                    boolean z = this.ax;
                    ebVar.st(z, z ? "领取成功" : "", null, true, true);
                } else {
                    this.f.st(false, null, null, true, true);
                }
                this.st.sl();
            } else if (this.wy >= i) {
                this.f.st(false, String.valueOf(max), null, false, false);
            } else if (com.byazt.gx.m.l(this.ix)) {
                com.byazt.hb.eb ebVar2 = this.f;
                boolean z2 = this.ax;
                StringBuilder sb = new StringBuilder();
                sb.append(max);
                sb.append("s");
                sb.append(this.ax ? "后可领取奖励" : "");
                ebVar2.st(z2, sb.toString(), null, this.wy <= c, true);
            } else if (com.byazt.gx.m.eb(this.ix) || com.byazt.gx.m.k(this.ix)) {
                if (c >= this.wy) {
                    this.f.st(false, null, null, true, true);
                }
            } else if (c >= this.wy) {
                this.f.st(false, String.valueOf(max), "跳过", false, true);
            } else {
                this.f.st(false, String.valueOf(max), (this.wy - c) + "s后可跳过", false, false);
            }
        }
        this.st.l(0);
        if (com.byazt.gx.m.eb(this.ix)) {
            ((com.byazt.xb.st) this.lg).st(max);
        }
        if (max == 0) {
            com.byazt.xb.ix ixVar = this.lg;
            if (ixVar instanceof com.byazt.xb.st) {
                ((com.byazt.xb.st) ixVar).mi();
            }
        }
    }

    @Override // com.byazt.zrg.st
    public int ab() {
        return ix(this.ix);
    }

    @Override // com.byazt.zrg.st
    public void ax() {
        super.ax();
    }

    @Override // com.byazt.zrg.st
    public void dm() {
        JSONObject l;
        super.dm();
        com.byazt.xj.ix.st().st(this.ix);
        if (com.byazt.gx.m.eb(this.ix) || com.byazt.gx.m.k(this.ix)) {
            com.byazt.ow.st mp = this.ix.mp();
            this.ab = 30;
            if (mp != null && (l = mp.l()) != null) {
                this.ab = l.optInt("reward_time", 30);
            }
        } else {
            this.ab = x.eb(this.ix);
        }
        this.wy = x.re(this.ix);
    }

    @Override // com.byazt.zrg.st
    public void eb(boolean z) {
        super.eb(z);
        if (com.byazt.gx.m.k(this.ix)) {
            ((com.byazt.xb.st) this.lg).ix(z);
        }
    }

    @Override // com.byazt.zrg.st
    public void ek() {
        super.ek();
        com.byazt.xb.ix ixVar = this.lg;
        if ((ixVar instanceof com.byazt.xb.st) && ((com.byazt.xb.st) ixVar).re()) {
            this.mp.k();
        }
        this.lg.m();
    }

    @Override // com.byazt.zrg.st
    public void i() {
        if (com.byazt.gx.m.k(this.ix) && ((com.byazt.xb.st) this.lg).l()) {
            ((com.byazt.xb.st) this.lg).st(false);
        }
    }

    @Override // com.byazt.zrg.st
    public void ix(boolean z) {
        super.ix(z);
        this.mp.l();
        com.byazt.xb.ix ixVar = this.lg;
        if (ixVar instanceof com.byazt.xb.st) {
            ((com.byazt.xb.st) ixVar).lg();
        }
    }

    @Override // com.byazt.zrg.st
    public int j() {
        if ((this.g.vr() && q.st(this.ix)) || this.ab == 0) {
            return 0;
        }
        if (com.byazt.gx.m.eb(this.ix) || com.byazt.gx.m.k(this.ix)) {
            return Math.max(this.ab - c(), 0);
        }
        return Math.max(((int) Math.min((this.ab * this.ix.fk()) / 100.0f, 27.0f)) - c(), 0);
    }

    @Override // com.byazt.zrg.st
    public void l(boolean z) {
        super.l(z);
        com.byazt.xb.ix ixVar = this.lg;
        if (ixVar instanceof com.byazt.xb.st) {
            if (((com.byazt.xb.st) ixVar).re()) {
                this.mp.st(((com.byazt.xb.st) this.lg).eb().get());
            }
            ((com.byazt.xb.st) this.lg).dm();
        }
    }

    @Override // com.byazt.zrg.st
    public View lg() {
        FrameLayout frameLayout = new FrameLayout(this.st);
        frameLayout.setId(2114387959);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // com.byazt.zrg.st
    public int mi(boolean z) {
        if ((this.g.vr() && q.st(this.ix)) || this.ab == 0) {
            return 0;
        }
        return (com.byazt.gx.m.eb(this.ix) || com.byazt.gx.m.k(this.ix)) ? Math.max(this.ab - c(), 0) : Math.max(Math.min(this.ab, 27) - c(), 0);
    }

    @Override // com.byazt.zrg.st
    public boolean mp() {
        if (by() > 0) {
            return false;
        }
        if (!com.byazt.gx.m.eb(this.ix)) {
            return true;
        }
        ((com.byazt.xb.st) this.lg).st(0);
        return true;
    }

    @Override // com.byazt.zrg.ix
    public void n() {
        this.lg.eb(0);
        this.f.st(true);
        if (com.byazt.gx.m.k(this.ix)) {
            this.f.eb(true);
        }
        if (com.byazt.gx.m.eb(this.ix) || com.byazt.gx.m.k(this.ix)) {
            this.f.ix(false);
        } else {
            this.f.ix(this.ix.ye());
        }
        if (!com.byazt.gx.m.l(this.ix)) {
            this.f.eb(false);
            this.f.st(false, null, null, true, true);
            return;
        }
        this.f.l(true);
        this.f.eb(true);
        com.byazt.hb.eb ebVar = this.f;
        boolean z = this.ax;
        StringBuilder sb = new StringBuilder();
        sb.append(by());
        sb.append("s");
        sb.append(this.ax ? "后可领取奖励" : "");
        ebVar.st(z, sb.toString(), null, true, true);
    }

    @Override // com.byazt.zrg.ix
    public boolean px() {
        return false;
    }

    @Override // com.byazt.zrg.st
    public boolean re() {
        return false;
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
        com.byazt.xb.st stVar = new com.byazt.xb.st(this.st, this.ix, z, this.mp, this.f);
        this.lg = stVar;
        return stVar;
    }

    @Override // com.byazt.zrg.st
    public ix.st st(final zw zwVar, final com.byazt.ps.m mVar) {
        this.st.uh();
        this.st.yq();
        com.byazt.ps.dm dmVar = new com.byazt.ps.dm(this.st, zwVar);
        dmVar.st(this.g.jf());
        dmVar.st(yq());
        return dmVar.ix(new com.byazt.ps.m() { // from class: com.byazt.zrg.v.1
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
                if (com.byazt.gx.m.k(zwVar) && ((com.byazt.xb.st) v.this.lg).k()) {
                    return;
                }
                v.this.st.tp();
            }
        });
    }

    public static int ix(zw zwVar) {
        return com.byazt.gx.m.l(zwVar) ? 6 : 7;
    }

    @Override // com.byazt.zrg.st, com.byazt.zrg.ix
    public void l() {
        this.f.st(4);
        this.lg.l(true);
        if (com.byazt.gx.m.eb(this.ix) || com.byazt.gx.m.k(this.ix)) {
            ((com.byazt.xb.st) this.lg).st(Math.max(0, this.ab - c()));
        }
        this.st.ix(true, true);
    }
}
