package com.kwad.components.ad.fullscreen;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.core.request.j;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.core.request.model.a;
import com.kwad.components.core.t.t;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsScene;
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
public final class f {
    public static void a(KsScene ksScene, @NonNull final e eVar) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final SceneImpl covert = SceneImpl.covert(ksScene);
        com.kwad.sdk.commercial.convert.e.c(covert);
        com.kwad.components.ad.reward.monitor.d.a(false, covert.getPosId());
        boolean b = t.wT().b(covert, "loadFullScreenVideoAd");
        covert.setAdStyle(3);
        KsAdLoadManager.M().a(new a.C0736a().e(new ImpInfo(covert)).aZ(b).a(new j() { // from class: com.kwad.components.ad.fullscreen.f.2
            @Override // com.kwad.components.core.request.j
            @WorkerThread
            public final void ai() {
                com.kwad.components.ad.reward.monitor.d.b(false, SceneImpl.this.posId);
            }
        }).a(new com.kwad.components.core.request.e() { // from class: com.kwad.components.ad.fullscreen.f.1
            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
            public final void onError(final int i, final String str) {
                com.kwad.components.ad.reward.monitor.d.a(false, i, str, SceneImpl.this.getPosId());
                if (i != com.kwad.sdk.core.network.e.aSq.errorCode && i != com.kwad.sdk.core.network.e.aSl.errorCode) {
                    com.kwad.components.ad.reward.monitor.c.c(false, i);
                }
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.fullscreen.f.1.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        eVar.onError(i, str);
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
                String str;
                com.kwad.components.ad.reward.monitor.d.c(false, SceneImpl.this.posId);
                List<AdTemplate> a2 = f.a(SceneImpl.this, adResultData.getAdTemplateList());
                String str2 = "onFullScreenVideoAdCacheFailed";
                if (a2.isEmpty()) {
                    onError(com.kwad.sdk.core.network.e.aSq.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? com.kwad.sdk.core.network.e.aSq.msg : adResultData.testErrorMsg);
                    l.as("fullAd_", "onFullScreenVideoAdCacheFailed");
                    return;
                }
                AdVideoPreCacheConfig obtainVideoPreCacheConfig = AdResultData.obtainVideoPreCacheConfig(adResultData, com.kwad.sdk.core.config.e.FZ());
                final ArrayList<KsFullScreenVideoAd> arrayList = new ArrayList();
                for (AdTemplate adTemplate : a2) {
                    arrayList.add(new g(com.kwad.sdk.core.response.b.c.a(adResultData, adTemplate)));
                    com.kwad.components.ad.reward.monitor.e.a(adTemplate, z, obtainVideoPreCacheConfig);
                }
                final AdTemplate adTemplate2 = (AdTemplate) a2.get(0);
                com.kwad.components.ad.reward.monitor.d.a(false, adTemplate2, a2.size(), elapsedRealtime);
                com.kwad.sdk.commercial.convert.e.a(SceneImpl.this, a2.size());
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.fullscreen.f.1.2
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        try {
                            try {
                                com.kwad.sdk.commercial.convert.d.a(SceneImpl.this.adStyle, SystemClock.elapsedRealtime() - elapsedRealtime, 1);
                            } catch (Throwable th) {
                                ServiceProvider.reportSdkCaughtException(th);
                            }
                            eVar.a(adTemplate2, arrayList);
                        } catch (Throwable unused) {
                        }
                        try {
                            ab.callMethod(eVar, "onRequestResult", Integer.valueOf(arrayList.size()));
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
                final ArrayList arrayList2 = new ArrayList();
                com.kwad.components.ad.reward.monitor.d.d(false, adTemplate2);
                final boolean Kw = com.kwad.sdk.core.config.e.Kw();
                for (final KsFullScreenVideoAd ksFullScreenVideoAd : arrayList) {
                    AdTemplate adTemplate3 = ((g) ksFullScreenVideoAd).getAdTemplate();
                    AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate3);
                    if (!com.kwad.sdk.core.response.b.a.bh(eM) && !com.kwad.sdk.core.response.b.a.cW(eM)) {
                        list = a2;
                        str = str2;
                        com.kwad.components.ad.d.b.a(adTemplate3, false, obtainVideoPreCacheConfig, new com.kwad.components.ad.d.a() { // from class: com.kwad.components.ad.fullscreen.f.1.3
                            @Override // com.kwad.components.ad.d.a
                            public final void ag() {
                                com.kwad.sdk.core.d.c.d("KsAdFullScreenLoadManager", "loadFullScreenVideoAd startCacheVideo onCacheTargetSuccess");
                                arrayList2.add(ksFullScreenVideoAd);
                                AnonymousClass1.a(AnonymousClass1.this, true);
                                AdTemplate adTemplate4 = adTemplate2;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                f.a(adTemplate4, eVar, arrayList2, elapsedRealtime);
                            }

                            @Override // com.kwad.components.ad.d.a
                            public final void ah() {
                                if (!Kw || AnonymousClass1.this.ajb) {
                                    return;
                                }
                                AdTemplate adTemplate4 = adTemplate2;
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                f.a(adTemplate4, eVar, arrayList, elapsedRealtime);
                            }
                        });
                    } else {
                        list = a2;
                        str = str2;
                        arrayList2.add(ksFullScreenVideoAd);
                        this.ajb = true;
                        f.a(adTemplate2, eVar, arrayList2, elapsedRealtime);
                    }
                    a2 = list;
                    str2 = str;
                }
                List list2 = a2;
                String str3 = str2;
                com.kwad.sdk.core.d.c.d("KsAdFullScreenLoadManager", "loadFullScreenVideoAd after cache");
                if (!Kw && arrayList2.isEmpty()) {
                    com.kwad.sdk.core.network.e eVar2 = com.kwad.sdk.core.network.e.aSr;
                    onError(eVar2.errorCode, eVar2.msg);
                    l.as("fullAd_", str3);
                    return;
                }
                com.kwad.components.ad.reward.monitor.d.c(false, (AdTemplate) list2.get(0), list2.size(), elapsedRealtime);
            }
        }).wc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(final AdTemplate adTemplate, final e eVar, final List<KsFullScreenVideoAd> list, final long j) {
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.fullscreen.f.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                l.as("fullAd_", "onFullScreenVideoAdCacheFailed");
                KsAdLoadManager.M().b(list);
                eVar.a(adTemplate, list, j);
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
                if (1 == com.kwad.sdk.core.response.b.a.bi(eM) && !TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.M(eM))) {
                    arrayList.add(adTemplate);
                } else if (com.kwad.sdk.core.response.b.a.bh(eM)) {
                    arrayList.add(adTemplate);
                } else if (com.kwad.sdk.core.response.b.a.cW(eM)) {
                    arrayList.add(adTemplate);
                }
            }
        }
        return arrayList;
    }
}
