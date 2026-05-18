package com.kwad.components.ad.draw.presenter;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.components.ad.draw.view.DrawDownloadProgressBar;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.t.x;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.ad.draw.b.a implements View.OnClickListener {
    private ViewGroup dU;
    private TextView dV;
    private TextView dW;
    private TextView dX;
    private DrawDownloadProgressBar dY;
    private ValueAnimator dZ;
    private int ea;
    private int eb;
    private int ec;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    @Nullable
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private KsLogoView mLogoView;
    private l mVideoPlayStateListener = new m() { // from class: com.kwad.components.ad.draw.presenter.c.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            if (j2 >= c.this.ec * 1000) {
                c.this.dG.dL.aU();
            } else if (j2 >= c.this.eb * 1000) {
                c.this.aR();
            } else if (j2 >= c.this.ea * 1000) {
                c.this.aP();
            }
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayStart() {
        }
    };
    private KsAppDownloadListener ed = new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.ad.draw.presenter.c.2
        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFailed() {
            c.this.dX.setText(com.kwad.sdk.core.response.b.a.aI(c.this.mAdInfo));
            c.this.dY.e(com.kwad.sdk.core.response.b.a.aI(c.this.mAdInfo), c.this.dY.getMax());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFinished() {
            c.this.dX.setText(com.kwad.sdk.core.response.b.a.cF(c.this.mAdTemplate));
            c.this.dY.e(com.kwad.sdk.core.response.b.a.cF(c.this.mAdTemplate), c.this.dY.getMax());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onIdle() {
            c.this.dX.setText(com.kwad.sdk.core.response.b.a.aI(c.this.mAdInfo));
            c.this.dY.e(com.kwad.sdk.core.response.b.a.aI(c.this.mAdInfo), c.this.dY.getMax());
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onInstalled() {
            c.this.dX.setText(com.kwad.sdk.core.response.b.a.af(c.this.mAdInfo));
            c.this.dY.e(com.kwad.sdk.core.response.b.a.af(c.this.mAdInfo), c.this.dY.getMax());
        }

        @Override // com.kwad.sdk.core.download.a.a
        public final void onPaused(int i) {
            super.onPaused(i);
            c.this.dX.setText(com.kwad.sdk.core.response.b.a.Nq());
            c.this.dY.e(com.kwad.sdk.core.response.b.a.Nq(), i);
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onProgressUpdate(int i) {
            c.this.dX.setText(i + "%");
            c.this.dY.e(i + "%", i);
        }
    };

    private void aO() {
        this.ea = com.kwad.sdk.core.response.b.a.bv(this.mAdInfo);
        this.eb = com.kwad.sdk.core.response.b.a.bw(this.mAdInfo);
        this.ec = com.kwad.sdk.core.response.b.a.bx(this.mAdInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aP() {
        if (this.dX.getVisibility() == 0 || this.dY.getVisibility() == 0) {
            return;
        }
        this.dX.setOnClickListener(this);
        this.dX.setVisibility(0);
        TextView textView = this.dX;
        ValueAnimator b = x.b(textView, 0, com.kwad.sdk.c.a.a.a(textView.getContext(), 44.0f));
        this.dZ = b;
        b.setInterpolator(new DecelerateInterpolator(2.0f));
        this.dZ.setDuration(300L);
        this.dZ.start();
    }

    private void aQ() {
        ValueAnimator valueAnimator = this.dZ;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.dZ.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aR() {
        if (this.dY.getVisibility() == 0) {
            return;
        }
        this.dY.setOnClickListener(this);
        this.dY.setVisibility(0);
        this.dX.setVisibility(8);
    }

    @Override // com.kwad.components.ad.draw.b.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        AdTemplate adTemplate = this.dG.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = e.eM(adTemplate);
        this.mApkDownloadHelper = this.dG.mApkDownloadHelper;
        aO();
        this.mLogoView.bh(this.mAdTemplate);
        this.dX.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
        this.dX.setVisibility(8);
        this.dY.e(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo), this.dY.getMax());
        this.dY.setVisibility(8);
        this.dU.setVisibility(0);
        this.dU.setOnClickListener(this);
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            this.dV.setText(com.kwad.sdk.core.response.b.a.az(this.mAdInfo));
            this.dV.setVisibility(0);
            com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
            if (dVar != null) {
                dVar.b(this.ed);
            }
        } else {
            this.dV.setVisibility(8);
        }
        this.dW.setText(com.kwad.sdk.core.response.b.a.ay(this.mAdInfo));
        this.dG.dI.b(this.mVideoPlayStateListener);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.dU) {
            aR();
            a(false, 2);
        } else if (view == this.dX) {
            aR();
            a(true, 1);
        } else if (view == this.dY) {
            a(true, 1);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.dU = (ViewGroup) findViewById(R.id.ksad_ad_normal_container);
        this.dV = (TextView) findViewById(R.id.ksad_ad_normal_title);
        this.dW = (TextView) findViewById(R.id.ksad_ad_normal_des);
        this.mLogoView = (KsLogoView) findViewById(R.id.ksad_ad_normal_logo);
        this.dX = (TextView) findViewById(R.id.ksad_ad_normal_convert_btn);
        DrawDownloadProgressBar drawDownloadProgressBar = (DrawDownloadProgressBar) findViewById(R.id.ksad_ad_light_convert_btn);
        this.dY = drawDownloadProgressBar;
        drawDownloadProgressBar.setTextSize(16);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        KsAppDownloadListener ksAppDownloadListener;
        super.onUnbind();
        aQ();
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null && (ksAppDownloadListener = this.ed) != null) {
            dVar.c(ksAppDownloadListener);
        }
        this.dG.dI.a(this.mVideoPlayStateListener);
    }

    private void a(boolean z, int i) {
        com.kwad.components.core.e.d.a.a(new a.C0705a(this.dU.getContext()).aF(this.mAdTemplate).b(this.mApkDownloadHelper).aD(i).as(z).a(new a.b() { // from class: com.kwad.components.ad.draw.presenter.c.3
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                com.kwad.sdk.core.adlog.c.a(c.this.mAdTemplate, 1, c.this.dG.mRootContainer.getTouchCoords());
                if (c.this.dG.f1do != null) {
                    c.this.dG.f1do.onAdClicked();
                }
            }
        }));
    }
}
