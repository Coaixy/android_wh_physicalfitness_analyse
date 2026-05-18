package com.kwad.components.ad.reward.presenter.d.a;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.e.l;
import com.kwad.components.ad.reward.g;
import com.kwad.components.ad.reward.monitor.d;
import com.kwad.components.ad.reward.n.k;
import com.kwad.components.ad.reward.widget.tailframe.TailFrameView;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.webview.jshandler.as;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.b implements as.b {

    @Nullable
    private com.kwad.components.ad.l.b dM;
    private AdInfo mAdInfo;
    private DetailVideoView mDetailVideoView;
    private volatile boolean zA;
    private boolean zB;
    private k zC;
    private Drawable zF;
    private TailFrameView zz;
    private boolean wM = false;
    private int zD = Integer.MIN_VALUE;
    private int zE = Integer.MIN_VALUE;
    private final l mRewardVerifyListener = new l() { // from class: com.kwad.components.ad.reward.presenter.d.a.b.1
        @Override // com.kwad.components.ad.reward.e.l
        public final void onRewardVerify() {
            b.this.jO();
            if (b.this.zz == null || !g.P(b.this.mAdTemplate)) {
                return;
            }
            b.this.zz.lr();
        }
    };
    private com.kwad.components.ad.reward.e.g mPlayEndPageListener = new com.kwad.components.ad.reward.e.a() { // from class: com.kwad.components.ad.reward.presenter.d.a.b.2
        @Override // com.kwad.components.ad.reward.e.g
        public final void cX() {
            if ((!e.eZ(b.this.mAdTemplate) && b.this.wM && !b.this.tM.gX()) || b.this.tM.sE || b.this.tM.sK) {
                return;
            }
            b.this.zB = true;
            if (b.this.dM != null && b.this.dM.aW()) {
                b.this.zB = false;
            }
            b.this.tM.sV = true ^ b.this.zB;
            if (b.this.zB) {
                if (b.this.tM.sf != null) {
                    d.a(b.this.tM.mAdTemplate, b.this.tM.sr, "end_card", com.kwad.sdk.core.response.b.b.de(b.this.mAdTemplate), System.currentTimeMillis() - b.this.tM.sf.getLoadTime(), 1);
                }
                b.this.bn();
            }
        }

        @Override // com.kwad.components.ad.reward.e.a, com.kwad.components.ad.reward.e.g
        public final int getPriority() {
            return -1;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void M(boolean z) {
        com.kwad.components.ad.reward.j.b.a(this.mAdTemplate, "native_id", (String) null, new com.kwad.sdk.core.adlog.c.b().f(this.tM.mRootContainer.getTouchCoords()).dS(z ? 2 : 153), this.tM.mReportExtData);
        this.tM.sb.cW();
    }

    private void ad(int i) {
        ViewGroup.LayoutParams layoutParams = this.mDetailVideoView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            this.mDetailVideoView.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bn() {
        jO();
        this.zz.a(new com.kwad.components.ad.reward.widget.tailframe.b() { // from class: com.kwad.components.ad.reward.presenter.d.a.b.3
            @Override // com.kwad.components.ad.reward.widget.tailframe.b
            public final void P(boolean z) {
                b.this.M(z);
            }
        });
        this.zz.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jO() {
        if (this.zA) {
            return;
        }
        jP();
    }

    private void jP() {
        com.kwad.sdk.core.d.c.d("RewardPlayEndNativeCardPresenter", "initTailView");
        this.zz.a(getContext(), this.tM.mScreenOrientation == 0, jR());
        this.zA = true;
    }

    private void jQ() {
        if (this.zB) {
            jO();
            this.zz.destroy();
            this.zz.setVisibility(8);
            this.zC.hide();
        }
    }

    private boolean jR() {
        AdInfo.AdMaterialInfo.MaterialFeature bb = com.kwad.sdk.core.response.b.a.bb(this.mAdInfo);
        return bb.height > bb.width;
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.core.playable.a aVar = this.tM.sd;
        if (aVar != null) {
            aVar.a(this);
        }
        this.mAdInfo = e.eM(this.mAdTemplate);
        g gVar = this.tM;
        this.dM = gVar.sf;
        gVar.b(this.mPlayEndPageListener);
        com.kwad.components.ad.reward.b.gr().a(this.mRewardVerifyListener);
        this.zz.setCallerContext(this.tM);
        ViewStub viewStub = (ViewStub) findViewById(R.id.ksad_playend_native_jinniu);
        if (viewStub != null) {
            this.zC = new k(this.tM, viewStub);
        } else {
            this.zC = new k(this.tM, (ViewGroup) findViewById(R.id.ksad_reward_jinniu_end_card_root));
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.zz = (TailFrameView) findViewById(R.id.ksad_video_tail_frame);
        DetailVideoView detailVideoView = (DetailVideoView) findViewById(R.id.ksad_video_player);
        this.mDetailVideoView = detailVideoView;
        if (detailVideoView.getLayoutTransition() != null) {
            this.mDetailVideoView.getLayoutTransition().enableTransitionType(4);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.components.core.playable.a aVar = this.tM.sd;
        if (aVar != null) {
            aVar.b(this);
        }
        com.kwad.components.ad.reward.b.gr().b(this.mRewardVerifyListener);
        jQ();
        this.tM.c(this.mPlayEndPageListener);
        DetailVideoView detailVideoView = this.mDetailVideoView;
        if (detailVideoView != null) {
            int i = this.zE;
            if (i != Integer.MIN_VALUE) {
                detailVideoView.updateTextureViewGravity(i);
            }
            com.kwad.sdk.core.d.c.d("RewardPlayEndNativeCardPresenter", "onUnbind:  videoOriginalWidth :" + this.zD);
            int i2 = this.zD;
            if (i2 != Integer.MIN_VALUE) {
                ad(i2);
            }
            Drawable drawable = this.zF;
            if (drawable != null) {
                this.mDetailVideoView.setBackground(drawable);
            }
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.as.b
    public final void a(as.a aVar) {
        this.wM = aVar.isSuccess();
    }
}
