package com.kwad.components.ad.splashscreen;

import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.kwad.components.ad.splashscreen.presenter.j;
import com.kwad.components.ad.splashscreen.presenter.k;
import com.kwad.components.ad.splashscreen.presenter.r;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.offline.api.tk.model.StyleTemplate;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.l;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.bx;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.core.n.d<h> implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener {
    private KsSplashScreenAd.SplashScreenAdInteractionListener Gb;
    private com.kwad.components.ad.splashscreen.e.d Gc;
    private com.kwad.sdk.core.j.b du;
    private AdInfo mAdInfo;
    private AdResultData mAdResultData;
    private SceneImpl mAdScene;
    private AdTemplate mAdTemplate;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private DetailVideoView mDetailVideoView;
    private boolean mPageDismissCalled;
    private AdBaseFrameLayout mRootContainer;
    private long mStartRenderTime;
    private KsVideoPlayConfig mVideoPlayConfig;

    private c(Context context, AdResultData adResultData) {
        super(context);
        this.mStartRenderTime = -1L;
        this.mAdResultData = adResultData;
        AdTemplate r = com.kwad.sdk.core.response.b.c.r(adResultData);
        this.mAdTemplate = r;
        this.mAdScene = r.mAdScene;
        to();
    }

    private static Presenter ae(AdTemplate adTemplate) {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        Presenter presenter = new Presenter();
        a(presenter, eM);
        if (h.af(adTemplate)) {
            presenter.a(new com.kwad.components.ad.splashscreen.presenter.playcard.a());
        } else {
            presenter.a(new j());
        }
        return presenter;
    }

    private int getSplashLayoutId() {
        return R.layout.ksad_splash_screen_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.n.d
    /* renamed from: lP, reason: merged with bridge method [inline-methods] */
    public h al() {
        com.kwad.components.ad.splashscreen.e.d dVar = new com.kwad.components.ad.splashscreen.e.d(this.oe, com.kwad.sdk.core.response.b.a.cL(this.mAdInfo));
        this.Gc = dVar;
        dVar.a(this.du);
        this.Gc.zZ();
        if (this.mVideoPlayConfig == null) {
            this.mVideoPlayConfig = new KsVideoPlayConfig.Builder().videoSoundEnable(this.mAdInfo.adSplashInfo.mute != 1).build();
        }
        h hVar = new h();
        hVar.a(this.mAdResultData);
        hVar.setSplashScreenAdListener(this.Gb);
        hVar.mRootContainer = this.mRootContainer;
        hVar.mAdScene = this.mAdScene;
        hVar.mVideoPlayConfig = this.mVideoPlayConfig;
        hVar.Gp = this.Gc;
        hVar.mApkDownloadHelper = this.mApkDownloadHelper;
        hVar.Go = c(this.mAdTemplate);
        hVar.mTimerHelper = new bx();
        hVar.mStartRenderTime = this.mStartRenderTime;
        if (com.kwad.sdk.core.response.b.a.bg(this.mAdInfo)) {
            com.kwad.components.ad.splashscreen.d.a aVar = new com.kwad.components.ad.splashscreen.d.a(this.mAdTemplate, this.mDetailVideoView, this.mVideoPlayConfig);
            hVar.Gn = aVar;
            hVar.Gp.a(aVar);
        }
        hVar.Gp.a(a(hVar));
        return hVar;
    }

    private void lQ() {
        com.kwad.sdk.a.a.c.Hh().Hk();
        if (this.mPageDismissCalled) {
            return;
        }
        this.mPageDismissCalled = true;
    }

    public static boolean o(@NonNull AdInfo adInfo) {
        AdInfo.AdSplashInfo adSplashInfo = adInfo.adSplashInfo;
        return adSplashInfo != null && adSplashInfo.fullScreenClickSwitch == 1;
    }

    @Override // com.kwad.components.core.n.d, com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        this.mStartRenderTime = SystemClock.elapsedRealtime();
        super.ac();
        post(new bi() { // from class: com.kwad.components.ad.splashscreen.c.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                AdTemplate adTemplate = c.this.mAdTemplate;
                AdInfo unused = c.this.mAdInfo;
                if (h.af(adTemplate) || ((h) c.this.aaN).Gn == null) {
                    return;
                }
                ((h) c.this.aaN).Gn.nB();
            }
        });
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|2|3|(2:5|(8:7|8|9|(2:15|(1:17))|19|(1:21)|22|23))|27|8|9|(4:11|13|15|(0))|19|(0)|22|23) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    @Override // com.kwad.components.core.n.d, com.kwad.sdk.widget.KSFrameLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ad() {
        /*
            r5 = this;
            super.ad()
            r0 = 0
            android.view.View r1 = r5.getRootView()     // Catch: java.lang.Throwable -> L46
            r2 = 1
            if (r1 == 0) goto L17
            android.view.View r1 = r5.getRootView()     // Catch: java.lang.Throwable -> L46
            int r1 = r1.getVisibility()     // Catch: java.lang.Throwable -> L46
            if (r1 != 0) goto L17
            r1 = r2
            goto L18
        L17:
            r1 = r0
        L18:
            android.view.View r3 = r5.getRootView()     // Catch: java.lang.Throwable -> L47
            if (r3 == 0) goto L47
            android.view.View r3 = r5.getRootView()     // Catch: java.lang.Throwable -> L47
            android.view.ViewParent r3 = r3.getParent()     // Catch: java.lang.Throwable -> L47
            if (r3 == 0) goto L47
            android.view.View r3 = r5.getRootView()     // Catch: java.lang.Throwable -> L47
            android.view.ViewParent r3 = r3.getParent()     // Catch: java.lang.Throwable -> L47
            boolean r3 = r3 instanceof android.view.View     // Catch: java.lang.Throwable -> L47
            if (r3 == 0) goto L47
            android.view.View r3 = r5.getRootView()     // Catch: java.lang.Throwable -> L47
            android.view.ViewParent r3 = r3.getParent()     // Catch: java.lang.Throwable -> L47
            android.view.View r3 = (android.view.View) r3     // Catch: java.lang.Throwable -> L47
            int r3 = r3.getVisibility()     // Catch: java.lang.Throwable -> L47
            if (r3 != 0) goto L47
            r0 = r2
            goto L47
        L46:
            r1 = r0
        L47:
            com.kwad.components.ad.splashscreen.monitor.b.mq()
            com.kwad.sdk.core.response.model.AdTemplate r2 = r5.mAdTemplate
            com.kwad.sdk.l r3 = com.kwad.sdk.l.Gq()
            long r3 = r3.GS()
            com.kwad.components.ad.splashscreen.monitor.b.a(r2, r3, r1, r0)
            com.kwad.components.core.e.d.d r0 = r5.mApkDownloadHelper
            if (r0 == 0) goto L64
            r1 = 0
            r0.setOnDismissListener(r1)
            com.kwad.components.core.e.d.d r0 = r5.mApkDownloadHelper
            r0.setOnShowListener(r1)
        L64:
            com.kwad.components.ad.splashscreen.e.d r0 = r5.Gc
            r0.Aa()
            r5.lQ()
            com.kwad.sdk.core.response.model.AdTemplate r0 = r5.mAdTemplate
            com.kwai.adclient.kscommerciallogger.model.BusinessType r0 = com.kwad.sdk.commercial.e.bw(r0)
            com.kwad.components.core.g.a.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.ad.splashscreen.c.ad():void");
    }

    @Override // com.kwad.components.core.n.d
    public final boolean aj() {
        return true;
    }

    @Override // com.kwad.components.core.n.d
    public final int getLayoutId() {
        return getSplashLayoutId();
    }

    @Override // com.kwad.components.core.n.d
    public final void initData() {
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        KsVideoPlayConfig build = new KsVideoPlayConfig.Builder().videoSoundEnable(this.mAdInfo.adSplashInfo.mute != 1).build();
        this.mVideoPlayConfig = build;
        this.mAdTemplate.mInitVoiceStatus = build.isVideoSoundEnable() ? 2 : 1;
        com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(this.mAdTemplate);
        this.mApkDownloadHelper = dVar;
        dVar.setOnDismissListener(this);
        this.mApkDownloadHelper.setOnShowListener(this);
    }

    @Override // com.kwad.components.core.n.d
    @NonNull
    public final Presenter onCreatePresenter() {
        getContext();
        return ae(this.mAdTemplate);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        boolean pu = dialogInterface instanceof com.kwad.components.core.e.c.b ? ((com.kwad.components.core.e.c.b) dialogInterface).pu() : false;
        try {
            KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
            if (splashScreenAdInteractionListener != null) {
                if (pu) {
                    splashScreenAdInteractionListener.onDownloadTipsDialogDismiss();
                } else {
                    splashScreenAdInteractionListener.onDownloadTipsDialogCancel();
                }
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        try {
            KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener = this.Gb;
            if (splashScreenAdInteractionListener != null) {
                splashScreenAdInteractionListener.onDownloadTipsDialogShow();
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    public final void setPageExitListener(com.kwad.sdk.core.j.b bVar) {
        this.du = bVar;
    }

    public final void setSplashScreenAdListener(KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        this.Gb = splashScreenAdInteractionListener;
        T t = this.aaN;
        if (t != 0) {
            ((h) t).setSplashScreenAdListener(splashScreenAdInteractionListener);
        }
    }

    public static c a(Context context, @NonNull AdResultData adResultData, boolean z, com.kwad.sdk.core.j.b bVar, KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        c cVar;
        AdTemplate r = com.kwad.sdk.core.response.b.c.r(adResultData);
        c cVar2 = null;
        try {
            r.showStartTime = SystemClock.elapsedRealtime();
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.al(r);
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.a(r, l.Gq().GS(), z);
            cVar = new c(m.wrapContextIfNeed(context), adResultData);
        } catch (Throwable th) {
            th = th;
        }
        try {
            cVar.setPageExitListener(bVar);
            cVar.setSplashScreenAdListener(splashScreenAdInteractionListener);
            return cVar;
        } catch (Throwable th2) {
            th = th2;
            cVar2 = cVar;
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.a(r, th.toString(), z);
            if (!l.Gq().Ft()) {
                throw th;
            }
            com.kwad.components.core.d.a.reportSdkCaughtException(th);
            return cVar2;
        }
    }

    private static StyleTemplate c(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = com.kwad.sdk.core.response.b.b.s(adTemplate, com.kwad.sdk.core.response.b.b.eh(adTemplate));
        StyleTemplate styleTemplate = new StyleTemplate();
        if (s != null) {
            styleTemplate.templateId = s.templateId;
            styleTemplate.templateMd5 = s.templateMd5;
            styleTemplate.templateUrl = s.templateUrl;
            styleTemplate.templateVersionCode = (int) s.templateVersionCode;
        }
        return styleTemplate;
    }

    private com.kwad.sdk.core.j.c a(final h hVar) {
        return new com.kwad.sdk.core.j.c() { // from class: com.kwad.components.ad.splashscreen.c.1
            @Override // com.kwad.sdk.core.j.c
            public final void bt() {
                bx bxVar = hVar.mTimerHelper;
                if (bxVar != null) {
                    bxVar.WV();
                }
            }

            @Override // com.kwad.sdk.core.j.c
            public final void bu() {
                bx bxVar = hVar.mTimerHelper;
                if (bxVar != null) {
                    bxVar.WW();
                }
            }
        };
    }

    @Override // com.kwad.components.core.n.d
    public final void a(@NonNull ViewGroup viewGroup) {
        this.mRootContainer = (AdBaseFrameLayout) this.oe.findViewById(R.id.ksad_splash_root_container);
        DetailVideoView detailVideoView = (DetailVideoView) this.oe.findViewById(R.id.ksad_splash_video_player);
        this.mDetailVideoView = detailVideoView;
        detailVideoView.setAd(true);
        this.mDetailVideoView.setVisibility(8);
        this.mRootContainer.findViewById(R.id.splash_play_card_view).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.c.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (com.kwad.sdk.c.a.a.HS() || !c.o(c.this.mAdInfo) || c.this.aaN == null) {
                    return;
                }
                ((h) c.this.aaN).c(1, view.getContext(), 53, 2);
            }
        });
    }

    private static void a(Presenter presenter, AdInfo adInfo) {
        presenter.a(new k());
        presenter.a(new r());
        if (h.s(adInfo)) {
            presenter.a(new com.kwad.components.ad.splashscreen.presenter.endcard.f());
        }
    }
}
