package com.kwad.components.ad.draw.view.playcard;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.draw.view.DrawDownloadProgressBar;
import com.kwad.components.ad.widget.AppScoreView;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.e.d.d;
import com.kwad.components.core.t.x;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DrawCardApp extends FrameLayout implements View.OnClickListener {
    private KsAppDownloadListener ed;
    private a gj;
    private ImageView gk;
    private ImageView gl;
    private TextView gm;
    private ViewGroup gn;
    private AppScoreView go;
    private TextView gp;
    private TextView gq;
    private KsLogoView gr;
    private DrawDownloadProgressBar gs;
    private ValueAnimator gt;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private d mApkDownloadHelper;
    private int mHeight;

    public interface a {
        void ba();

        void bb();
    }

    public DrawCardApp(Context context) {
        super(context);
        B(context);
    }

    private void B(Context context) {
        m.inflate(context, R.layout.ksad_draw_card_app, this);
        this.gk = (ImageView) findViewById(R.id.ksad_card_app_close);
        this.gl = (ImageView) findViewById(R.id.ksad_card_app_icon);
        this.gm = (TextView) findViewById(R.id.ksad_card_app_name);
        this.gn = (ViewGroup) findViewById(R.id.ksad_card_app_score_container);
        this.go = (AppScoreView) findViewById(R.id.ksad_card_app_score);
        this.gp = (TextView) findViewById(R.id.ksad_card_app_download_count);
        this.gq = (TextView) findViewById(R.id.ksad_card_app_desc);
        this.gr = (KsLogoView) findViewById(R.id.ksad_card_logo);
        DrawDownloadProgressBar drawDownloadProgressBar = (DrawDownloadProgressBar) findViewById(R.id.ksad_card_app_download_btn);
        this.gs = drawDownloadProgressBar;
        drawDownloadProgressBar.setTextSize(16);
        this.mHeight = com.kwad.sdk.c.a.a.a(context, 156.0f);
    }

    private void bU() {
        d(this.mHeight, 0);
    }

    private void bl() {
        ValueAnimator valueAnimator = this.gt;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.gt.cancel();
        }
    }

    private KsAppDownloadListener getAppDownloadListener() {
        if (this.ed == null) {
            this.ed = new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.ad.draw.view.playcard.DrawCardApp.1
                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    DrawCardApp.this.gs.e(com.kwad.sdk.core.response.b.a.aI(DrawCardApp.this.mAdInfo), DrawCardApp.this.gs.getMax());
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    DrawCardApp.this.gs.e(com.kwad.sdk.core.response.b.a.cF(DrawCardApp.this.mAdTemplate), DrawCardApp.this.gs.getMax());
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    DrawCardApp.this.gs.e(com.kwad.sdk.core.response.b.a.aI(DrawCardApp.this.mAdInfo), DrawCardApp.this.gs.getMax());
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    DrawCardApp.this.gs.e(com.kwad.sdk.core.response.b.a.af(DrawCardApp.this.mAdInfo), DrawCardApp.this.gs.getMax());
                }

                @Override // com.kwad.sdk.core.download.a.a
                public final void onPaused(int i) {
                    super.onPaused(i);
                    DrawCardApp.this.gs.e(com.kwad.sdk.core.response.b.a.Nq(), i);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    DrawCardApp.this.gs.e(i + "%", i);
                }
            };
        }
        return this.ed;
    }

    public final void bT() {
        d(0, this.mHeight);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != this.gk) {
            com.kwad.components.core.e.d.a.a(new a.C0705a(getContext()).aF(this.mAdTemplate).b(this.mApkDownloadHelper).as(view == this.gs).aD(view == this.gs ? 1 : 2).a(new a.b() { // from class: com.kwad.components.ad.draw.view.playcard.DrawCardApp.2
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    if (DrawCardApp.this.gj != null) {
                        DrawCardApp.this.gj.bb();
                    }
                }
            }));
            return;
        }
        bU();
        a aVar = this.gj;
        if (aVar != null) {
            aVar.ba();
        }
    }

    public final void release() {
        bl();
        this.mApkDownloadHelper = null;
    }

    private void d(int i, int i2) {
        bl();
        ValueAnimator b = x.b(this, i, i2);
        this.gt = b;
        b.setInterpolator(new DecelerateInterpolator(2.0f));
        this.gt.setDuration(300L);
        this.gt.start();
    }

    public final void a(@NonNull AdTemplate adTemplate, a aVar) {
        this.mAdTemplate = adTemplate;
        this.mAdInfo = e.eM(adTemplate);
        this.gj = aVar;
        this.mApkDownloadHelper = new d(this.mAdTemplate, getAppDownloadListener());
        KSImageLoader.loadAppIcon(this.gl, com.kwad.sdk.core.response.b.a.ct(this.mAdInfo), adTemplate, 11);
        this.gm.setText(com.kwad.sdk.core.response.b.a.az(this.mAdInfo));
        String aD = com.kwad.sdk.core.response.b.a.aD(this.mAdInfo);
        float aE = com.kwad.sdk.core.response.b.a.aE(this.mAdInfo);
        boolean z = aE >= 3.0f;
        if (z) {
            this.go.setScore(aE);
            this.go.setVisibility(0);
        }
        boolean z2 = !TextUtils.isEmpty(aD);
        if (z2) {
            this.gp.setText(aD);
            this.gp.setVisibility(0);
        }
        if (z || z2) {
            this.gn.setVisibility(0);
        } else {
            this.gn.setVisibility(8);
        }
        this.gr.bh(this.mAdTemplate);
        this.gq.setText(com.kwad.sdk.core.response.b.a.ay(this.mAdInfo));
        this.gk.setOnClickListener(this);
        this.gs.setOnClickListener(this);
        setOnClickListener(this);
    }

    public DrawCardApp(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        B(context);
    }

    public DrawCardApp(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        B(context);
    }
}
