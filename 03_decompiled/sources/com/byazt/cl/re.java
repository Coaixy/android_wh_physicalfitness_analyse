package com.byazt.cl;

import android.view.View;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.ps.m;
import com.byazt.tmb.zw;
import com.byazt.zrg.dm;

@com.byazt.od.st(st = {0, 1, 22, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends l {
    public re(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar, com.byazt.hb.ix ixVar, com.byazt.hb.eb ebVar, boolean z) {
        super(tTBaseVideoActivity, zwVar, ixVar, ebVar, z);
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void ix(View view) {
        super.ix(view);
        if (this.re.an() instanceof dm) {
            this.re.ut();
        }
        this.re.vr();
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void l(View view) {
        super.l(view);
        this.re.l("video_player");
    }

    @Override // com.byazt.cl.l, com.byazt.cl.ix
    public void mi(View view) {
        super.mi(view);
        this.re.d();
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
        this.re.ja().st();
        if (this.re.an().ja()) {
            ix();
        } else {
            l();
        }
    }

    private void l() {
        m mVar = new m() { // from class: com.byazt.cl.re.2
            @Override // com.byazt.ps.m
            public void ix() {
                re.this.re.l();
            }
        };
        if (st(mVar)) {
            return;
        }
        mVar.ix();
    }

    private void ix() {
        m mVar = new m() { // from class: com.byazt.cl.re.1
            @Override // com.byazt.ps.m
            public void ix() {
                re.this.re.ax();
                re.this.re.by().postDelayed(new Runnable() { // from class: com.byazt.cl.re.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        re.this.re.ix();
                    }
                }, 100L);
            }
        };
        int i = 2;
        int eb = this.re.eb(2);
        if (this.ix.dp() == 7) {
            if (this.ix.ow() && !this.re.nh()) {
                i = 1;
            }
            eb = i;
        }
        if (eb == 1) {
            if (st(mVar)) {
                return;
            }
            mVar.ix();
            return;
        }
        this.re.l();
    }
}
