package com.byazt.ua;

import android.app.Activity;
import com.byazt.ax.re;
import com.byazt.hd.i;
import com.byazt.jm.eb;
import com.byazt.ps.ix;
import com.byazt.ps.m;
import com.byazt.tmb.jz;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends st {
    public re ix;

    public ix(Activity activity, zw zwVar) {
        super(activity, zwVar);
        this.ix = null;
    }

    @Override // com.byazt.ps.ix
    public void eb() {
        re reVar = this.ix;
        if (reVar != null) {
            reVar.ix();
        }
    }

    @Override // com.byazt.ps.ix
    public boolean ix() {
        re reVar = this.ix;
        return reVar != null && reVar.isShowing();
    }

    @Override // com.byazt.ps.ix
    public void k() {
        re reVar = this.ix;
        if (reVar != null) {
            reVar.st();
        }
    }

    @Override // com.byazt.ps.ix
    public void l() {
        re reVar = this.ix;
        if (reVar != null) {
            reVar.dismiss();
        }
    }

    @Override // com.byazt.ua.st, com.byazt.ps.ix
    public ix.st st(final m mVar) {
        ix.st st = super.st(mVar);
        if (st.l()) {
            return st;
        }
        final re reVar = new re(this.dm);
        this.ix = reVar;
        reVar.st(i.l(this.dm, "tt_retain_gift")).st(st()).l(jz.st(this.mi, this.v, this.sl)).k("坚持退出");
        reVar.st(eb.lg(this.dm));
        this.ix.st(new re.st() { // from class: com.byazt.ua.ix.1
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
                m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.st();
                }
            }
        });
        this.ix.show();
        return new ix.st(true, 0, "", this.ix);
    }

    @Override // com.byazt.ps.ix
    public String st() {
        return "恭喜您已经获得奖励，是否要继续观看视频，再得超值奖励";
    }
}
