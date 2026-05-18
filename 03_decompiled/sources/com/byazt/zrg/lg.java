package com.byazt.zrg;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.ipt.TTBaseVideoActivity;
import com.byazt.iv.tp;
import com.byazt.tmb.an;
import com.byazt.tmb.ez;
import com.byazt.tmb.lg;
import com.byazt.tmb.s;
import com.byazt.tmb.yq;
import com.byazt.tmb.zw;
import com.google.android.exoplayer2.ExoPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends st {
    public boolean ab;
    public boolean wy;

    public lg(TTBaseVideoActivity tTBaseVideoActivity, zw zwVar) {
        super(tTBaseVideoActivity, zwVar);
        this.ab = false;
        this.wy = false;
        this.wy = com.byazt.pt.ix.st(zwVar) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qm() {
        if (this.ab) {
            return;
        }
        this.ab = true;
        lg(false);
        this.st.finish();
    }

    public static int st(zw zwVar) {
        return 9;
    }

    @Override // com.byazt.zrg.st
    public int ab() {
        return st(this.ix);
    }

    @Override // com.byazt.zrg.st, com.byazt.zrg.ix
    public void l() {
        com.byazt.xb.eb ebVar;
        this.st.ix(true, true);
        this.lg.l(true);
        this.m.l(false);
        this.f.st(false);
        int dm = tp.dm(jf.getContext());
        lg.st ix = new lg.st().re(-1.0f).eb(-1.0f).k(-1.0f).l(-1.0f).ix(-1L).st(-1L).l(-1).k(-1).eb(-1024).ix(com.byazt.hv.dm.iy().l() ? 1 : 2).st(dm).st(tp.re(jf.getContext())).ix(tp.mi(jf.getContext()));
        zw zwVar = this.ix;
        if (zwVar != null && zwVar.br() == 1 && (ebVar = this.m) != null) {
            ix.st(ebVar.re() ? this.m.m() : (byte) 0);
        }
        com.byazt.zc.k.st("click", this.ix, ix.st(), this.sl, true, this.st.zw(), -1, false, false);
    }

    @Override // com.byazt.zrg.st
    public View lg() {
        FrameLayout frameLayout = new FrameLayout(this.st);
        frameLayout.setId(2114387959);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // com.byazt.zrg.ix
    public void n() {
    }

    @Override // com.byazt.zrg.ix
    public boolean px() {
        return false;
    }

    @Override // com.byazt.zrg.st
    public boolean re() {
        return false;
    }

    @Override // com.byazt.zrg.ix
    public boolean s() {
        return false;
    }

    @Override // com.byazt.zrg.ix
    public boolean sp() {
        return false;
    }

    public static boolean st(Context context, zw zwVar) {
        long mi;
        if (!an.k(zwVar)) {
            return false;
        }
        if (yq.st(zwVar)) {
            mi = yq.ix(zwVar) * 1000;
        } else {
            mi = ez.ek(zwVar) != null ? (long) (ez.mi(zwVar) * 1000.0d) : 0L;
        }
        long min = Math.min(s.st(), (long) (mi * (zwVar.fk() / 100.0f)));
        HashMap hashMap = new HashMap(3);
        hashMap.put("reward_countdown", Long.valueOf(min));
        hashMap.put("event_tag", "rewarded_video");
        hashMap.put("reward_live_scene", Integer.valueOf(com.byazt.pt.ix.st(zwVar)));
        return com.byazt.qd.ix.st().ix(context, zwVar, hashMap) == 0;
    }

    private void lg(final boolean z) {
        if (this.lg instanceof com.byazt.xb.lg) {
            com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.zrg.lg.2
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.xb.ix ixVar = lg.this.lg;
                    if (ixVar == null) {
                        return;
                    }
                    com.byazt.xb.lg lgVar = (com.byazt.xb.lg) ixVar;
                    if (z) {
                        lgVar.ix();
                    } else {
                        lgVar.l();
                    }
                }
            });
        }
    }

    @Override // com.byazt.zrg.st
    public com.byazt.xb.ix st(boolean z) {
        com.byazt.xb.lg lgVar = new com.byazt.xb.lg(this.st, this.ix, z);
        this.lg = lgVar;
        return lgVar;
    }

    @Override // com.byazt.zrg.st
    public void st(int i, int i2, Intent intent) {
        super.st(i, i2, intent);
        if (i != 1) {
            this.st.finish();
            return;
        }
        if (intent == null || intent.getExtras() == null) {
            this.st.finish();
            return;
        }
        if (intent.getExtras().getLong("csj.reward_countdown_duration_ms") <= 0) {
            int i3 = intent.getExtras().getInt("csj.reward_auth_status", 0);
            if (this.wy && i3 == 1) {
                this.st.finish();
                return;
            }
            ax.k("rewardAuthFlag", "verify rew....");
            this.st.k(0);
            lg(true);
            this.st.by().postDelayed(new Runnable() { // from class: com.byazt.zrg.lg.1
                @Override // java.lang.Runnable
                public void run() {
                    lg.this.qm();
                }
            }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            return;
        }
        this.st.finish();
    }

    @Override // com.byazt.zrg.st
    public void st(int i) {
        super.st(i);
        if (i == 0) {
            qm();
        }
    }
}
