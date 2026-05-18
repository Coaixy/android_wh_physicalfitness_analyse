package com.kwad.components.ad.reward.g;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.ad.reward.KsRewardVideoAdControl;
import com.kwad.components.ad.reward.monitor.d;
import com.kwad.components.core.request.j;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.core.request.model.a;
import com.kwad.components.core.t.t;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.commercial.convert.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.AdVideoPreCacheConfig;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ab;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.l;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    public static void a(KsScene ksScene, @NonNull final c cVar) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final SceneImpl covert = SceneImpl.covert(ksScene);
        e.c(covert);
        d.a(true, covert.getPosId());
        boolean b = t.wT().b(covert, "loadRewardVideoAd");
        covert.setAdStyle(2);
        KsAdLoadManager.M().a(new a.C0736a().e(new ImpInfo(covert)).aZ(b).a(new j() { // from class: com.kwad.components.ad.reward.g.b.2
            @Override // com.kwad.components.core.request.j
            @WorkerThread
            public final void ai() {
                d.b(true, SceneImpl.this.posId);
            }
        }).a(new com.kwad.components.core.request.e() { // from class: com.kwad.components.ad.reward.g.b.1
            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
            public final void onError(final int i, final String str) {
                d.a(true, i, str, SceneImpl.this.getPosId());
                if (i != com.kwad.sdk.core.network.e.aSq.errorCode && i != com.kwad.sdk.core.network.e.aSl.errorCode) {
                    com.kwad.components.ad.reward.monitor.c.c(true, i);
                }
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.g.b.1.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        cVar.onError(i, str);
                    }
                });
            }

            public static /* synthetic */ boolean a(AnonymousClass1 anonymousClass1, boolean z) {
                anonymousClass1.ajb = true;
                return true;
            }

            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.c
            public final void a(@NonNull AdResultData adResultData, boolean z) {
                List list;
                ArrayList arrayList;
                d.c(true, SceneImpl.this.posId);
                List a2 = b.a(SceneImpl.this, adResultData.getProceedTemplateList());
                if (a2.isEmpty()) {
                    onError(com.kwad.sdk.core.network.e.aSq.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? com.kwad.sdk.core.network.e.aSq.msg : adResultData.testErrorMsg);
                    l.as("rewardAd_", "onRewardVideoAdCacheFailed");
                    return;
                }
                AdVideoPreCacheConfig obtainVideoPreCacheConfig = AdResultData.obtainVideoPreCacheConfig(adResultData, com.kwad.sdk.core.config.e.FZ());
                final ArrayList<KsRewardVideoAd> arrayList2 = new ArrayList();
                final AdTemplate adTemplate = (AdTemplate) a2.get(0);
                arrayList2.add(new KsRewardVideoAdControl(adResultData));
                com.kwad.components.ad.reward.monitor.e.a(adTemplate, z, obtainVideoPreCacheConfig);
                d.a(true, (AdTemplate) a2.get(0), a2.size(), elapsedRealtime);
                e.a(SceneImpl.this, a2.size());
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.g.b.1.2
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        try {
                            KsAdLoadManager.M().b(arrayList2);
                            try {
                                com.kwad.sdk.commercial.convert.d.a(SceneImpl.this.adStyle, SystemClock.elapsedRealtime() - elapsedRealtime, 1);
                            } catch (Throwable th) {
                                ServiceProvider.reportSdkCaughtException(th);
                            }
                            cVar.b(adTemplate, arrayList2);
                        } catch (Throwable unused) {
                        }
                        try {
                            ab.callMethod(cVar, "onRequestResult", Integer.valueOf(arrayList2.size()));
                        } catch (Throwable unused2) {
                        }
                    }
                });
                try {
                    if (com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.d.a.class) != null) {
                        com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.d.a.class);
                        a2.get(0);
                        com.kwad.sdk.core.response.b.e.eM((AdTemplate) a2.get(0));
                    }
                } catch (Exception unused) {
                }
                ArrayList arrayList3 = new ArrayList();
                d.d(true, adTemplate);
                final boolean Kw = com.kwad.sdk.core.config.e.Kw();
                boolean z2 = false;
                for (final KsRewardVideoAd ksRewardVideoAd : arrayList2) {
                    AdTemplate adTemplate2 = ((KsRewardVideoAdControl) ksRewardVideoAd).getAdTemplate();
                    AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate2);
                    if (adTemplate2.isNativeRewardPreview || com.kwad.sdk.core.response.b.a.cW(eM)) {
                        list = a2;
                        arrayList = arrayList3;
                    } else if (com.kwad.sdk.core.response.b.a.bh(eM)) {
                        arrayList = arrayList3;
                        list = a2;
                    } else {
                        final ArrayList arrayList4 = arrayList3;
                        com.kwad.components.ad.d.b.a(adTemplate2, true, obtainVideoPreCacheConfig, new com.kwad.components.ad.d.a() { // from class: com.kwad.components.ad.reward.g.b.1.3
                            @Override // com.kwad.components.ad.d.a
                            public final void ag() {
                                com.kwad.sdk.core.d.c.d("KsAdRewardLoadManager", "loadRewardVideoAd startCacheVideo onCacheTargetSuccess");
                                arrayList4.add(ksRewardVideoAd);
                                AdTemplate adTemplate3 = adTemplate;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                b.a(adTemplate3, cVar, arrayList4, elapsedRealtime);
                                AnonymousClass1.a(AnonymousClass1.this, true);
                            }

                            @Override // com.kwad.components.ad.d.a
                            public final void ah() {
                                if (!Kw || AnonymousClass1.this.ajb) {
                                    return;
                                }
                                AdTemplate adTemplate3 = adTemplate;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                b.a(adTemplate3, cVar, arrayList2, elapsedRealtime);
                            }
                        });
                        a2 = a2;
                        arrayList3 = arrayList3;
                    }
                    arrayList.add(ksRewardVideoAd);
                    b.a(adTemplate, cVar, arrayList, elapsedRealtime);
                    arrayList3 = arrayList;
                    z2 = true;
                    a2 = list;
                }
                ArrayList arrayList5 = arrayList3;
                List list2 = a2;
                com.kwad.sdk.core.d.c.d("KsAdRewardLoadManager", "loadRewardVideoAd after cache");
                if (!Kw && !z2 && arrayList5.isEmpty()) {
                    com.kwad.sdk.core.network.e eVar = com.kwad.sdk.core.network.e.aSr;
                    onError(eVar.errorCode, eVar.msg);
                    l.as("rewardAd_", "onRewardVideoAdCacheFailed");
                    return;
                }
                d.c(true, (AdTemplate) list2.get(0), list2.size(), elapsedRealtime);
            }
        }).wc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(final AdTemplate adTemplate, final c cVar, final List<KsRewardVideoAd> list, final long j) {
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.g.b.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                l.as("rewardAd_", "onRewardVideoAdCacheSuccess");
                c.this.b(adTemplate, list, j);
            }
        });
    }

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
                int bi = com.kwad.sdk.core.response.b.a.bi(eM);
                if (adTemplate.isNativeRewardPreview) {
                    arrayList.add(adTemplate);
                } else if (com.kwad.sdk.core.response.b.a.cW(eM)) {
                    arrayList.add(adTemplate);
                } else if (1 == bi && !TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.M(eM))) {
                    arrayList.add(adTemplate);
                } else if (com.kwad.sdk.core.response.b.a.bh(eM)) {
                    arrayList.add(adTemplate);
                }
            }
        }
        return arrayList;
    }
}
