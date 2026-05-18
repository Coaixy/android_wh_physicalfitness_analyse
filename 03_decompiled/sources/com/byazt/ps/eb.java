package com.byazt.ps;

import android.app.Activity;
import android.view.View;
import com.byazt.ax.re;
import com.byazt.hd.i;
import com.byazt.ps.ix;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 79, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends st {
    public com.byazt.ax.re iy;

    public eb(Activity activity, zw zwVar) {
        super(activity, zwVar);
        this.iy = null;
    }

    @Override // com.byazt.ps.st, com.byazt.ps.ix
    public ix.st ix(final m mVar) {
        final com.byazt.ax.re reVar = new com.byazt.ax.re(this.dm);
        this.iy = reVar;
        reVar.st(i.l(this.dm, "tt_retain_gift")).st(dm()).l("继续观看").k("坚持退出");
        reVar.st(com.byazt.jm.eb.t(this.dm));
        this.iy.st(new re.st() { // from class: com.byazt.ps.eb.1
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
        this.iy.st(new View.OnClickListener() { // from class: com.byazt.ps.eb.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                reVar.dismiss();
                m mVar2 = mVar;
                if (mVar2 != null) {
                    mVar2.l();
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
        return "继续观看" + this.st + "秒可获得奖励\n确定要退出吗？";
    }

    @Override // com.byazt.ps.ix
    public boolean ix() {
        com.byazt.ax.re reVar = this.iy;
        return reVar != null && reVar.isShowing();
    }
}
