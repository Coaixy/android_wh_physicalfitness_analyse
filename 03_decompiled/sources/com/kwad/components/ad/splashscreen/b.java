package com.kwad.components.ad.splashscreen;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.C;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.core.request.model.a;
import com.kwad.components.core.t.t;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static final Handler iS = new Handler(Looper.getMainLooper());

    public static class a {
        private volatile boolean FX;

        private a() {
            this.FX = false;
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* renamed from: com.kwad.components.ad.splashscreen.b$b, reason: collision with other inner class name */
    public static class C0680b {
        private volatile boolean FY;

        private C0680b() {
            this.FY = false;
        }

        public static /* synthetic */ boolean a(C0680b c0680b, boolean z) {
            c0680b.FY = true;
            return true;
        }

        public /* synthetic */ C0680b(byte b) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean a(C0680b c0680b, AdTemplate adTemplate, long j, long j2, Runnable runnable) {
        if (!c0680b.FY) {
            iS.removeCallbacks(runnable);
            return false;
        }
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.b(adTemplate, 7, j, j2);
        com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashAd isTimeOut return ");
        return true;
    }

    public static void loadSplashScreenAd(@NonNull KsScene ksScene, @NonNull final KsLoadManager.SplashScreenAdListener splashScreenAdListener) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final SceneImpl covert = SceneImpl.covert(ksScene);
        com.kwad.sdk.commercial.convert.e.c(covert);
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.u(covert.getPosId());
        boolean b = t.wT().b(covert, "loadSplashScreenAd");
        covert.setAdStyle(4);
        covert.setAdNum(1);
        com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashScreenAd ");
        byte b2 = 0;
        final a aVar = new a(b2);
        aVar.FX = false;
        final long elapsedRealtime2 = SystemClock.elapsedRealtime();
        final ImpInfo impInfo = new ImpInfo(covert);
        final C0680b c0680b = new C0680b(b2);
        com.kwad.components.core.p.a.vK().vM();
        Handler handler = iS;
        handler.postDelayed(new bi() { // from class: com.kwad.components.ad.splashscreen.b.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                b.a(ImpInfo.this);
            }
        }, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
        final bi biVar = new bi() { // from class: com.kwad.components.ad.splashscreen.b.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                C0680b.a(C0680b.this, true);
                com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashAd mTimeOutRunnable timeOut");
                KsLoadManager.SplashScreenAdListener splashScreenAdListener2 = splashScreenAdListener;
                com.kwad.sdk.core.network.e eVar = com.kwad.sdk.core.network.e.aSs;
                splashScreenAdListener2.onError(eVar.errorCode, eVar.msg);
                com.kwad.components.ad.splashscreen.monitor.b.mq();
                com.kwad.sdk.core.network.e eVar2 = com.kwad.sdk.core.network.e.aSs;
                com.kwad.components.ad.splashscreen.monitor.b.c(false, eVar2.errorCode, eVar2.msg, covert.getPosId());
                com.kwad.components.core.p.a.vK().bG(4);
            }
        };
        int a2 = com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GJ);
        if (a2 < 0) {
            a2 = 5000;
        }
        handler.postDelayed(biVar, a2);
        final long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.f(covert.getPosId(), elapsedRealtime3);
        SplashPreloadManager.lU().a(covert.getPosId(), 2);
        List<String> lV = SplashPreloadManager.lU().lV();
        List<Integer> i = SplashPreloadManager.lU().i(lV);
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.a(covert.getPosId(), lV, i);
        KsAdLoadManager.M().a(new a.C0736a().e(impInfo).aY(true).aZ(b).a(new com.kwad.components.core.request.d() { // from class: com.kwad.components.ad.splashscreen.b.3
            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.c
            public final void a(final int i2, final String str, boolean z) {
                if (C0680b.this.FY) {
                    return;
                }
                b.iS.removeCallbacks(biVar);
                if (!aVar.FX && i2 != com.kwad.sdk.core.network.e.aSq.errorCode) {
                    com.kwad.components.ad.splashscreen.monitor.b.mq();
                    com.kwad.components.ad.splashscreen.monitor.b.b(z, i2, str, covert.getPosId());
                    com.kwad.components.ad.splashscreen.monitor.b.mq();
                    com.kwad.components.ad.splashscreen.monitor.b.c(z, i2, str, covert.getPosId());
                }
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.splashscreen.b.3.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        splashScreenAdListener.onError(i2, str);
                        if (i2 == com.kwad.sdk.core.network.e.aSt.errorCode) {
                            com.kwad.components.core.p.a.vK().bG(0);
                        } else {
                            com.kwad.components.core.p.a.vK().bG(3);
                        }
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v9, types: [com.kwad.components.ad.splashscreen.KsSplashScreenAdControl, com.kwad.sdk.api.KsSplashScreenAd] */
            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.c
            public final void a(@NonNull final AdResultData adResultData, boolean z) {
                boolean z2;
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.splashscreen.b.3.2
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        try {
                            splashScreenAdListener.onRequestResult(adResultData.getAdTemplateList().size());
                            com.kwad.components.ad.splashscreen.monitor.a.mo().t(covert.getPosId());
                        } catch (Throwable th) {
                            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                        }
                    }
                });
                try {
                    if (b.a(adResultData, aVar, this, z, covert.posId)) {
                        return;
                    }
                    AdTemplate adTemplate = adResultData.getAdTemplateList().get(0);
                    adTemplate.loadDataTime = SystemClock.elapsedRealtime() - elapsedRealtime2;
                    adTemplate.requestStartTime = elapsedRealtime;
                    adTemplate.notNetworkRequest = z;
                    com.kwad.components.ad.splashscreen.monitor.b.mq();
                    com.kwad.components.ad.splashscreen.monitor.b.e(adTemplate, elapsedRealtime3);
                    com.kwad.sdk.commercial.convert.e.a(covert, 1);
                    long elapsedRealtime4 = SystemClock.elapsedRealtime();
                    ?? ksSplashScreenAdControl = new KsSplashScreenAdControl(covert, adResultData);
                    if (com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GN)) {
                        try {
                            SplashPreloadManager.lU();
                            if (SplashPreloadManager.i(adResultData)) {
                                if (b.a(C0680b.this, adTemplate, elapsedRealtime4, elapsedRealtime3, biVar)) {
                                    return;
                                }
                                b.a(splashScreenAdListener, (KsSplashScreenAd) ksSplashScreenAdControl, adTemplate, elapsedRealtime, 1);
                                if (SplashPreloadManager.lU().h(adResultData)) {
                                    com.kwad.components.ad.splashscreen.monitor.b.mq();
                                    com.kwad.components.ad.splashscreen.monitor.b.a(adTemplate, 2, elapsedRealtime4, elapsedRealtime3);
                                    com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashAd cache returned");
                                    com.kwad.components.core.p.a.vK().bG(1);
                                    adTemplate.splashAdLoadType = 2;
                                    return;
                                }
                                if (SplashPreloadManager.lU().a(adResultData, true, 1) > 0) {
                                    com.kwad.components.ad.splashscreen.monitor.b.mq();
                                    com.kwad.components.ad.splashscreen.monitor.b.a(adTemplate, 3, elapsedRealtime4, elapsedRealtime3);
                                    com.kwad.components.core.p.a.vK().bG(2);
                                    adTemplate.splashAdLoadType = 1;
                                    return;
                                }
                                com.kwad.components.ad.splashscreen.monitor.b.mq();
                                com.kwad.components.ad.splashscreen.monitor.b.b(adTemplate, 4, elapsedRealtime4, elapsedRealtime3);
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            z2 = z;
                            ServiceProvider.reportSdkCaughtException(th);
                            com.kwad.sdk.core.network.e eVar = com.kwad.sdk.core.network.e.aSv;
                            a(eVar.errorCode, eVar.msg, z2);
                        }
                    }
                    SplashPreloadManager.lU();
                    if (!SplashPreloadManager.i(adResultData)) {
                        SplashPreloadManager.lU();
                        if (!SplashPreloadManager.j(adResultData)) {
                            if (b.a(C0680b.this, adTemplate, elapsedRealtime4, elapsedRealtime3, biVar)) {
                                return;
                            }
                            b.a(splashScreenAdListener, (KsSplashScreenAd) ksSplashScreenAdControl, adTemplate, elapsedRealtime, 2);
                            com.kwad.components.ad.splashscreen.monitor.b.mq();
                            com.kwad.components.ad.splashscreen.monitor.b.a(adTemplate, 8, elapsedRealtime4, elapsedRealtime3);
                            com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashAd live no cache returned");
                            com.kwad.components.core.p.a.vK().bG(5);
                            return;
                        }
                    }
                    boolean h = SplashPreloadManager.lU().h(adResultData);
                    com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashAd onSuccess " + h);
                    if (h) {
                        if (b.a(C0680b.this, adTemplate, elapsedRealtime4, elapsedRealtime3, biVar)) {
                            return;
                        }
                        b.a(splashScreenAdListener, (KsSplashScreenAd) ksSplashScreenAdControl, adTemplate, elapsedRealtime, 2);
                        com.kwad.components.ad.splashscreen.monitor.b.mq();
                        com.kwad.components.ad.splashscreen.monitor.b.a(adTemplate, 2, elapsedRealtime4, elapsedRealtime3);
                        com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashAd cache returned");
                        com.kwad.components.core.p.a.vK().bG(1);
                        adTemplate.splashAdLoadType = 2;
                        return;
                    }
                    SplashPreloadManager.lU();
                    try {
                        if (!SplashPreloadManager.i(adResultData)) {
                            if (C0680b.this.FY) {
                                com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashAd isTimeOut return ");
                                return;
                            }
                            b.iS.removeCallbacks(biVar);
                            com.kwad.components.ad.splashscreen.monitor.b.mq();
                            com.kwad.components.ad.splashscreen.monitor.b.b(adTemplate, 5, elapsedRealtime4, elapsedRealtime3);
                            aVar.FX = true;
                            a(com.kwad.sdk.core.network.e.aSr.errorCode, "请求成功，但缓存未命中", z);
                            com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashAd no cache returned");
                            com.kwad.components.core.p.a.vK().bG(3);
                            return;
                        }
                        com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashAd image returned");
                        int a3 = SplashPreloadManager.lU().a(adResultData, true, 1);
                        if (b.a(C0680b.this, adTemplate, elapsedRealtime4, elapsedRealtime3, biVar)) {
                            return;
                        }
                        if (a3 > 0) {
                            b.a(splashScreenAdListener, (KsSplashScreenAd) ksSplashScreenAdControl, adTemplate, elapsedRealtime, 2);
                            com.kwad.components.ad.splashscreen.monitor.b.mq();
                            com.kwad.components.ad.splashscreen.monitor.b.a(adTemplate, 3, elapsedRealtime4, elapsedRealtime3);
                            com.kwad.components.core.p.a.vK().bG(2);
                            adTemplate.splashAdLoadType = 1;
                            return;
                        }
                        com.kwad.components.ad.splashscreen.monitor.b.mq();
                        com.kwad.components.ad.splashscreen.monitor.b.b(adTemplate, 4, elapsedRealtime4, elapsedRealtime3);
                        aVar.FX = true;
                        com.kwad.sdk.core.network.e eVar2 = com.kwad.sdk.core.network.e.aSt;
                        a(eVar2.errorCode, eVar2.msg, z);
                    } catch (Throwable th2) {
                        th = th2;
                        z2 = ksSplashScreenAdControl;
                        ServiceProvider.reportSdkCaughtException(th);
                        com.kwad.sdk.core.network.e eVar3 = com.kwad.sdk.core.network.e.aSv;
                        a(eVar3.errorCode, eVar3.msg, z2);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z2 = z;
                }
            }
        }).wc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(final KsLoadManager.SplashScreenAdListener splashScreenAdListener, final KsSplashScreenAd ksSplashScreenAd, final AdTemplate adTemplate, final long j, final int i) {
        by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.splashscreen.b.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                try {
                    KsAdLoadManager.M().a((KsAdLoadManager) KsSplashScreenAd.this);
                    try {
                        com.kwad.sdk.commercial.convert.d.a(com.kwad.sdk.core.response.b.e.eG(adTemplate), SystemClock.elapsedRealtime() - j, i);
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                    splashScreenAdListener.onSplashScreenAdLoad(KsSplashScreenAd.this);
                    com.kwad.components.ad.splashscreen.monitor.a.mo().ai(adTemplate);
                } catch (Throwable th2) {
                    com.kwad.sdk.core.d.c.printStackTrace(th2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean a(AdResultData adResultData, a aVar, com.kwad.components.core.request.d dVar, boolean z, long j) {
        if (adResultData.getAdTemplateList().size() != 0) {
            return false;
        }
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.c(z, com.kwad.sdk.core.network.e.aSq.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? com.kwad.sdk.core.network.e.aSq.msg : adResultData.testErrorMsg, j);
        aVar.FX = true;
        dVar.a(com.kwad.sdk.core.network.e.aSq.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? com.kwad.sdk.core.network.e.aSq.msg : adResultData.testErrorMsg, z);
        com.kwad.components.core.p.a.vK().bG(3);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(ImpInfo impInfo) {
        final SceneImpl sceneImpl = impInfo.adScene;
        if (TextUtils.isEmpty(sceneImpl.getBidResponse()) && TextUtils.isEmpty(sceneImpl.getBidResponseV2())) {
            com.kwad.components.core.p.a.vK().vN();
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            com.kwad.components.ad.splashscreen.monitor.b.mq();
            com.kwad.components.ad.splashscreen.monitor.b.v(sceneImpl.posId);
            sceneImpl.setAdStyle(4);
            sceneImpl.setAdNum(5);
            ImpInfo impInfo2 = new ImpInfo(sceneImpl);
            com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashScreenCache ");
            KsAdLoadManager.M().a(new a.C0736a().e(impInfo2).aZ(false).a(new com.kwad.components.core.request.d() { // from class: com.kwad.components.ad.splashscreen.b.5
                @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
                public final void b(@NonNull AdResultData adResultData) {
                    try {
                        if (adResultData.getAdTemplateList().size() > 0) {
                            com.kwad.sdk.core.d.c.d("KsAdSplashScreenLoadManager", "loadSplashScreenCache onSuccess:" + adResultData.getAdTemplateList().size() + " saved " + SplashPreloadManager.lU().a(adResultData, false, 2));
                            com.kwad.components.ad.splashscreen.monitor.b.mq();
                            com.kwad.components.ad.splashscreen.monitor.b.a(adResultData.getAdTemplateList(), SystemClock.elapsedRealtime() - elapsedRealtime, SceneImpl.this.getPosId());
                            com.kwad.components.core.p.a.vK().bH(adResultData.getAdTemplateList().size());
                        }
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                }

                @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
                public final void onError(int i, String str) {
                    com.kwad.components.ad.splashscreen.monitor.b.mq();
                    com.kwad.components.ad.splashscreen.monitor.b.b(i, str, SceneImpl.this.getPosId());
                }
            }).wc());
        }
    }
}
