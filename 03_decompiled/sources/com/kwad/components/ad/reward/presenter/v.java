package com.kwad.components.ad.reward.presenter;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.LayoutRes;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class v extends b {
    private DetailVideoView xu;
    private ViewGroup xv;
    private FrameLayout xw;
    private ImageView xx;
    private ViewGroup.LayoutParams xy = null;
    private com.kwad.components.core.video.m jL = new com.kwad.components.core.video.m() { // from class: com.kwad.components.ad.reward.presenter.v.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            v.this.xu.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.v.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    v.this.xu.setVisibility(0);
                }
            }, 200L);
        }
    };

    private void ac(@LayoutRes int i) {
        this.xw.addView(com.kwad.sdk.wrapper.m.a(getContext(), i, this.xw, false), -1, -1);
    }

    private void jc() {
    }

    private void jd() {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.tM.mAdTemplate);
        getContext();
        boolean z = !as.VD();
        boolean bO = com.kwad.sdk.core.response.b.a.bO(eM);
        boolean z2 = com.kwad.sdk.core.response.b.a.cO(eM) && com.kwad.components.ad.reward.a.b.hT();
        boolean z3 = com.kwad.components.ad.reward.g.N(this.tM.mAdTemplate) || com.kwad.components.ad.reward.g.O(this.tM.mAdTemplate) || bO || z2;
        if (!z || !z3) {
            this.xv.setVisibility(8);
            return;
        }
        this.xv.setVisibility(z2 ? 4 : 0);
        if (bO) {
            this.xx.setVisibility(8);
            ac(R.layout.ksad_playable_end_info);
        } else {
            ac(R.layout.ksad_activity_apk_info_landscape);
        }
        if (!com.kwad.sdk.core.response.b.a.bc(eM)) {
            this.xu.updateTextureViewGravity(17);
        } else {
            this.xu.updateTextureViewGravity(21);
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        jc();
        ViewGroup.LayoutParams layoutParams = this.xu.getLayoutParams();
        if (layoutParams != null) {
            this.xy = new ViewGroup.LayoutParams(layoutParams);
        }
        this.tM.sc.a(this.jL);
        jd();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.xu = (DetailVideoView) findViewById(R.id.ksad_video_player);
        this.xv = (ViewGroup) findViewById(R.id.ksad_play_right_area);
        this.xx = (ImageView) findViewById(R.id.ksad_play_right_area_bg_img);
        this.xw = (FrameLayout) findViewById(R.id.ksad_play_right_area_container);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        DetailVideoView detailVideoView;
        super.onUnbind();
        this.tM.sc.b(this.jL);
        if (this.xy == null || (detailVideoView = this.xu) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = detailVideoView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.LayoutParams layoutParams2 = this.xy;
            layoutParams.width = layoutParams2.width;
            layoutParams.height = layoutParams2.height;
            this.xu.setLayoutParams(layoutParams);
        }
        DetailVideoView detailVideoView2 = this.xu;
        if (detailVideoView2 != null) {
            detailVideoView2.setVisibility(4);
        }
        this.xy = null;
    }
}
