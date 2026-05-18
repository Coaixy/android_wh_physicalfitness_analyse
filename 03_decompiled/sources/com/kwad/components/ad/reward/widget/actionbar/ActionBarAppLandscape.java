package com.kwad.components.ad.reward.widget.actionbar;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.widget.AppScoreView;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.d;
import com.kwad.sdk.widget.h;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ActionBarAppLandscape extends LinearLayout implements d {
    private AppScoreView Fm;
    private TextProgressBar Fn;
    private View Fo;
    private a Fp;
    private KsAppDownloadListener ed;
    private TextView el;
    private ImageView gD;
    private TextView gF;
    private TextView hM;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;

    public interface a {
        void P(boolean z);
    }

    public ActionBarAppLandscape(Context context) {
        this(context, null);
    }

    private KsAppDownloadListener getAppDownloadListener() {
        if (this.ed == null) {
            this.ed = new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppLandscape.1
                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    ActionBarAppLandscape.this.Fn.e(com.kwad.sdk.core.response.b.a.aI(ActionBarAppLandscape.this.mAdInfo), 0);
                    ActionBarAppLandscape.this.Fo.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    ActionBarAppLandscape.this.Fn.e(com.kwad.sdk.core.response.b.a.cF(ActionBarAppLandscape.this.mAdTemplate), 0);
                    ActionBarAppLandscape.this.Fo.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    ActionBarAppLandscape.this.Fn.e(com.kwad.sdk.core.response.b.a.aI(ActionBarAppLandscape.this.mAdInfo), 0);
                    ActionBarAppLandscape.this.Fo.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    ActionBarAppLandscape.this.Fn.e(com.kwad.sdk.core.response.b.a.af(ActionBarAppLandscape.this.mAdInfo), 0);
                    ActionBarAppLandscape.this.Fo.setVisibility(0);
                }

                @Override // com.kwad.sdk.core.download.a.a
                public final void onPaused(int i) {
                    ActionBarAppLandscape.this.Fn.e(com.kwad.sdk.core.response.b.a.ew(i), i);
                    ActionBarAppLandscape.this.Fo.setVisibility(8);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    ActionBarAppLandscape.this.Fn.e(com.kwad.sdk.core.response.b.a.ev(i), i);
                    ActionBarAppLandscape.this.Fo.setVisibility(8);
                }
            };
        }
        return this.ed;
    }

    private void initView() {
        m.inflate(getContext(), R.layout.ksad_video_actionbar_app_landscape, this);
        this.gD = (ImageView) findViewById(R.id.ksad_app_icon);
        this.el = (TextView) findViewById(R.id.ksad_app_title);
        this.hM = (TextView) findViewById(R.id.ksad_app_desc);
        this.Fm = (AppScoreView) findViewById(R.id.ksad_app_score);
        this.gF = (TextView) findViewById(R.id.ksad_app_download_count);
        TextProgressBar textProgressBar = (TextProgressBar) findViewById(R.id.ksad_app_download_btn);
        this.Fn = textProgressBar;
        textProgressBar.setTextDimen(com.kwad.sdk.c.a.a.a(getContext(), 16.0f));
        this.Fn.setTextColor(-1);
        this.Fo = findViewById(R.id.ksad_download_bar_cover);
    }

    private void lH() {
        float aE = com.kwad.sdk.core.response.b.a.aE(this.mAdInfo);
        boolean z = aE >= 3.0f;
        if (z) {
            this.Fm.setScore(aE);
            this.Fm.setVisibility(0);
        }
        String aD = com.kwad.sdk.core.response.b.a.aD(this.mAdInfo);
        boolean isEmpty = true ^ TextUtils.isEmpty(aD);
        if (isEmpty) {
            this.gF.setText(aD);
            this.gF.setVisibility(0);
        }
        if (isEmpty || z) {
            this.hM.setVisibility(8);
            return;
        }
        this.hM.setText(com.kwad.sdk.core.response.b.a.ay(this.mAdInfo));
        this.Fm.setVisibility(8);
        this.gF.setVisibility(8);
        this.hM.setVisibility(0);
    }

    public ActionBarAppLandscape(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void d(View view, final boolean z) {
        com.kwad.components.core.e.d.a.a(new a.C0705a(view.getContext()).aF(this.mAdTemplate).b(this.mApkDownloadHelper).as(view == this.Fn).aD(view == this.Fo ? 1 : 2).a(new a.b() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppLandscape.2
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                if (ActionBarAppLandscape.this.Fp != null) {
                    ActionBarAppLandscape.this.Fp.P(z);
                }
            }
        }));
    }

    public final void a(@NonNull AdTemplate adTemplate, @Nullable com.kwad.components.core.e.d.d dVar, a aVar) {
        this.mAdTemplate = adTemplate;
        AdInfo eM = e.eM(adTemplate);
        this.mAdInfo = eM;
        this.Fp = aVar;
        this.mApkDownloadHelper = dVar;
        KSImageLoader.loadAppIcon(this.gD, com.kwad.sdk.core.response.b.a.ct(eM), adTemplate, 12);
        this.el.setText(com.kwad.sdk.core.response.b.a.cq(this.mAdInfo));
        lH();
        this.Fn.e(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo), 0);
        com.kwad.components.core.e.d.d dVar2 = this.mApkDownloadHelper;
        if (dVar2 != null) {
            dVar2.b(getAppDownloadListener());
        }
        setClickable(true);
        new h(this, this);
        new h(this.Fo, this);
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        if (com.kwad.sdk.core.response.b.d.eB(this.mAdTemplate)) {
            d(view, false);
        }
    }

    public ActionBarAppLandscape(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        d(view, true);
    }
}
