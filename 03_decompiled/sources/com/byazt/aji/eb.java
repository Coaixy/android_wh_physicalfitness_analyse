package com.byazt.aji;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.iv.tp;
import com.byazt.tmb.lg;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends com.byazt.rv.st {
    public int ax;
    public com.byazt.tmb.x m;
    public int sl;
    public int t;
    public boolean v;

    public eb(Context context, zw zwVar, String str, int i) {
        super(context, zwVar, str, i);
        this.sl = 0;
        this.t = -1;
        this.ax = -1;
        this.v = true;
        if (zwVar == null) {
            return;
        }
        com.byazt.prg.st.st().st(zwVar.hashCode() + zwVar.kr()).put("is_express_ad", Boolean.TRUE);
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

    public com.byazt.tmb.lg st(String str, byte b) {
        int i;
        int i2;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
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
        int[] iArr = {-1, -1};
        int[] iArr2 = new int[2];
        com.byazt.tmb.x xVar = this.m;
        if (xVar != null && this.v) {
            this.mi.st(xVar.eb);
            this.mi.ix(this.m.re);
            if (this.sl == 0) {
                iArr[0] = tp.l(this.re, this.m.mi) + i;
                iArr[1] = tp.l(this.re, this.m.dm) + i2;
                i4 = tp.l(this.re, this.m.lg);
                i3 = tp.l(this.re, this.m.m);
            } else {
                com.byazt.tmb.x xVar2 = this.m;
                iArr[0] = xVar2.mi;
                iArr[1] = xVar2.dm;
                int i5 = xVar2.lg;
                i3 = xVar2.m;
                i4 = i5;
            }
            str3 = TextUtils.isEmpty(str) ? this.m.v : str;
            com.byazt.tmb.x xVar3 = this.m;
            str2 = xVar3.sl;
            str5 = xVar3.t;
            str4 = xVar3.ax;
            iArr2[0] = i4;
            iArr2[1] = i3;
            View lg = this.mi.lg();
            if (i4 == 0 && i3 == 0 && lg != null) {
                iArr = tp.st(lg);
                iArr2 = tp.l(lg);
            }
        } else {
            str2 = "";
            str3 = str;
            str4 = "";
            str5 = str4;
        }
        this.sl = 0;
        return new lg.st().re(this.mi.iy()).eb(this.mi.f()).k(this.mi.q()).l(this.mi.g()).ix(this.mi.ek()).st(this.mi.e()).ix(st).st(iArr).l(tp.l(m)).k(iArr2).l(this.mi.eb()).k(this.mi.re()).eb(this.mi.mi()).ix(com.byazt.hv.dm.iy().l() ? 1 : 2).st(this.mi.t()).st(str3).ix(str5).l(str2).k(str4).st(tp.re(this.re)).st(tp.dm(this.re)).re(this.t).mi(this.ax).ix(tp.mi(this.re)).eb(this.mi.jf()).dm(this.mi.i()).ix(b).st(this.mi.l()).st();
    }

    @Override // com.byazt.rv.k
    public void st(com.byazt.tmb.x xVar) {
        this.m = xVar;
    }
}
