package com.kwad.components.ad.draw.view;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.kwad.components.ad.draw.presenter.livecard.KsLiveAuthorView;
import com.kwad.components.core.l.a;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.components.d;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bx;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.m;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends KSFrameLayout implements View.OnClickListener {
    private List<Integer> cr;
    private com.kwad.components.ad.draw.b.b dG;
    private IAdLivePlayModule dJ;

    /* renamed from: do, reason: not valid java name */
    private KsDrawAd.AdInteractionListener f3do;
    private com.kwad.sdk.core.j.b du;
    private final AdLivePlayStateListener eo;
    private KsLiveAuthorView fA;
    private TextView fB;
    private TextView fC;
    private TextView fD;
    private KsLogoView fE;
    private View fF;
    private ViewGroup fG;
    private String fH;
    private KsLogoView fI;
    private KSFrameLayout fJ;
    private a.b fK;
    private int fL;
    private View fM;
    private long fN;
    private boolean fO;
    private Runnable fP;
    private com.kwad.components.core.widget.a.c fn;
    private boolean fq;
    private final com.kwad.sdk.core.j.c fv;
    private IAdLiveOfflineView fx;
    private com.kwad.components.core.offline.a.c.a fy;
    private boolean fz;
    private AdInfo mAdInfo;

    @NonNull
    private AdTemplate mAdTemplate;
    private Context mContext;
    private Presenter mPresenter;
    private AdBaseFrameLayout mRootContainer;
    private bx mTimerHelper;

    public a(@NonNull Context context, @NonNull AdTemplate adTemplate) {
        super(context);
        this.fL = -1;
        this.fv = new com.kwad.sdk.core.j.c() { // from class: com.kwad.components.ad.draw.view.a.2
            @Override // com.kwad.sdk.core.j.c
            public final void bt() {
                try {
                    a.this.fO = true;
                    if (a.this.dJ == null) {
                        a aVar = a.this;
                        aVar.dJ = aVar.bA();
                    }
                    com.kwad.components.core.l.a.tl().a(a.this.getCurrentVoiceItem());
                    a.this.dJ.onResume();
                    a.this.getTimerHelper().startTiming();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                }
            }

            @Override // com.kwad.sdk.core.j.c
            public final void bu() {
                if (a.this.fO) {
                    if (a.this.dJ != null) {
                        a.this.dJ.onPause();
                    }
                    com.kwad.components.core.l.a.tl().c(a.this.fK);
                    a.this.fO = false;
                }
            }
        };
        this.fP = new Runnable() { // from class: com.kwad.components.ad.draw.view.a.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    com.kwad.sdk.c.a.a.a(a.this.fC, a.this.fH, KsLogoView.a(a.this.fI));
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(e);
                    a.this.fC.setText(a.this.fH);
                    a.this.fC.setVisibility(0);
                }
            }
        };
        this.eo = new AdLivePlayStateListenerAdapter() { // from class: com.kwad.components.ad.draw.view.a.5
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayEnd() {
                super.onLivePlayEnd();
                com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                a.C0779a c0779a = new a.C0779a();
                bVar.eb(24);
                bVar.b(c0779a);
                com.kwad.components.core.t.b.wE().a(a.this.mAdTemplate, null, bVar);
                a.this.fG.setVisibility(8);
                a.this.fM.setVisibility(0);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayPause() {
                super.onLivePlayPause();
                if (com.kwad.sdk.core.response.b.a.cX(a.this.mAdInfo)) {
                    com.kwad.sdk.core.adlog.c.p(a.this.mAdTemplate, (int) Math.ceil(a.this.getTimerHelper().getTime() / 1000.0f));
                }
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayProgress(long j) {
                super.onLivePlayProgress(j);
                a.this.c(j);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayResume() {
                super.onLivePlayResume();
                com.kwad.components.core.l.a.tl().a(a.this.getCurrentVoiceItem());
                a.this.dJ.setAudioEnabled(a.this.isVideoSoundEnable(), false);
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayStart() {
                super.onLivePlayStart();
                if (!a.this.mAdTemplate.mPvReported && a.this.dG != null && a.this.dG.f1do != null) {
                    a.this.dG.f1do.onAdShow();
                    com.kwad.components.ad.draw.a.c.a(a.this.mAdTemplate, 1, com.kwad.sdk.core.response.b.b.dA(a.this.mAdTemplate) ? 2 : 1);
                    com.kwad.components.ad.draw.a.b.a(a.this.mAdTemplate, SystemClock.elapsedRealtime() - a.this.fN);
                }
                com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
                bVar.b(new a.C0779a());
                com.kwad.components.core.t.b.wE().a(a.this.mAdTemplate, null, bVar);
                com.kwad.sdk.core.adlog.c.f(a.this.mAdTemplate, null);
                com.kwad.components.core.l.a.tl().a(a.this.getCurrentVoiceItem());
                a.this.dJ.setAudioEnabled(a.this.isVideoSoundEnable(), false);
                a.this.fG.setVisibility(0);
                a.this.fM.setVisibility(8);
            }
        };
        this.mContext = context;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = e.eM(adTemplate);
        this.fy = (com.kwad.components.core.offline.a.c.a) d.f(com.kwad.components.core.offline.a.c.a.class);
        final WeakReference weakReference = new WeakReference(m.getActivityFromContext(this.mContext));
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new com.kwad.sdk.core.c.d() { // from class: com.kwad.components.ad.draw.view.a.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            /* renamed from: onActivityDestroyed */
            public final void b(@NonNull Activity activity) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.equals(activity)) {
                    return;
                }
                a.this.bB();
                com.kwad.sdk.core.c.b.LQ();
                com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this);
            }
        });
        initView();
        bx();
        bw();
        bv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IAdLivePlayModule bA() {
        IAdLivePlayModule iAdLivePlayModule;
        try {
            iAdLivePlayModule = this.dJ;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        if (iAdLivePlayModule != null) {
            return iAdLivePlayModule;
        }
        com.kwad.components.core.offline.a.c.a aVar = this.fy;
        if (aVar != null && aVar.tt() && com.kwad.sdk.core.response.b.a.cW(e.eM(this.mAdTemplate))) {
            IAdLiveOfflineView a2 = com.kwad.components.ad.j.c.a(this.fy, this.mContext, com.kwad.sdk.core.response.b.a.bk(this.mAdInfo) == 8 ? 1 : 0);
            this.fx = a2;
            if (a2 == null) {
                return null;
            }
            IAdLivePlayModule adLivePlayModule = this.fy.getAdLivePlayModule(a2, ServiceProvider.getSDKConfig().appId, String.valueOf(com.kwad.sdk.core.response.b.a.cu(this.mAdInfo)), com.kwad.sdk.core.response.b.a.cv(this.mAdInfo), com.kwad.sdk.core.response.b.a.cw(this.mAdInfo), e.eG(this.mAdTemplate));
            adLivePlayModule.setAudioEnabled(isVideoSoundEnable(), false);
            adLivePlayModule.registerAdLivePlayStateListener(this.eo);
            View view = this.fx.getView();
            if (this.fJ.getTag() != null) {
                KSFrameLayout kSFrameLayout = this.fJ;
                kSFrameLayout.removeView((View) kSFrameLayout.getTag());
                this.fJ.setTag(null);
            }
            this.fJ.addView(view);
            this.fJ.setTag(view);
            return adLivePlayModule;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bB() {
        com.kwad.components.core.widget.a.c cVar = this.fn;
        if (cVar != null) {
            cVar.release();
        }
        com.kwad.components.ad.draw.b.b bVar = this.dG;
        if (bVar != null) {
            bVar.release();
        }
        if (this.dJ != null) {
            this.dJ = null;
        }
        if (this.fx != null) {
            this.fx = null;
        }
        Presenter presenter = this.mPresenter;
        if (presenter != null) {
            presenter.destroy();
        }
        com.kwad.components.core.l.a.tl().c(this.fK);
    }

    private com.kwad.components.ad.draw.b.b bC() {
        com.kwad.components.ad.draw.b.b bVar = new com.kwad.components.ad.draw.b.b();
        bVar.f1do = this.f3do;
        bVar.mRootContainer = this.mRootContainer;
        bVar.mAdTemplate = this.mAdTemplate;
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo) && bVar.mApkDownloadHelper == null) {
            bVar.mApkDownloadHelper = new com.kwad.components.core.e.d.d(this.mAdTemplate);
        }
        if (this.dJ == null) {
            this.dJ = bA();
        }
        bVar.dJ = this.dJ;
        bVar.dK = this.fx;
        bVar.dL = new com.kwad.components.ad.draw.presenter.b.a(this.mAdTemplate);
        return bVar;
    }

    private static Presenter bD() {
        Presenter presenter = new Presenter();
        presenter.a(new com.kwad.components.ad.draw.presenter.b());
        presenter.a(new com.kwad.components.ad.draw.presenter.livecard.b());
        presenter.a(new com.kwad.components.ad.draw.presenter.livecard.a());
        return presenter;
    }

    private void bv() {
        this.fG.setOnClickListener(this);
        this.fD.setOnClickListener(this);
        this.fA.setOnClickListener(this);
        this.fC.setOnClickListener(this);
        this.fB.setOnClickListener(this);
        this.mRootContainer.setOnClickListener(this);
    }

    private void bw() {
        try {
            ViewGroup viewGroup = this.fG;
            if (viewGroup == null) {
                return;
            }
            this.fA = (KsLiveAuthorView) viewGroup.findViewById(R.id.ksad_live_author_icon);
            this.fB = (TextView) this.fG.findViewById(R.id.kwad_actionbar_title);
            this.fC = (TextView) this.fG.findViewById(R.id.kwad_actionbar_des_text);
            this.fD = (TextView) this.fG.findViewById(R.id.ksad_live_actionbar_btn);
            this.fE = (KsLogoView) this.fG.findViewById(R.id.ksad_draw_live_kwai_logo);
            if (this.fz) {
                return;
            }
            this.fF = this.fG.findViewById(R.id.ksad_draw_origin_live_relative);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void bx() {
        if (this.mRootContainer == null) {
            return;
        }
        if (8 == com.kwad.sdk.core.response.b.a.bk(this.mAdInfo)) {
            this.fG = (ViewGroup) ((ViewStub) this.mRootContainer.findViewById(R.id.ksad_draw_live_shop_stub)).inflate();
            this.fz = true;
        } else {
            this.fG = (ViewGroup) ((ViewStub) this.mRootContainer.findViewById(R.id.ksad_draw_live_base_stub)).inflate();
            this.fz = false;
        }
        this.fG.setVisibility(4);
    }

    private void bz() {
        this.fB.setText(com.kwad.sdk.core.response.b.a.cq(this.mAdInfo));
        com.kwad.components.core.widget.e eVar = new com.kwad.components.core.widget.e();
        this.fA.setVisibility(0);
        this.fA.j(this.mAdTemplate);
        this.fA.a(eVar);
        this.fD.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
        if (com.kwad.sdk.core.response.b.a.bk(this.mAdInfo) == 8) {
            this.fE.setVisibility(0);
            this.fE.bh(this.mAdTemplate);
            this.fC.setText(com.kwad.sdk.core.response.b.a.ay(this.mAdInfo));
        } else {
            this.fH = com.kwad.sdk.core.response.b.a.ay(this.mAdInfo);
            KsLogoView ksLogoView = new KsLogoView(this.fG.getContext(), false);
            this.fI = ksLogoView;
            ksLogoView.setLogoLoadFinishListener(new KsLogoView.a() { // from class: com.kwad.components.ad.draw.view.a.3
                @Override // com.kwad.components.core.widget.KsLogoView.a
                public final void bE() {
                    a.this.fC.post(a.this.fP);
                }
            });
            this.fI.bh(this.mAdTemplate);
            this.fE.setVisibility(8);
        }
        com.kwad.components.ad.draw.a.b.g(this.mAdTemplate);
        this.fN = SystemClock.elapsedRealtime();
        this.dG = bC();
        Presenter bD = bD();
        this.mPresenter = bD;
        bD.O(this.mRootContainer);
        this.mPresenter.q(this.dG);
        this.fn.a(this.du);
        this.fn.a(this.fv);
        this.fn.zZ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a.b getCurrentVoiceItem() {
        if (this.fK == null) {
            this.fK = new a.b(new a.c() { // from class: com.kwad.components.ad.draw.view.a.6
                @Override // com.kwad.components.core.l.a.c
                public final void bF() {
                    if (a.this.dJ == null) {
                        a aVar = a.this;
                        aVar.dJ = aVar.bA();
                    }
                    if (a.this.dJ != null) {
                        a.this.dJ.setAudioEnabled(a.this.isVideoSoundEnable(), false);
                    }
                }
            });
        }
        return this.fK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public bx getTimerHelper() {
        if (this.mTimerHelper == null) {
            bx bxVar = new bx();
            this.mTimerHelper = bxVar;
            bxVar.startTiming();
        }
        return this.mTimerHelper;
    }

    private void initView() {
        m.a(this.mContext, R.layout.ksad_draw_ad_live_layout, this, true);
        AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) findViewById(R.id.ksad_root_live_container);
        this.mRootContainer = adBaseFrameLayout;
        this.fJ = (KSFrameLayout) adBaseFrameLayout.findViewById(R.id.ksad_draw_video_container);
        this.fM = this.mRootContainer.findViewById(R.id.ksad_draw_live_frame_bg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isVideoSoundEnable() {
        return this.fL == 1 ? !this.fq : !com.kwad.sdk.core.response.b.a.cg(e.eM(this.mAdTemplate));
    }

    public final void by() {
        this.fn = new com.kwad.components.ad.draw.b(this);
        this.cr = com.kwad.sdk.core.response.b.a.bt(this.mAdInfo);
        bz();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.fD)) {
            this.dG.a(1, view.getContext(), 29, 1);
            return;
        }
        if (view.equals(this.fA)) {
            this.dG.a(1, view.getContext(), 30, 2);
            return;
        }
        if (view.equals(this.fC)) {
            this.dG.a(1, view.getContext(), 32, 2);
            return;
        }
        if (view.equals(this.fB)) {
            this.dG.a(1, view.getContext(), 31, 2);
            return;
        }
        if (view.equals(this.fG)) {
            this.dG.a(1, view.getContext(), 53, 2);
        } else if (view.equals(this.mRootContainer) || view.equals(this.fJ)) {
            this.dG.a(1, view.getContext(), 85, 3);
        }
    }

    public final void setAdInteractionListener(KsDrawAd.AdInteractionListener adInteractionListener) {
        this.f3do = adInteractionListener;
    }

    public final void setPageExitListener(com.kwad.sdk.core.j.b bVar) {
        this.du = bVar;
    }

    public final void setVideoSound(boolean z) {
        IAdLivePlayModule iAdLivePlayModule = this.dJ;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.setAudioEnabled(z, false);
        }
        this.fq = !z;
        this.fL = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(long j) {
        int ceil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.cr;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.cr.iterator();
        while (it.hasNext()) {
            if (ceil >= it.next().intValue()) {
                com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, ceil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }
}
