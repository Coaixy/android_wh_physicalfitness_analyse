package com.byazt.cl;

import android.view.View;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.ps.m;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 22, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends l {
    public k(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, com.byazt.hb.ix ixVar, com.byazt.hb.eb ebVar, boolean z) {
        super(tTBaseVideoActivity, zwVar, ixVar, ebVar, z);
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void ix(View view) {
        super.ix(view);
        this.re.ut();
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void l(View view) {
        super.l(view);
        this.re.l(this.k.by());
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void re(View view) {
        super.re(view);
        st(view);
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void st(View view) {
        super.st(view);
        if (st()) {
            return;
        }
        this.re.ja().ix();
        if (this.k.yq()) {
            this.re.ix();
        } else if (this.re.an().ja()) {
            ix();
        } else {
            l();
        }
    }

    private void ix() {
        m mVar = new m() { // from class: com.byazt.cl.k.1
            @Override // com.byazt.ps.m
            public void ix() {
                k.this.re.ix();
            }
        };
        if (st(mVar)) {
            this.mi--;
        } else {
            mVar.ix();
        }
    }

    private void l() {
        this.re.ix();
    }
}
