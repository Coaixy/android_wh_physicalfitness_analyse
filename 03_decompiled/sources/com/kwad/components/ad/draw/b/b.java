package com.kwad.components.ad.draw.b;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.e.d.d;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.core.adlog.c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.service.ServiceProvider;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.sdk.mvp.a {
    private boolean dH;

    @Nullable
    public com.kwad.components.ad.draw.c.a dI;

    @Nullable
    public IAdLivePlayModule dJ;

    @Nullable
    public IAdLiveOfflineView dK;

    @NonNull
    public com.kwad.components.ad.draw.presenter.b.a dL;

    @Nullable
    public com.kwad.components.ad.l.b dM;

    /* renamed from: do, reason: not valid java name */
    @Nullable
    public KsDrawAd.AdInteractionListener f1do;

    @Nullable
    public d mApkDownloadHelper;

    @NonNull
    public AdBaseFrameLayout mRootContainer;

    @Override // com.kwad.sdk.mvp.a
    public final void release() {
        d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            dVar.clear();
        }
        IAdLivePlayModule iAdLivePlayModule = this.dJ;
        if (iAdLivePlayModule != null) {
            iAdLivePlayModule.release();
            this.dJ = null;
        }
        IAdLiveOfflineView iAdLiveOfflineView = this.dK;
        if (iAdLiveOfflineView != null) {
            iAdLiveOfflineView.onDestroy();
            this.dK = null;
        }
        com.kwad.components.ad.draw.c.a aVar = this.dI;
        if (aVar != null) {
            aVar.release();
        }
    }

    public final void a(int i, Context context, final int i2, int i3) {
        a.C0705a aD = new a.C0705a(context).aF(this.mAdTemplate).b(this.mApkDownloadHelper).as(false).aD(i3);
        IAdLivePlayModule iAdLivePlayModule = this.dJ;
        com.kwad.components.core.e.d.a.a(aD.A(iAdLivePlayModule == null ? 0L : iAdLivePlayModule.getPlayDuration()).aA(true).aC(i2).aB(i).a(new a.b() { // from class: com.kwad.components.ad.draw.b.b.1
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                try {
                    b.this.a(i2, null);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, com.kwad.sdk.core.adlog.c.b bVar) {
        if (bVar == null) {
            bVar = new com.kwad.sdk.core.adlog.c.b();
        }
        bVar.dS(i);
        bVar.f(this.mRootContainer.getTouchCoords());
        c.a(this.mAdTemplate, bVar, (JSONObject) null);
        KsDrawAd.AdInteractionListener adInteractionListener = this.f1do;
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
}
