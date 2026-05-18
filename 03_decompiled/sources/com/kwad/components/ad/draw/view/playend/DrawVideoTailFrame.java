package com.kwad.components.ad.draw.view.playend;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.draw.view.DrawDownloadProgressBar;
import com.kwad.components.ad.widget.AppScoreView;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.e.d.d;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.core.adlog.c;
import com.kwad.sdk.core.download.a.a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DrawVideoTailFrame extends FrameLayout implements View.OnClickListener {

    /* renamed from: do, reason: not valid java name */
    private KsDrawAd.AdInteractionListener f6do;

    @Nullable
    private KsAppDownloadListener ed;
    private TextView el;
    private AdBaseFrameLayout gA;
    private ImageView gB;
    private ViewGroup gC;
    private ImageView gD;
    private AppScoreView gE;
    private TextView gF;
    private TextView gG;
    private DrawDownloadProgressBar gH;
    private ViewGroup gI;
    private TextView gJ;
    private TextView gK;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    @Nullable
    private d mApkDownloadHelper;
    private KsLogoView mLogoView;

    public DrawVideoTailFrame(@NonNull Context context) {
        super(context);
        B(context);
    }

    private void B(Context context) {
        m.inflate(context, R.layout.ksad_draw_video_tailframe, this);
        this.gB = (ImageView) findViewById(R.id.ksad_video_cover);
        this.gC = (ViewGroup) findViewById(R.id.ksad_app_container);
        this.gD = (ImageView) findViewById(R.id.ksad_app_icon);
        this.el = (TextView) findViewById(R.id.ksad_app_name);
        this.gE = (AppScoreView) findViewById(R.id.ksad_app_score);
        this.gF = (TextView) findViewById(R.id.ksad_app_download_count);
        this.gG = (TextView) findViewById(R.id.ksad_app_ad_desc);
        DrawDownloadProgressBar drawDownloadProgressBar = (DrawDownloadProgressBar) findViewById(R.id.ksad_app_download_btn);
        this.gH = drawDownloadProgressBar;
        drawDownloadProgressBar.setTextSize(15);
        this.gI = (ViewGroup) findViewById(R.id.ksad_h5_container);
        this.gJ = (TextView) findViewById(R.id.ksad_h5_ad_desc);
        this.gK = (TextView) findViewById(R.id.ksad_h5_open_btn);
        this.mLogoView = (KsLogoView) findViewById(R.id.ksad_draw_tailframe_logo);
    }

    private KsAppDownloadListener getAppDownloadListener() {
        return new a() { // from class: com.kwad.components.ad.draw.view.playend.DrawVideoTailFrame.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                DrawVideoTailFrame.this.gH.e(com.kwad.sdk.core.response.b.a.aI(DrawVideoTailFrame.this.mAdInfo), DrawVideoTailFrame.this.gH.getMax());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                DrawVideoTailFrame.this.gH.e(com.kwad.sdk.core.response.b.a.cF(DrawVideoTailFrame.this.mAdTemplate), DrawVideoTailFrame.this.gH.getMax());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                DrawVideoTailFrame.this.gH.e(com.kwad.sdk.core.response.b.a.aI(DrawVideoTailFrame.this.mAdInfo), DrawVideoTailFrame.this.gH.getMax());
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                DrawVideoTailFrame.this.gH.e(com.kwad.sdk.core.response.b.a.af(DrawVideoTailFrame.this.mAdInfo), DrawVideoTailFrame.this.gH.getMax());
            }

            @Override // com.kwad.sdk.core.download.a.a
            public final void onPaused(int i) {
                super.onPaused(i);
                DrawVideoTailFrame.this.gH.e(com.kwad.sdk.core.response.b.a.Nq(), i);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                DrawVideoTailFrame.this.gH.e(i + "%", i);
            }
        };
    }

    public final void bW() {
        d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            KsAppDownloadListener ksAppDownloadListener = this.ed;
            if (ksAppDownloadListener != null) {
                dVar.d(ksAppDownloadListener);
                return;
            }
            KsAppDownloadListener appDownloadListener = getAppDownloadListener();
            this.ed = appDownloadListener;
            this.mApkDownloadHelper.b(appDownloadListener);
        }
    }

    public final void j(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
        AdInfo eM = e.eM(adTemplate);
        this.mAdInfo = eM;
        AdInfo.AdMaterialInfo.MaterialFeature aZ = com.kwad.sdk.core.response.b.a.aZ(eM);
        String str = aZ.coverUrl;
        this.mLogoView.bh(adTemplate);
        if (!TextUtils.isEmpty(str)) {
            int i = aZ.width;
            int i2 = aZ.height;
            if (i > 0 && i > i2) {
                int screenWidth = com.kwad.sdk.c.a.a.getScreenWidth(getContext());
                if (getWidth() != 0) {
                    screenWidth = getWidth();
                }
                int i3 = (int) (screenWidth * (i2 / i));
                ViewGroup.LayoutParams layoutParams = this.gB.getLayoutParams();
                layoutParams.width = screenWidth;
                layoutParams.height = i3;
            }
            KSImageLoader.loadImage(this.gB, str, this.mAdTemplate);
        }
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            KSImageLoader.loadAppIcon(this.gD, com.kwad.sdk.core.response.b.a.ct(this.mAdInfo), this.mAdTemplate, 11);
            this.el.setText(com.kwad.sdk.core.response.b.a.az(this.mAdInfo));
            float aE = com.kwad.sdk.core.response.b.a.aE(this.mAdInfo);
            if (aE >= 3.0f) {
                this.gE.setScore(aE);
                this.gE.setVisibility(0);
            }
            this.gF.setText(com.kwad.sdk.core.response.b.a.aD(this.mAdInfo));
            this.gG.setText(com.kwad.sdk.core.response.b.a.ay(this.mAdInfo));
            this.gC.setVisibility(0);
            this.gI.setVisibility(8);
        } else {
            this.gJ.setText(com.kwad.sdk.core.response.b.a.ay(this.mAdInfo));
            this.gK.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
            this.gC.setVisibility(8);
            this.gI.setVisibility(0);
        }
        this.gH.setOnClickListener(this);
        setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.kwad.components.core.e.d.a.a(new a.C0705a(getContext()).aF(this.mAdTemplate).b(this.mApkDownloadHelper).aD(view == this.gH ? 1 : 2).as(view == this.gH).a(new a.b() { // from class: com.kwad.components.ad.draw.view.playend.DrawVideoTailFrame.2
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                if (DrawVideoTailFrame.this.f6do != null) {
                    DrawVideoTailFrame.this.f6do.onAdClicked();
                }
                c.a(DrawVideoTailFrame.this.mAdTemplate, 2, DrawVideoTailFrame.this.gA.getTouchCoords());
            }
        }));
    }

    public final void release() {
        KsAppDownloadListener ksAppDownloadListener;
        d dVar = this.mApkDownloadHelper;
        if (dVar == null || (ksAppDownloadListener = this.ed) == null) {
            return;
        }
        dVar.c(ksAppDownloadListener);
    }

    public void setAdBaseFrameLayout(AdBaseFrameLayout adBaseFrameLayout) {
        this.gA = adBaseFrameLayout;
    }

    public void setAdInteractionListener(KsDrawAd.AdInteractionListener adInteractionListener) {
        this.f6do = adInteractionListener;
    }

    public void setApkDownloadHelper(@Nullable d dVar) {
        this.mApkDownloadHelper = dVar;
    }

    public DrawVideoTailFrame(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        B(context);
    }

    public DrawVideoTailFrame(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        B(context);
    }
}
