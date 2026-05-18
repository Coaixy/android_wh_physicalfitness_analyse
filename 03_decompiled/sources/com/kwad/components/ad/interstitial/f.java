package com.kwad.components.ad.interstitial;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.core.request.model.a;
import com.kwad.components.core.t.t;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.l;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    public static void loadInterstitialAd(@NonNull KsScene ksScene, @NonNull final KsLoadManager.InterstitialAdListener interstitialAdListener) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!l.Gq().Fw()) {
            com.kwad.sdk.core.d.c.e("KsAdInterstitialLoadManager", "loadInterstitialAd please init sdk first");
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.interstitial.f.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    KsLoadManager.InterstitialAdListener.this.onError(com.kwad.sdk.core.network.e.aSq.errorCode, com.kwad.sdk.core.network.e.aSq.msg + "sdk not init");
                }
            });
            return;
        }
        final SceneImpl covert = SceneImpl.covert(ksScene);
        com.kwad.sdk.commercial.convert.e.c(covert);
        boolean b = t.wT().b(covert, "loadInterstitialAd");
        final long elapsedRealtime2 = SystemClock.elapsedRealtime();
        covert.setAdStyle(23);
        com.kwad.components.ad.interstitial.report.c.eU().m(covert.getPosId());
        KsAdLoadManager.M().a(new a.C0736a().e(new ImpInfo(covert)).aZ(b).a(new com.kwad.components.core.request.d() { // from class: com.kwad.components.ad.interstitial.f.2
            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.c
            public final void a(@NonNull AdResultData adResultData, boolean z) {
                final List<AdTemplate> adTemplateList = adResultData.getAdTemplateList();
                if (adTemplateList.isEmpty()) {
                    onError(com.kwad.sdk.core.network.e.aSq.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? com.kwad.sdk.core.network.e.aSq.msg : adResultData.testErrorMsg);
                    com.kwad.sdk.utils.l.as("insertAd_", "onInterstitialAdCacheFailed");
                    return;
                }
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.interstitial.f.2.2
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        try {
                            interstitialAdListener.onRequestResult(adTemplateList.size());
                        } catch (Throwable th) {
                            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                        }
                    }
                });
                try {
                    if (com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.d.a.class) != null) {
                        com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.d.a.class);
                        adTemplateList.get(0);
                        com.kwad.sdk.core.response.b.e.eM(adTemplateList.get(0));
                    }
                } catch (Exception unused) {
                }
                com.kwad.components.ad.interstitial.report.c.eU().a(adTemplateList.get(0), z);
                com.kwad.sdk.commercial.convert.e.a(SceneImpl.this, adTemplateList.size());
                SystemClock.elapsedRealtime();
                final ArrayList arrayList = new ArrayList();
                if (com.kwad.sdk.core.response.b.c.u(adResultData)) {
                    ArrayList arrayList2 = new ArrayList();
                    for (AdTemplate adTemplate : adTemplateList) {
                        if (adTemplate != null) {
                            if (adTemplate.mAdScene == null) {
                                adTemplate.mAdScene = SceneImpl.this;
                            }
                            String M = com.kwad.sdk.core.response.b.a.M(com.kwad.sdk.core.response.b.e.eM(adTemplate));
                            if (!com.kwad.sdk.core.response.b.b.dE(adTemplate)) {
                                com.kwad.components.ad.interstitial.report.realtime.a.eY();
                                com.kwad.components.ad.interstitial.report.realtime.a.F(adTemplate);
                            }
                            if (TextUtils.isEmpty(M)) {
                                arrayList2.add(adTemplate);
                            } else {
                                boolean s = com.kwad.components.ad.interstitial.a.a.s(adTemplate);
                                if (com.kwad.sdk.core.config.e.Jl() || s) {
                                    arrayList2.add(adTemplate);
                                }
                            }
                        }
                    }
                    adResultData.setAdTemplateList(arrayList2);
                    arrayList.add(e.f(adResultData));
                } else {
                    for (AdTemplate adTemplate2 : adTemplateList) {
                        if (adTemplate2 != null) {
                            if (adTemplate2.mAdScene == null) {
                                adTemplate2.mAdScene = SceneImpl.this;
                            }
                            String M2 = com.kwad.sdk.core.response.b.a.M(com.kwad.sdk.core.response.b.e.eM(adTemplate2));
                            if (!com.kwad.sdk.core.response.b.b.dE(adTemplate2)) {
                                com.kwad.components.ad.interstitial.report.realtime.a.eY();
                                com.kwad.components.ad.interstitial.report.realtime.a.F(adTemplate2);
                            }
                            AdResultData a2 = com.kwad.sdk.core.response.b.c.a(adResultData, adTemplate2);
                            if (TextUtils.isEmpty(M2)) {
                                arrayList.add(e.f(a2));
                            } else {
                                boolean s2 = com.kwad.components.ad.interstitial.a.a.s(adTemplate2);
                                if (com.kwad.sdk.core.config.e.Jl() || s2) {
                                    arrayList.add(e.f(a2));
                                }
                            }
                        }
                    }
                }
                if (arrayList.size() != 0) {
                    com.kwad.components.ad.interstitial.report.c.eU().b(adTemplateList.get(0), z);
                    by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.interstitial.f.2.3
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            KsAdLoadManager.M().b(arrayList);
                            com.kwad.sdk.utils.l.as("insertAd_", "onInterstitialAdCacheSuccess");
                            try {
                                com.kwad.sdk.commercial.convert.d.a(SceneImpl.this.adStyle, SystemClock.elapsedRealtime() - elapsedRealtime, 2);
                            } catch (Throwable th) {
                                ServiceProvider.reportSdkCaughtException(th);
                            }
                            interstitialAdListener.onInterstitialAdLoad(arrayList);
                        }
                    });
                } else {
                    onError(com.kwad.sdk.core.network.e.aSq.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? com.kwad.sdk.core.network.e.aSq.msg : adResultData.testErrorMsg);
                    com.kwad.components.ad.interstitial.report.realtime.a.eY();
                    com.kwad.components.ad.interstitial.report.realtime.a.a(com.kwad.sdk.core.network.e.aSq);
                    com.kwad.sdk.utils.l.as("insertAd_", "onInterstitialAdCacheFailed");
                }
            }

            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
            public final void onError(final int i, final String str) {
                com.kwad.components.ad.interstitial.report.c.eU().a(i, str, SceneImpl.this.getPosId());
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.interstitial.f.2.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        interstitialAdListener.onError(i, str);
                    }
                });
            }
        }).wc());
    }
}
