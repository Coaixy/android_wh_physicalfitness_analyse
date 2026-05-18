package com.byazt.aji;

import android.content.Context;
import android.view.View;
import com.byazt.iv.tp;
import com.byazt.tmb.lg;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends com.byazt.rv.ix {
    public int ax;
    public com.byazt.tmb.x m;
    public int sl;
    public int t;
    public boolean v;

    public re(Context context, zw zwVar, String str, int i) {
        super(context, zwVar, str, i);
        this.sl = 0;
        this.t = -1;
        this.ax = -1;
        this.v = true;
    }

    @Override // com.byazt.rv.k
    public void eb(int i) {
        this.sl = i;
    }

    @Override // com.byazt.rv.k
    public void k() {
        this.ax = 1;
        this.v = false;
    }

    @Override // com.byazt.rv.k
    public void l() {
        this.t = 1;
        this.v = false;
    }

    @Override // com.byazt.rv.ix, com.byazt.rv.k
    public void st(View view, com.byazt.tmb.m mVar) {
        com.byazt.cbt.st stVar = (com.byazt.cbt.st) st(com.byazt.cbt.st.class);
        stVar.st(st(stVar.l(), mVar == null ? (byte) 0 : mVar.ix()));
        super.st(view, mVar);
    }

    private com.byazt.tmb.lg st(String str, byte b) {
        int i;
        int i2;
        int i3;
        char c;
        int i4;
        int i5;
        View m = this.mi.m();
        int[] st = tp.st(m);
        if (st == null || st.length != 2) {
            i = 0;
            i2 = 0;
        } else {
            i = st[0];
            i2 = st[1];
            if (this.sl == 0 && this.v) {
                this.mi.st((tp.l(this.re, r8.iy()) + i) - 0.5f);
                this.mi.ix((tp.l(this.re, r8.f()) + i2) - 0.5f);
                this.mi.l((tp.l(this.re, r8.q()) + i) - 0.5f);
                this.mi.k((tp.l(this.re, r8.g()) + i2) - 0.5f);
            }
        }
        float re = tp.re(this.re);
        int dm = tp.dm(this.re);
        float mi = tp.mi(this.re);
        int[] iArr = {-1, -1};
        int[] iArr2 = new int[2];
        iArr2[0] = -1;
        iArr2[1] = -1;
        com.byazt.tmb.x xVar = this.m;
        if (xVar == null || !this.v) {
            i3 = 1;
        } else {
            this.mi.st(xVar.eb);
            int i6 = i;
            this.mi.ix(this.m.re);
            if (this.sl == 0) {
                iArr[0] = tp.l(this.re, this.m.mi) + i6;
                iArr[1] = tp.l(this.re, this.m.dm) + i2;
                i5 = tp.l(this.re, this.m.lg);
                i4 = tp.l(this.re, this.m.m);
                c = 0;
                i3 = 1;
            } else {
                com.byazt.tmb.x xVar2 = this.m;
                c = 0;
                iArr[0] = xVar2.mi;
                i3 = 1;
                iArr[1] = xVar2.dm;
                int i7 = xVar2.lg;
                i4 = xVar2.m;
                i5 = i7;
            }
            iArr2[c] = i5;
            iArr2[i3] = i4;
            View lg = this.mi.lg();
            if (i5 == 0 && i4 == 0 && lg != null) {
                iArr = tp.st(lg);
                iArr2 = tp.l(lg);
            }
        }
        this.sl = 0;
        return new lg.st().re(this.mi.iy()).eb(this.mi.f()).k(this.mi.q()).l(this.mi.g()).ix(this.mi.ek()).st(this.mi.e()).ix(st).st(iArr).l(tp.l(m)).k(iArr2).l(this.mi.eb()).k(this.mi.re()).eb(this.mi.mi()).ix(com.byazt.hv.dm.iy().l() ? i3 : 2).st(this.mi.t()).st(str).st(re).st(dm).re(this.t).mi(this.ax).ix(mi).ix(b).st(this.mi.l()).st();
    }

    @Override // com.byazt.rv.k
    public void st(com.byazt.tmb.x xVar) {
        this.m = xVar;
    }
}
