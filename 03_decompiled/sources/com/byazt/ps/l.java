package com.byazt.ps;

import android.app.Activity;
import com.byazt.ax.re;
import com.byazt.hd.i;
import com.byazt.ps.ix;
import com.byazt.tmb.zw;

@com.byazt.od.st(st = {0, 1, 79, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    public com.byazt.ax.re iy;

    public l(Activity activity, zw zwVar) {
        super(activity, zwVar);
        this.iy = null;
    }

    @Override // com.byazt.ps.st, com.byazt.ps.ix
    public ix.st ix(final m mVar) {
        ix.st ix = super.ix(mVar);
        if (ix.l()) {
            return ix;
        }
        final com.byazt.ax.re reVar = new com.byazt.ax.re(this.dm);
        this.iy = reVar;
        reVar.st(i.l(this.dm, "tt_retain_gift")).st(dm()).l("继续观看").k("坚持退出");
        this.iy.st(com.byazt.jm.eb.lg(this.dm));
        this.iy.st(new re.st() { // from class: com.byazt.ps.l.1
            @Override // com.byazt.ax.re.st
            public void ix() {
                reVar.dismiss();
                m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.ix();
                }
            }

            @Override // com.byazt.ax.re.st
            public void st() {
                reVar.dismiss();
                m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.st();
                }
            }
        });
        this.iy.show();
        return new ix.st(true, 0, "", this.iy);
    }

    @Override // com.byazt.ps.ix
    public void l() {
        com.byazt.ax.re reVar = this.iy;
        if (reVar != null) {
            reVar.dismiss();
        }
    }

    @Override // com.byazt.ps.ix
    public String st() {
        if (this.st > 0 && this.eb) {
            return "再看" + this.st + "s，并点击一下广告可领取奖励";
        }
        if (this.eb) {
            return "忘记点击广告领取奖励啦～";
        }
        return "再看" + this.st + "s可领取奖励";
    }

    @Override // com.byazt.ps.ix
    public boolean ix() {
        com.byazt.ax.re reVar = this.iy;
        return reVar != null && reVar.isShowing();
    }
}
