package com.kwad.components.ad.draw.view;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.e.d.d;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends KSFrameLayout {
    private com.kwad.components.ad.draw.b.b dG;
    private boolean dH;
    private com.kwad.components.ad.draw.c.a dI;

    /* renamed from: do, reason: not valid java name */
    @Nullable
    private KsDrawAd.AdInteractionListener f4do;
    private com.kwad.sdk.core.j.b du;
    private boolean eK;
    private ImageView fS;
    private long fT;
    private View.OnClickListener fU;
    private l fV;
    private com.kwad.components.core.widget.a.c fn;
    private AdInfo mAdInfo;

    @NonNull
    private AdTemplate mAdTemplate;
    private Context mContext;
    private DetailVideoView mDetailVideoView;
    private Presenter mPresenter;
    private AdBaseFrameLayout mRootContainer;

    public b(@NonNull Context context) {
        super(context);
        this.dH = false;
        this.fU = new View.OnClickListener() { // from class: com.kwad.components.ad.draw.view.b.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.kwad.components.core.e.d.a.a(new a.C0705a(b.this.dG.mRootContainer.getContext()).aF(b.this.dG.mAdTemplate).b(b.this.dG.mApkDownloadHelper).as(false).aD(3).a(new a.b() { // from class: com.kwad.components.ad.draw.view.b.2.1
                    @Override // com.kwad.components.core.e.d.a.b
                    public final void onAdClicked() {
                        b.this.notifyAdClick();
                    }
                }));
                b.this.bG();
            }
        };
        this.fV = new m() { // from class: com.kwad.components.ad.draw.view.b.3
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayError(int i, int i2) {
                super.onMediaPlayError(i, i2);
                com.kwad.components.ad.draw.a.b.a(b.this.mAdTemplate, SystemClock.elapsedRealtime() - b.this.fT, "what : " + i + " extra : " + i2);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayPaused() {
                super.onMediaPlayPaused();
                b.this.fS.setVisibility(0);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                b.this.fS.setVisibility(8);
                com.kwad.components.ad.draw.a.b.a(b.this.mAdTemplate, SystemClock.elapsedRealtime() - b.this.fT);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlaying() {
                super.onMediaPlaying();
                b.this.fS.setVisibility(8);
            }
        };
        this.mContext = context;
        initView();
    }

    private com.kwad.components.ad.draw.b.b bC() {
        com.kwad.components.ad.draw.b.b bVar = new com.kwad.components.ad.draw.b.b();
        bVar.f1do = this.f4do;
        bVar.mRootContainer = this.mRootContainer;
        bVar.mAdTemplate = this.mAdTemplate;
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            bVar.mApkDownloadHelper = new d(this.mAdTemplate);
        }
        bVar.dI = this.dI;
        bVar.dL = new com.kwad.components.ad.draw.presenter.b.a(this.mAdTemplate);
        if (com.kwad.sdk.core.response.b.b.df(this.mAdTemplate)) {
            bVar.dM = new com.kwad.components.ad.l.b();
        }
        return bVar;
    }

    private Presenter bD() {
        Presenter presenter = new Presenter();
        presenter.a(new com.kwad.components.ad.draw.presenter.a.a());
        presenter.a(new com.kwad.components.ad.draw.presenter.b());
        presenter.a(new com.kwad.components.ad.draw.presenter.d());
        presenter.a(new com.kwad.components.ad.draw.presenter.c());
        presenter.a(new com.kwad.components.ad.draw.presenter.b.b());
        if (com.kwad.sdk.core.response.b.b.cS(this.mAdTemplate)) {
            presenter.a(new com.kwad.components.ad.draw.presenter.b.c());
        }
        presenter.a(new com.kwad.components.ad.draw.presenter.c.a());
        if (com.kwad.sdk.core.response.b.b.df(this.mAdTemplate)) {
            presenter.a(new com.kwad.components.ad.draw.presenter.c.b());
        }
        if (com.kwad.sdk.core.response.b.a.aT(this.mAdInfo)) {
            presenter.a(new com.kwad.components.ad.draw.presenter.a());
        }
        return presenter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bG() {
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            if (3 == com.kwad.sdk.core.response.b.a.bC(e.eM(this.dG.mAdTemplate))) {
                bH();
            }
        } else if (1 == com.kwad.sdk.core.response.b.a.bC(e.eM(this.dG.mAdTemplate))) {
            bH();
        }
    }

    private void bH() {
        this.dI.g(!this.eK);
        if (this.eK) {
            this.dI.resume();
        } else {
            this.dI.pause();
        }
        this.eK = !this.eK;
    }

    private void bI() {
        this.dG = bC();
        Presenter bD = bD();
        this.mPresenter = bD;
        bD.O(this.mRootContainer);
        this.mPresenter.q(this.dG);
        this.fn.a(this.du);
        this.fn.zZ();
        this.dI.bo();
        this.dI.b(this.fV);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bJ() {
        com.kwad.components.core.widget.a.c cVar = this.fn;
        if (cVar != null) {
            cVar.release();
        }
        com.kwad.components.ad.draw.c.a aVar = this.dI;
        if (aVar != null) {
            aVar.bq();
            this.dI.a(this.fV);
        }
        com.kwad.components.ad.draw.b.b bVar = this.dG;
        if (bVar != null) {
            bVar.release();
        }
        Presenter presenter = this.mPresenter;
        if (presenter != null) {
            presenter.destroy();
        }
    }

    private void initView() {
        com.kwad.sdk.wrapper.m.inflate(this.mContext, R.layout.ksad_draw_layout, this);
        AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) findViewById(R.id.ksad_root_container);
        this.mRootContainer = adBaseFrameLayout;
        this.fS = (ImageView) adBaseFrameLayout.findViewById(R.id.ksad_video_control_button);
        DetailVideoView detailVideoView = (DetailVideoView) this.mRootContainer.findViewById(R.id.ksad_video_player);
        this.mDetailVideoView = detailVideoView;
        detailVideoView.g(true, com.kwad.sdk.core.config.e.Kt());
        this.mDetailVideoView.setOnClickListener(this.fU);
        this.fS.setOnClickListener(this.fU);
        final WeakReference weakReference = new WeakReference(com.kwad.sdk.wrapper.m.getActivityFromContext(this.mContext));
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new com.kwad.sdk.core.c.d() { // from class: com.kwad.components.ad.draw.view.b.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            /* renamed from: onActivityDestroyed */
            public final void b(@NonNull Activity activity) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.equals(activity)) {
                    return;
                }
                b.this.bJ();
                com.kwad.sdk.core.c.b.LQ();
                com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdClick() {
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().f(this.dG.mRootContainer.getTouchCoords()).dS(85), (JSONObject) null);
        KsDrawAd.AdInteractionListener adInteractionListener = this.dG.f1do;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
        if (this.dH) {
            return;
        }
        AdTemplate adTemplate = this.mAdTemplate;
        com.kwad.components.ad.draw.a.c.b(adTemplate, 1, com.kwad.sdk.core.response.b.b.dA(adTemplate) ? 2 : 1);
        this.dH = true;
    }

    public final void bK() {
        com.kwad.components.ad.draw.c.a aVar = this.dI;
        if (aVar != null) {
            aVar.fs = false;
        }
    }

    public final void k(@NonNull AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
        this.mAdInfo = e.eM(adTemplate);
        this.fn = new com.kwad.components.ad.draw.b(this);
        com.kwad.components.ad.draw.a.b.g(this.mAdTemplate);
        this.fT = SystemClock.elapsedRealtime();
        this.dI = new com.kwad.components.ad.draw.c.a(this.mAdTemplate, this.fn, this.mDetailVideoView);
        bI();
    }

    public final void pause() {
        com.kwad.components.ad.draw.c.a aVar = this.dI;
        if (aVar == null || aVar.br()) {
            return;
        }
        com.kwad.components.ad.draw.c.a aVar2 = this.dI;
        aVar2.ft = 2;
        aVar2.g(true);
        this.dI.pause();
    }

    public final void play() {
        com.kwad.components.ad.draw.c.a aVar = this.dI;
        if (aVar == null || aVar.br()) {
            return;
        }
        com.kwad.components.ad.draw.c.a aVar2 = this.dI;
        aVar2.ft = 1;
        aVar2.g(false);
        this.dI.resume();
    }

    public final void setAdInteractionListener(KsDrawAd.AdInteractionListener adInteractionListener) {
        this.f4do = adInteractionListener;
    }

    public final void setPageExitListener(com.kwad.sdk.core.j.b bVar) {
        this.du = bVar;
    }

    public final void setVideoSound(boolean z) {
        com.kwad.components.ad.draw.c.a aVar = this.dI;
        if (aVar != null) {
            aVar.setVideoSound(z);
        }
    }
}
