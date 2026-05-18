package com.kwad.components.ad.reward.presenter.platdetail.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.e.l;
import com.kwad.components.ad.reward.g;
import com.kwad.components.ad.reward.k;
import com.kwad.components.ad.reward.n.p;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.innerEc.live.base.f;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.utils.cc;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.b implements View.OnClickListener, cc.a {
    private static final String[] za = {"%ss后获得奖励1", "已获得奖励1/2", "已获得全部奖励"};
    private cc bV;
    private TextView kb;
    private boolean kd;
    private long ke;
    private AdInfo mAdInfo;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private TextView yW;
    private ImageView yX;
    private View yY;
    private boolean yZ = false;
    private boolean zb = false;
    private boolean zc = false;
    private long zd = 0;
    private boolean ze = false;
    private f zf = new f() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.1
        @Override // com.kwad.components.core.innerEc.live.base.f
        public final void b(LiveDetailReward liveDetailReward) {
            a.this.ze = liveDetailReward.success;
            long j = (long) (liveDetailReward.hasRewardTime * 1000.0d);
            a aVar = a.this;
            aVar.zd = j - aVar.ke;
            a.this.G((int) liveDetailReward.countDownSecond);
        }
    };
    private final m jL = new m() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.2
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.h
        public final void onLivePlayEnd() {
            super.onLivePlayEnd();
            if (a.this.kd) {
                return;
            }
            a.this.bV.sendEmptyMessageDelayed(1, 500L);
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            long h = g.h(a.this.mAdInfo);
            a.this.ke = j2;
            a.this.a(h, j2);
        }
    };
    private final l mRewardVerifyListener = new l() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.3
        @Override // com.kwad.components.ad.reward.e.l
        public final void onRewardVerify() {
            a.b(a.this, true);
            a.this.yW.setText(a.za[2]);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void G(int i) {
        AdTemplate adTemplate;
        LiveDetailReward liveDetailReward;
        this.tM.sN = i;
        if (!g.P(this.mAdTemplate)) {
            this.kb.setText(String.valueOf(i));
        } else if (!this.zb) {
            this.yW.setText(String.format(za[0], Integer.valueOf(i)));
        }
        g gVar = this.tM;
        if (gVar == null || (adTemplate = gVar.mAdTemplate) == null || (liveDetailReward = adTemplate.mLiveDetailRewardFromAdLive) == null) {
            return;
        }
        liveDetailReward.countDownSecond = i;
    }

    /* renamed from: do, reason: not valid java name */
    private void m95do() {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        this.mAdInfo = eM;
        this.mApkDownloadHelper = this.tM.mApkDownloadHelper;
        com.kwad.sdk.core.response.b.a.O(eM);
        long h = g.h(this.mAdInfo) / 1000;
        if (g.P(this.mAdTemplate)) {
            this.yY.setVisibility(0);
            this.yY.setOnClickListener(this);
            this.yW.setText(String.format(za[0], Long.valueOf(h)));
            this.kb.setVisibility(8);
        } else {
            this.yY.setVisibility(8);
            this.kb.setText(String.valueOf(h));
            this.kb.setVisibility(0);
            this.kb.setAlpha(1.0f);
        }
        com.kwad.components.ad.reward.b.gr().a(this.mRewardVerifyListener);
        this.tM.sc.a(this.jL);
    }

    private void jC() {
        if (this.yZ) {
            return;
        }
        this.yZ = true;
        this.yX.setAlpha(0.0f);
        this.yX.setVisibility(0);
        this.yX.setOnClickListener(this);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                a.this.kb.setVisibility(8);
            }
        });
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a.this.kb.setAlpha(1.0f - floatValue);
                a.this.yX.setAlpha(floatValue);
            }
        });
        ofFloat.start();
    }

    private void jD() {
        com.kwad.components.ad.reward.e.d dVar = this.tM.mAdRewardStepListener;
        if (dVar != null) {
            dVar.gw();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdClick() {
        com.kwad.components.ad.reward.j.b.a(this.mAdTemplate, "native_id", "playTopBar-style1", new com.kwad.sdk.core.adlog.c.b().f(this.tM.mRootContainer.getTouchCoords()).dS(41), this.tM.mReportExtData);
        this.tM.sb.cW();
    }

    private void notifyRewardVerify() {
        AdTemplate adTemplate;
        LiveDetailReward liveDetailReward;
        this.tM.sb.onRewardVerify();
        g gVar = this.tM;
        if (gVar == null || (adTemplate = gVar.mAdTemplate) == null || (liveDetailReward = adTemplate.mLiveDetailRewardFromAdLive) == null) {
            return;
        }
        liveDetailReward.success = true;
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.bV = new cc(this);
        this.tM.a(this.zf);
        m95do();
        if (this.tM.sc.ln()) {
            G((int) (com.kwad.sdk.core.response.b.a.ak(this.mAdInfo) / 1000.0f));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.yX || view == this.yY) {
            com.kwad.components.core.e.d.a.a(new a.C0705a(view.getContext()).aF(this.mAdTemplate).b(this.mApkDownloadHelper).aD(2).A(this.tM.sc.getPlayDuration()).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.6
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    a.this.notifyAdClick();
                }
            }));
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.kb = (TextView) findViewById(R.id.ksad_video_count_down);
        this.yX = (ImageView) findViewById(R.id.ksad_detail_reward_icon);
        this.yW = (TextView) findViewById(R.id.ksad_reward_deep_task_count_down);
        this.yY = findViewById(R.id.ksad_detail_reward_deep_task_view);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.components.ad.reward.b.gr().b(this.mRewardVerifyListener);
        this.tM.sc.b(this.jL);
        this.yX.setVisibility(8);
        this.yY.setVisibility(8);
        this.yZ = false;
        this.zb = false;
        this.kd = false;
        this.tM.b(this.zf);
    }

    public static /* synthetic */ boolean b(a aVar, boolean z) {
        aVar.zb = true;
        return true;
    }

    public final void a(long j, long j2) {
        int aO;
        if (com.kwad.sdk.core.response.b.a.aS(this.mAdInfo) && com.kwad.components.core.r.a.wl().wm() == 0) {
            aO = com.kwad.sdk.core.response.b.a.aQ(this.mAdInfo);
        } else {
            aO = com.kwad.sdk.core.response.b.a.aO(this.mAdInfo);
        }
        g gVar = this.tM;
        long j3 = aO * (gVar.su ? 1000 : 0);
        com.kwad.components.ad.reward.m.b(gVar, j2, j, j3);
        if (!this.zc) {
            this.zc = k.a(this.tM, j2, j, j3);
        }
        a(j2, j, j3);
    }

    private void a(long j, long j2, long j3) {
        com.kwad.components.ad.reward.l.a.a aVar;
        com.kwad.components.ad.reward.l.b.a aVar2;
        if (!this.ze) {
            if (j + this.zd < (j2 - 800) - j3) {
                int floor = (int) Math.floor(((j2 - j) - r2) / 1000.0f);
                int i = floor > 0 ? floor : 1;
                G(i);
                p pVar = this.tM.sD;
                if (pVar != null) {
                    pVar.aj(i);
                    return;
                }
                return;
            }
        }
        this.tM.sx = true;
        if (g.P(this.mAdTemplate)) {
            if (g.N(this.mAdTemplate) && (aVar2 = this.tM.sL) != null) {
                if (!aVar2.lc()) {
                    this.tM.sL.lb();
                }
            } else if (g.O(this.mAdTemplate) && (aVar = this.tM.sM) != null && !aVar.lc()) {
                this.tM.sM.lb();
            }
            if (this.zb) {
                return;
            }
            this.yW.setText(za[1]);
            jD();
            return;
        }
        notifyRewardVerify();
        jC();
        p pVar2 = this.tM.sD;
        if (pVar2 != null) {
            pVar2.aj(0);
        }
    }

    @Override // com.kwad.sdk.utils.cc.a
    public final void a(Message message) {
        if (message.what == 1) {
            if (!this.tM.hc() && !this.tM.hb()) {
                this.ke += 500;
                a(com.kwad.sdk.core.response.b.a.ak(this.mAdInfo), this.ke);
                this.bV.sendEmptyMessageDelayed(1, 500L);
                return;
            }
            this.bV.sendEmptyMessageDelayed(1, 500L);
        }
    }
}
