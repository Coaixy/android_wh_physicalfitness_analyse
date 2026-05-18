package com.byazt.cl;

import android.view.View;
import com.byazt.gx.m;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 22, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends l {
    public eb(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, com.byazt.hb.ix ixVar, com.byazt.hb.eb ebVar, boolean z) {
        super(tTBaseVideoActivity, zwVar, ixVar, ebVar, z);
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void ix(View view) {
        super.ix(view);
        if (q.k(this.ix)) {
            this.re.vr();
        } else {
            this.re.ut();
        }
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void l(View view) {
        super.l(view);
        this.re.l("playable");
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void re(View view) {
        super.re(view);
        if (m.eb(this.ix) || m.k(this.ix)) {
            this.re.m();
        } else {
            st();
        }
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void st(View view) {
        super.st(view);
        if (st()) {
            return;
        }
        this.re.ja().st();
        if (q.t(this.ix) || m.eb(this.ix) || m.k(this.ix)) {
            this.re.m();
            return;
        }
        com.byazt.ps.m mVar = new com.byazt.ps.m() { // from class: com.byazt.cl.eb.1
            @Override // com.byazt.ps.m
            public void ix() {
                eb.this.re.ax();
                eb.this.re.ix();
            }
        };
        if (st(mVar)) {
            this.mi--;
        } else {
            mVar.ix();
        }
    }
}
