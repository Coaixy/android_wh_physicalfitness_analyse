package com.kwad.components.ad.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.nativead.b.h;
import com.kwad.components.ad.nativead.b.i;
import com.kwad.components.ad.nativead.b.j;
import com.kwad.components.ad.nativead.b.k;
import com.kwad.components.ad.nativead.d;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.o;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.widget.l;
import com.kwad.sdk.wrapper.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends KSFrameLayout {
    private l eM;
    private com.kwad.components.core.widget.a.c fn;
    private AdTemplate mAdTemplate;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private DetailVideoView mDetailVideoView;
    private Presenter mPresenter;
    private KsNativeAd.VideoPlayListener oW;
    private KsAdVideoPlayConfig pA;
    private boolean pB;
    private boolean pC;
    private d.a pf;
    private AdBasePvFrameLayout pt;
    private com.kwad.components.ad.nativead.a.b py;
    public com.kwad.components.ad.nativead.d.a pz;

    public f(@NonNull Context context) {
        this(context, null);
    }

    private void B(Context context) {
        m.inflate(context, R.layout.ksad_native_video_layout, this);
        AdBasePvFrameLayout adBasePvFrameLayout = (AdBasePvFrameLayout) findViewById(R.id.ksad_root_container);
        this.pt = adBasePvFrameLayout;
        DetailVideoView detailVideoView = (DetailVideoView) adBasePvFrameLayout.findViewById(R.id.ksad_video_player);
        this.mDetailVideoView = detailVideoView;
        detailVideoView.setAd(true);
        this.fn = new g(getParent() == null ? this : (View) getParent());
    }

    private Presenter bD() {
        Presenter presenter = new Presenter();
        presenter.a(new com.kwad.components.ad.nativead.b.e());
        presenter.a(new com.kwad.components.ad.nativead.b.c());
        presenter.a(new i());
        presenter.a(new j());
        presenter.a(new com.kwad.components.ad.nativead.b.d());
        presenter.a(new com.kwad.components.ad.nativead.b.b());
        presenter.a(new k());
        presenter.a(new com.kwad.components.ad.nativead.b.a(this.pA));
        presenter.a(new com.kwad.components.ad.nativead.b.g());
        if (com.kwad.sdk.core.response.b.a.aJ(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate))) {
            presenter.a(new com.kwad.components.ad.nativead.b.f());
        } else {
            presenter.a(new h());
        }
        return presenter;
    }

    private com.kwad.components.ad.nativead.a.b fx() {
        com.kwad.components.ad.nativead.a.b bVar = new com.kwad.components.ad.nativead.a.b();
        bVar.pt = this.pt;
        AdTemplate adTemplate = this.mAdTemplate;
        bVar.mAdTemplate = adTemplate;
        bVar.pf = this.pf;
        bVar.oW = this.oW;
        if (com.kwad.sdk.core.response.b.a.aJ(com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
            com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
            if (dVar == null) {
                bVar.mApkDownloadHelper = new com.kwad.components.core.e.d.d(this.mAdTemplate);
            } else {
                dVar.pX();
                bVar.mApkDownloadHelper = this.mApkDownloadHelper;
            }
        }
        bVar.pF = this.pC;
        bVar.pE = this.pB;
        bVar.pz = this.pz;
        return bVar;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void ac() {
        super.ac();
        if (this.pz == null) {
            if (this.fn == null) {
                this.fn = new g(getParent() == null ? this : (View) getParent());
            }
            this.pz = new com.kwad.components.ad.nativead.d.a(this.mAdTemplate, this.fn, this.mDetailVideoView, this.pA);
        }
        this.py = fx();
        Presenter bD = bD();
        this.mPresenter = bD;
        bD.O(this.pt);
        this.mPresenter.q(this.py);
        com.kwad.components.core.widget.a.c cVar = this.fn;
        if (cVar != null) {
            cVar.zZ();
        }
        this.pz.bo();
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void ad() {
        super.ad();
        by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.nativead.f.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (f.this.fn != null) {
                    f.this.fn.release();
                }
                com.kwad.components.ad.nativead.d.a aVar = f.this.pz;
                if (aVar != null) {
                    aVar.bq();
                }
                if (f.this.py != null) {
                    f.this.py.release();
                }
                if (f.this.mPresenter != null) {
                    f.this.mPresenter.destroy();
                }
            }
        });
    }

    public final void g(int i, int i2) {
        if (i == 0) {
            this.pC = true;
        }
        if (i2 == 0) {
            this.pB = true;
        }
    }

    public final void setInnerAdInteractionListener(d.a aVar) {
        this.pf = aVar;
    }

    public final void setPlayState(int i) {
        com.kwad.components.ad.nativead.d.a aVar = this.pz;
        if (aVar != null) {
            aVar.V(i);
        }
    }

    public final void setVideoPlayListener(KsNativeAd.VideoPlayListener videoPlayListener) {
        this.oW = videoPlayListener;
    }

    private f(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, null, 0);
    }

    public final void a(@NonNull AdTemplate adTemplate, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        this.mAdTemplate = adTemplate;
        this.mApkDownloadHelper = dVar;
        this.pA = ksAdVideoPlayConfig;
        this.pt.setVisibleListener(this.eM);
    }

    private f(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.pB = false;
        this.pC = false;
        this.eM = new l() { // from class: com.kwad.components.ad.nativead.f.1
            @Override // com.kwad.sdk.widget.l
            public final void aT() {
                o.fp(f.this.mAdTemplate);
            }
        };
        B(context);
    }
}
