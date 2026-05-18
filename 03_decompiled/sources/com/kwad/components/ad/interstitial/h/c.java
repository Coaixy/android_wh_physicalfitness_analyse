package com.kwad.components.ad.interstitial.h;

import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.interstitial.f.c;
import com.kwad.components.ad.interstitial.f.f;
import com.kwad.components.ad.interstitial.h.d;
import com.kwad.components.core.webview.tachikoma.f.g;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.m;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends a {
    private KsAdVideoPlayConfig bZ;
    protected KsInterstitialAd.AdInteractionListener kW;
    private com.kwad.components.ad.interstitial.d lc;
    protected AdInfo mAdInfo;

    @NonNull
    protected AdResultData mAdResultData;

    @NonNull
    protected AdTemplate mAdTemplate;
    private int mD;
    protected com.kwad.components.ad.interstitial.f.c mp;
    private boolean mt;
    private c.a mu;
    private g mw;

    @Nullable
    protected com.kwad.components.ad.interstitial.f.b oc;
    private boolean od;
    protected ViewGroup oe;

    public c(@NonNull Context context) {
        this(context, null);
    }

    private com.kwad.components.ad.interstitial.f.c fa() {
        com.kwad.components.ad.interstitial.f.c cVar = new com.kwad.components.ad.interstitial.f.c();
        cVar.a(this.mAdResultData);
        cVar.setAdTemplate(this.mAdTemplate);
        cVar.kW = this.kW;
        cVar.lc = this.lc;
        cVar.mApkDownloadHelper = new com.kwad.components.core.e.d.d(this.mAdTemplate);
        cVar.bZ = this.bZ;
        cVar.cx = new com.kwad.sdk.core.video.videoview.a(this.mContext);
        KSFrameLayout kSFrameLayout = (KSFrameLayout) this.oe.findViewById(R.id.ksad_container);
        cVar.gc = kSFrameLayout;
        com.kwad.components.ad.interstitial.g.b bVar = new com.kwad.components.ad.interstitial.g.b(kSFrameLayout, com.kwad.sdk.core.config.e.Js());
        cVar.kU = bVar;
        bVar.zZ();
        cVar.mD = this.mD;
        cVar.mt = this.mt;
        cVar.mu = this.mu;
        cVar.mw = this.mw;
        cVar.mq = a(this.mContext, com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate), cVar);
        return cVar;
    }

    @Override // com.kwad.components.ad.interstitial.h.a
    public final void dC() {
        com.kwad.components.ad.interstitial.f.b bVar = this.oc;
        if (bVar != null) {
            bVar.dT();
        }
    }

    @Override // com.kwad.components.ad.interstitial.h.a
    public final void dD() {
        com.kwad.components.ad.interstitial.f.b bVar = this.oc;
        if (bVar != null) {
            bVar.dU();
        }
    }

    @NonNull
    public final com.kwad.components.ad.interstitial.f.b fb() {
        com.kwad.components.ad.interstitial.f.b bVar = new com.kwad.components.ad.interstitial.f.b();
        if (this.od) {
            bVar.a(new com.kwad.components.ad.interstitial.f.a.b());
        } else {
            if (com.kwad.sdk.core.response.b.a.bg(this.mAdInfo)) {
                bVar.a(new f());
            }
            bVar.a(new com.kwad.components.ad.interstitial.f.g());
            bVar.a(new com.kwad.components.ad.interstitial.f.d());
            if (com.kwad.sdk.core.response.b.a.aT(this.mAdInfo)) {
                bVar.a(new com.kwad.components.ad.interstitial.f.a());
            }
            if (this.mp.M(getContext())) {
                bVar.a(new com.kwad.components.ad.interstitial.f.e());
            }
            try {
                if (this.lc.mStartRenderTime > 0) {
                    com.kwad.sdk.commercial.convert.d.b(com.kwad.sdk.core.response.b.e.eG(this.mp.mAdTemplate), 1, SystemClock.elapsedRealtime() - this.lc.mStartRenderTime);
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
        return bVar;
    }

    public final void fc() {
        com.kwad.components.ad.interstitial.f.c cVar = this.mp;
        if (cVar == null || !cVar.mB) {
            return;
        }
        cVar.dV();
    }

    public final void fd() {
        com.kwad.components.ad.interstitial.f.c cVar = this.mp;
        if (cVar != null) {
            if (this.od || cVar.mB) {
                cVar.dW();
            }
        }
    }

    public final void fe() {
        if (this.mp != null) {
            this.mp.a(new c.C0654c(this.mContext).l(true).M(1).n(true).L(2));
        }
    }

    public final boolean ff() {
        com.kwad.components.ad.interstitial.f.c cVar = this.mp;
        if (cVar != null) {
            return cVar.mC;
        }
        return false;
    }

    public final int getLayoutId() {
        return R.layout.ksad_interstitial;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.kwad.components.ad.interstitial.f.c cVar = this.mp;
        if (cVar != null) {
            cVar.release();
        }
        com.kwad.components.ad.interstitial.f.b bVar = this.oc;
        if (bVar != null) {
            bVar.destroy();
        }
    }

    public final void setAdAggregateClickActionListener(c.a aVar) {
        this.mu = aVar;
        com.kwad.components.ad.interstitial.f.c cVar = this.mp;
        if (cVar != null) {
            cVar.mu = aVar;
        }
    }

    @Override // com.kwad.components.ad.interstitial.h.a
    public final void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.kW = adInteractionListener;
        com.kwad.components.ad.interstitial.f.c cVar = this.mp;
        if (cVar != null) {
            cVar.kW = adInteractionListener;
        }
    }

    public final void setAggregateAdView(boolean z) {
        this.mt = z;
        com.kwad.components.ad.interstitial.f.c cVar = this.mp;
        if (cVar != null) {
            cVar.mt = z;
        }
    }

    public final void setAggregateShowTriggerType(int i) {
        this.mD = i;
        com.kwad.components.ad.interstitial.f.c cVar = this.mp;
        if (cVar != null) {
            cVar.mD = i;
        }
    }

    private c(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, null);
        this.mD = -1;
        this.mw = new g() { // from class: com.kwad.components.ad.interstitial.h.c.1
            @Override // com.kwad.components.core.webview.tachikoma.f.g
            public final void a(String str, long j, long j2, long j3) {
                c cVar = c.this;
                cVar.mp.mC = true;
                try {
                    if (cVar.lc.mStartRenderTime > 0) {
                        com.kwad.sdk.commercial.convert.d.b(com.kwad.sdk.core.response.b.e.eG(c.this.mp.mAdTemplate), 2, SystemClock.elapsedRealtime() - c.this.lc.mStartRenderTime);
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }

            @Override // com.kwad.components.core.webview.tachikoma.f.b
            public final void v(String str) {
                if ("tk_interstitial".equals(str)) {
                    c.a(c.this, false);
                    com.kwad.components.ad.interstitial.f.b bVar = c.this.oc;
                    if (bVar != null) {
                        bVar.nP();
                    }
                    c cVar = c.this;
                    cVar.oc = cVar.fb();
                    c cVar2 = c.this;
                    cVar2.oc.O(cVar2.oe);
                    c cVar3 = c.this;
                    cVar3.oc.q(cVar3.mp);
                }
            }
        };
        this.oe = (ViewGroup) m.inflate(context, getLayoutId(), this);
    }

    public static /* synthetic */ boolean a(c cVar, boolean z) {
        cVar.od = false;
        return false;
    }

    private d a(Context context, AdInfo adInfo, com.kwad.components.ad.interstitial.f.c cVar) {
        boolean a2 = com.kwad.components.ad.interstitial.f.c.a(this.mContext, adInfo);
        d.a aVar = new d.a();
        aVar.w(a2);
        aVar.x(!cVar.M(context) && com.kwad.components.ad.interstitial.b.b.dK());
        aVar.R(com.kwad.components.ad.interstitial.b.b.dL());
        aVar.y((com.kwad.sdk.core.response.b.a.ba(adInfo) && as.VD()) ? false : true);
        return new d(context, aVar);
    }

    @Override // com.kwad.components.ad.interstitial.h.a
    public final void a(@NonNull AdResultData adResultData, com.kwad.components.ad.interstitial.d dVar, @NonNull KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener, int i) {
        List<AdTemplate> adTemplateList = adResultData.getAdTemplateList();
        if (adTemplateList != null && i < adTemplateList.size()) {
            this.mAdTemplate = adTemplateList.get(i);
        } else {
            this.mAdTemplate = com.kwad.sdk.core.response.b.c.r(adResultData);
        }
        this.mAdResultData = com.kwad.sdk.core.response.b.c.a(adResultData, this.mAdTemplate);
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate);
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.realShowType = 2;
        this.bZ = ksAdVideoPlayConfig;
        this.lc = dVar;
        this.od = com.kwad.sdk.core.response.b.b.dE(adTemplate);
        this.kW = adInteractionListener;
        this.mp = fa();
        if (this.oc == null) {
            this.oc = fb();
        }
        this.oc.O(this.oe);
        this.oc.q(this.mp);
    }
}
