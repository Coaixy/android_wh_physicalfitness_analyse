package com.byazt.zrg;

import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.tmb.a;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends st {
    public sl(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
    }

    public static int ix(zw zwVar) {
        return 1;
    }

    public static boolean st(zw zwVar) {
        return true;
    }

    @Override // com.byazt.zrg.ix
    public void aa() {
        if (s.iy(this.ix)) {
            boolean z = !s.l();
            boolean l = s.l();
            this.st.l(0);
            if (c() > tp() || this.ek) {
                com.byazt.pv.k.st = 0;
                com.byazt.hb.eb ebVar = this.f;
                boolean z2 = this.ax;
                ebVar.st(z2, z2 ? "领取成功" : "", z ? "跳过" : "", l, true);
                this.st.jz();
                return;
            }
            int re = re(true);
            int re2 = re(false);
            com.byazt.pv.k.st = re;
            boolean z3 = c() > this.z.l() || this.st.b();
            boolean z4 = z && z3;
            boolean z5 = l && z3;
            com.byazt.hb.eb ebVar2 = this.f;
            boolean z6 = this.ax;
            StringBuilder sb = new StringBuilder();
            sb.append(re2);
            sb.append("s");
            sb.append(this.ax ? "后可领取奖励" : "");
            ebVar2.st(z6, sb.toString(), z4 ? "跳过" : "", z5, z3);
            ix(re);
        }
    }

    @Override // com.byazt.zrg.st
    public int ab() {
        return ix(this.ix);
    }

    @Override // com.byazt.zrg.ix
    public boolean d() {
        if (!this.ax) {
            return false;
        }
        if (a.st(this.ix) == 2 && a.ix(this.ix) == 3) {
            return false;
        }
        return (a.st(this.ix) == 2 && a.ix(this.ix) == 7) ? false : true;
    }

    @Override // com.byazt.zrg.ix
    public boolean ds() {
        return true;
    }

    @Override // com.byazt.zrg.st
    public void e() {
        super.e();
        this.st.rt();
    }

    @Override // com.byazt.zrg.ix
    public void n() {
        this.f.ix(this.ix.ye());
        if (re()) {
            this.lg.eb(8);
            this.lg.re(8);
            this.f.st(false);
        } else {
            this.lg.eb(0);
            this.lg.re(0);
            this.f.eb(true);
        }
        this.st.rt();
    }

    @Override // com.byazt.zrg.ix
    public boolean o() {
        return s.iy(this.ix);
    }

    @Override // com.byazt.zrg.ix
    public boolean px() {
        return !mi() || s.l(this.ix, mi());
    }

    @Override // com.byazt.zrg.ix
    public boolean s() {
        return sp();
    }

    @Override // com.byazt.zrg.ix
    public boolean sp() {
        return true;
    }

    @Override // com.byazt.zrg.ix
    public void tf() {
        com.byazt.aji.re reVar = this.i;
        if (reVar != null) {
            ((com.byazt.sn.st) reVar.st(com.byazt.sn.st.class)).st((Object) this.st);
        }
        com.byazt.aji.eb ebVar = this.p;
        if (ebVar != null) {
            ((com.byazt.sn.st) ebVar.st(com.byazt.sn.st.class)).st((Object) this.st);
        }
    }
}
