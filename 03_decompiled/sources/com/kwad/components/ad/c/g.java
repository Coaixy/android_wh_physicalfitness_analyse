package com.kwad.components.ad.c;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.core.request.j;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.core.request.model.a;
import com.kwad.components.core.t.t;
import com.kwad.sdk.api.KsBannerAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.AdVideoPreCacheConfig;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.l;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g {
    public static KsScene ca;

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static List<AdTemplate> a(SceneImpl sceneImpl, List<AdTemplate> list) {
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return arrayList;
        }
        for (AdTemplate adTemplate : list) {
            if (adTemplate != null) {
                if (adTemplate.mAdScene == null) {
                    adTemplate.mAdScene = sceneImpl;
                }
                AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
                if (1 == com.kwad.sdk.core.response.b.a.bi(eM)) {
                    arrayList.add(adTemplate);
                } else if (com.kwad.sdk.core.response.b.a.bh(eM)) {
                    arrayList.add(adTemplate);
                }
            }
        }
        return arrayList;
    }

    public static void loadBannerAd(KsScene ksScene, @NonNull final KsLoadManager.BannerAdListener bannerAdListener) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!l.Gq().Fw()) {
            com.kwad.sdk.core.d.c.e("KsAdBannerLoadManager", "loadBannerAd please init sdk first");
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.c.g.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    KsLoadManager.BannerAdListener.this.onError(com.kwad.sdk.core.network.e.aSq.errorCode, com.kwad.sdk.core.network.e.aSq.msg + "sdk not init");
                }
            });
            return;
        }
        ksScene.setAdNum(com.kwad.sdk.core.config.e.KA());
        ca = ksScene;
        final SceneImpl covert = SceneImpl.covert(ksScene);
        com.kwad.sdk.commercial.convert.e.c(covert);
        boolean b = t.wT().b(covert, "loadBannerAd");
        covert.setAdStyle(5);
        KsAdLoadManager.M().a(new a.C0736a().e(new ImpInfo(covert)).aZ(b).a(new j() { // from class: com.kwad.components.ad.c.g.3
            @Override // com.kwad.components.core.request.j
            @WorkerThread
            public final void ai() {
            }
        }).a(new com.kwad.components.core.request.d() { // from class: com.kwad.components.ad.c.g.2
            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.c
            public final void a(@NonNull AdResultData adResultData, boolean z) {
                List a2 = g.a(covert, adResultData.getAdTemplateList());
                if (a2.isEmpty()) {
                    onError(com.kwad.sdk.core.network.e.aSq.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? com.kwad.sdk.core.network.e.aSq.msg : adResultData.testErrorMsg);
                    com.kwad.sdk.utils.l.as("bannerAd_", "onBannerAdCacheFailed");
                    return;
                }
                AdVideoPreCacheConfig obtainVideoPreCacheConfig = AdResultData.obtainVideoPreCacheConfig(adResultData, com.kwad.sdk.core.config.e.FZ());
                final AdTemplate adTemplate = (AdTemplate) a2.get(0);
                new h(adResultData);
                com.kwad.sdk.commercial.convert.e.a(covert, a2.size());
                final h hVar = new h(adResultData);
                com.kwad.sdk.core.config.e.Kw();
                AdTemplate adTemplate2 = hVar.getAdTemplate();
                if (com.kwad.sdk.core.response.b.a.bh(com.kwad.sdk.core.response.b.e.eM(adTemplate2))) {
                    g.a(adTemplate, KsLoadManager.BannerAdListener.this, hVar, elapsedRealtime);
                } else {
                    com.kwad.components.ad.c.a.a.a(adTemplate2, obtainVideoPreCacheConfig, new com.kwad.components.ad.c.a.b() { // from class: com.kwad.components.ad.c.g.2.2
                        @Override // com.kwad.components.ad.c.a.b
                        public final void ag() {
                            com.kwad.sdk.core.d.c.d("KsAdBannerLoadManager", "loadFullScreenVideoAd startCacheVideo onCacheTargetSuccess");
                            AdTemplate adTemplate3 = adTemplate;
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            g.a(adTemplate3, KsLoadManager.BannerAdListener.this, hVar, elapsedRealtime);
                        }

                        @Override // com.kwad.components.ad.c.a.b
                        public final void ah() {
                            AdTemplate adTemplate3 = adTemplate;
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            g.a(adTemplate3, KsLoadManager.BannerAdListener.this, hVar, elapsedRealtime);
                        }
                    });
                }
                com.kwad.sdk.core.d.c.d("KsAdBannerLoadManager", "loadFullScreenVideoAd after cache");
            }

            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
            public final void onError(final int i, final String str) {
                if (i != com.kwad.sdk.core.network.e.aSq.errorCode) {
                    com.kwad.sdk.core.network.e eVar = com.kwad.sdk.core.network.e.aSl;
                }
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.c.g.2.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        KsLoadManager.BannerAdListener.this.onError(i, str);
                    }
                });
            }
        }).wc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(final AdTemplate adTemplate, final KsLoadManager.BannerAdListener bannerAdListener, final KsBannerAd ksBannerAd, final long j) {
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.c.g.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.utils.l.as("bannerAd_", "onBannerAdCacheSuccess");
                try {
                    com.kwad.sdk.commercial.convert.d.a(com.kwad.sdk.core.response.b.e.eG(AdTemplate.this), SystemClock.elapsedRealtime() - j, 2);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
                bannerAdListener.onBannerAdLoad(ksBannerAd);
            }
        });
    }
}
