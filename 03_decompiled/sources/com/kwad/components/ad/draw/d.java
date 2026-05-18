package com.kwad.components.ad.draw;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.core.request.model.a;
import com.kwad.components.core.t.t;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.commercial.convert.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public static void loadDrawAd(KsScene ksScene, @NonNull final KsLoadManager.DrawAdListener drawAdListener) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final SceneImpl covert = SceneImpl.covert(ksScene);
        if (covert.getAdNum() <= 0) {
            com.kwad.components.ad.draw.a.c.a(covert, "ad_num");
        }
        boolean b = t.wT().b(covert, "loadDrawAd");
        covert.setAdStyle(6);
        com.kwad.components.ad.draw.a.c.b(covert);
        e.c(covert);
        final long elapsedRealtime2 = SystemClock.elapsedRealtime();
        KsAdLoadManager.M().a(new a.C0736a().e(new ImpInfo(covert)).aZ(b).a(new com.kwad.components.core.request.d() { // from class: com.kwad.components.ad.draw.d.1
            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
            public final void b(@NonNull AdResultData adResultData) {
                com.kwad.components.ad.draw.a.c.a(SceneImpl.this, adResultData.getAdTemplateList().size(), SystemClock.elapsedRealtime() - elapsedRealtime2);
                final ArrayList arrayList = new ArrayList();
                for (AdTemplate adTemplate : adResultData.getAdTemplateList()) {
                    if (adTemplate != null) {
                        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
                        if (adTemplate.adStyle != 6) {
                            com.kwad.components.ad.draw.a.c.h(adTemplate);
                        }
                        if (com.kwad.sdk.core.response.b.a.cW(eM) || !TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.M(eM))) {
                            arrayList.add(new c(com.kwad.sdk.core.response.b.c.a(adResultData, adTemplate)));
                        } else {
                            com.kwad.components.ad.draw.a.c.h(adTemplate);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    onError(com.kwad.sdk.core.network.e.aSq.errorCode, TextUtils.isEmpty(adResultData.testErrorMsg) ? com.kwad.sdk.core.network.e.aSq.msg + "(无视频资源)" : adResultData.testErrorMsg);
                } else {
                    by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.draw.d.1.2
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            KsAdLoadManager.M().b(arrayList);
                            try {
                                com.kwad.sdk.commercial.convert.d.a(SceneImpl.this.adStyle, SystemClock.elapsedRealtime() - elapsedRealtime, 1);
                            } catch (Throwable th) {
                                ServiceProvider.reportSdkCaughtException(th);
                            }
                            drawAdListener.onDrawAdLoad(arrayList);
                        }
                    });
                }
                com.kwad.components.ad.draw.a.c.b(SceneImpl.this, arrayList.size(), SystemClock.elapsedRealtime() - elapsedRealtime2);
                e.a(SceneImpl.this, arrayList.size());
            }

            @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
            public final void onError(final int i, final String str) {
                com.kwad.components.ad.draw.a.c.a(SceneImpl.this, i, str, SystemClock.elapsedRealtime() - elapsedRealtime2);
                by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.draw.d.1.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        drawAdListener.onError(i, str);
                    }
                });
            }
        }).wc());
    }
}
