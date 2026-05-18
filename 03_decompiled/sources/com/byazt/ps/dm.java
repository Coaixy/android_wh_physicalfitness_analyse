package com.byazt.ps;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import com.byazt.ax.re;
import com.byazt.hd.i;
import com.byazt.iv.x;
import com.byazt.ps.ix;
import com.byazt.tmb.b;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 79, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends st {
    public String f;
    public com.byazt.ax.re iy;

    public dm(Activity activity, zw zwVar) {
        super(activity, zwVar);
        this.iy = null;
    }

    @Override // com.byazt.ps.st, com.byazt.ps.ix
    public ix.st ix(final m mVar) {
        final com.byazt.ax.re reVar = new com.byazt.ax.re(this.dm);
        this.iy = reVar;
        st(reVar, this.k);
        this.iy.st(new re.st() { // from class: com.byazt.ps.dm.1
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
        return this.f;
    }

    private void st(com.byazt.ax.re reVar, boolean z) {
        if (x.ix(this.mi)) {
            int lu = this.mi.lu();
            int st = b.st(this.mi);
            if (lu == 0) {
                String str = "试玩时长达标才能领取奖励";
                if (st != 1 && !z && !this.l) {
                    str = "试玩后才能领取奖励";
                }
                this.f = str;
                reVar.st(i.l(this.dm, "tt_retain_gift")).st(dm()).l("继续试玩").k("坚持退出");
                reVar.st(com.byazt.jm.eb.lg(this.dm));
                return;
            }
            if (lu != 1) {
                if (lu != 3) {
                    return;
                }
                this.f = "确定退出吗?";
                Activity activity = this.dm;
                if (activity != null) {
                    Intent intent = activity.getIntent();
                    this.f = String.format("再看%s秒可得奖励", Integer.valueOf(intent != null ? intent.getIntExtra("remainTime", 0) : 0));
                }
                st(reVar, dm(), "继续观看", "坚持退出");
                reVar.st(Color.parseColor("#FC1D56"));
                return;
            }
            boolean l = q.l(this.mi);
            if (st != 0 || l) {
                this.f = String.format("再看%s秒可得奖励", Integer.valueOf(this.st));
            } else {
                this.f = "未满足奖励要求，需要继续浏览";
            }
            if (l) {
                reVar.ix("确定退出吗?");
                st(reVar, dm(), "继续观看", "坚持退出");
            } else {
                reVar.st(i.l(this.dm, "tt_reward_coin")).st(Color.parseColor("#FC1D56")).st(dm()).l("继续观看").k("坚持退出");
                reVar.st(com.byazt.jm.eb.lg(this.dm));
            }
        }
    }

    @Override // com.byazt.ps.ix
    public boolean ix() {
        com.byazt.ax.re reVar = this.iy;
        return reVar != null && reVar.isShowing();
    }

    private void st(com.byazt.ax.re reVar, String str, String str2, String str3) {
        reVar.st(i.l(this.dm, "tt_reward_browse_multi_icon")).st(str).l(str2).k(str3);
        reVar.st(com.byazt.jm.eb.y(this.dm));
    }
}
