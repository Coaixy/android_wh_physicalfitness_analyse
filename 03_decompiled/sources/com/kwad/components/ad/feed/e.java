package com.kwad.components.ad.feed;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.kwad.components.ad.KsAdLoadManager;
import com.kwad.components.ad.feed.c;
import com.kwad.components.core.request.model.ImpInfo;
import com.kwad.components.core.request.model.a;
import com.kwad.components.core.t.t;
import com.kwad.components.model.FeedType;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.core.response.model.AdInfo;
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
public final class e {

    /* renamed from: com.kwad.components.ad.feed.e$2, reason: invalid class name */
    public class AnonymousClass2 extends com.kwad.components.core.request.d {
        final /* synthetic */ SceneImpl cc;
        final /* synthetic */ long cd;
        final /* synthetic */ KsLoadManager.FeedAdListener hp;
        final /* synthetic */ boolean hq;
        final /* synthetic */ long hr;

        public AnonymousClass2(KsLoadManager.FeedAdListener feedAdListener, SceneImpl sceneImpl, boolean z, long j, long j2) {
            this.hp = feedAdListener;
            this.cc = sceneImpl;
            this.hq = z;
            this.hr = j;
            this.cd = j2;
        }

        @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
        public final void b(@NonNull AdResultData adResultData) {
            final ArrayList arrayList = new ArrayList();
            List<AdTemplate> adTemplateList = adResultData.getAdTemplateList();
            com.kwad.sdk.core.d.c.d("KsAdFeedLoadManager", "loadFeedAd onSuccess:" + adTemplateList.size());
            if (adTemplateList.isEmpty()) {
                com.kwad.components.ad.feed.monitor.b.ch();
            }
            String str = null;
            for (AdTemplate adTemplate : adTemplateList) {
                if (adTemplate != null) {
                    AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
                    if (FeedType.checkTypeValid(adTemplate)) {
                        adTemplate.mAdScene = this.cc;
                        if (!TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.M(eM))) {
                            Pair<Integer, String> m = com.kwad.components.ad.feed.monitor.a.m(adTemplate);
                            com.kwad.components.ad.feed.monitor.b.f(((Integer) m.first).intValue(), (String) m.second);
                        }
                        arrayList.add(new c(com.kwad.sdk.core.response.b.c.a(adResultData, adTemplate), this.hq));
                    } else {
                        str = String.format("(模板不匹配materialType:%s_feedType:%s)", Integer.valueOf(com.kwad.sdk.core.response.b.a.bi(eM)), FeedType.fromInt(adTemplate.type, adTemplate.defaultType));
                        com.kwad.components.ad.feed.monitor.b.b(com.kwad.sdk.core.response.b.a.bi(eM), adTemplate.type, adTemplate);
                    }
                }
            }
            com.kwad.sdk.core.d.c.d("KsAdFeedLoadManager", "loadFeedAd onSuccess:" + arrayList.size());
            com.kwad.components.ad.feed.monitor.b.C(arrayList.size());
            if (!arrayList.isEmpty()) {
                com.kwad.sdk.commercial.convert.e.a(this.cc, arrayList.size());
                if (!com.kwad.sdk.core.config.e.Jj() || (l.Gq().Ft() && !(l.Gq().Ft() && com.kwad.sdk.core.config.e.Jk() == 1))) {
                    by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.e.2.3
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            final int size = arrayList.size();
                            final int[] iArr = {0};
                            for (final KsFeedAd ksFeedAd : arrayList) {
                                final c cVar = (c) ksFeedAd;
                                com.kwad.sdk.core.d.c.d("KsAdFeedLoadManager", "ksFeedAd " + ksFeedAd);
                                final int i = com.kwad.sdk.core.response.b.b.dy(cVar.getAdTemplate()) ? 3 : 2;
                                final long elapsedRealtime = SystemClock.elapsedRealtime();
                                cVar.a(new c.a() { // from class: com.kwad.components.ad.feed.e.2.3.1
                                    @Override // com.kwad.components.ad.feed.c.a
                                    public final void d(int i2, String str2) {
                                        com.kwad.sdk.core.d.c.d("KsAdFeedLoadManager", "ksFeedAd onLoadFinished" + cVar);
                                        com.kwad.components.ad.feed.monitor.b.a(((c) ksFeedAd).getAdTemplate(), i2, i, SystemClock.elapsedRealtime() - elapsedRealtime, str2);
                                        int[] iArr2 = iArr;
                                        int i3 = iArr2[0] + 1;
                                        iArr2[0] = i3;
                                        int i4 = size;
                                        if (i3 == i4) {
                                            com.kwad.components.ad.feed.monitor.b.a(i4, SystemClock.elapsedRealtime() - AnonymousClass2.this.hr);
                                            KsAdLoadManager.M().b(arrayList);
                                            try {
                                                com.kwad.sdk.commercial.convert.d.a(AnonymousClass2.this.cc.adStyle, SystemClock.elapsedRealtime() - AnonymousClass2.this.cd, 1);
                                            } catch (Throwable th) {
                                                ServiceProvider.reportSdkCaughtException(th);
                                            }
                                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                            AnonymousClass2.this.hp.onFeedAdLoad(arrayList);
                                            com.kwad.components.ad.feed.monitor.b.a(AnonymousClass2.this.cc.getPosId(), (List<KsFeedAd>) arrayList);
                                        }
                                    }
                                });
                            }
                        }
                    });
                    return;
                } else {
                    by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.e.2.2
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            com.kwad.components.ad.feed.monitor.b.a(arrayList.size(), SystemClock.elapsedRealtime() - AnonymousClass2.this.hr);
                            KsAdLoadManager.M().b(arrayList);
                            try {
                                com.kwad.sdk.commercial.convert.d.a(AnonymousClass2.this.cc.adStyle, SystemClock.elapsedRealtime() - AnonymousClass2.this.cd, 1);
                            } catch (Throwable th) {
                                ServiceProvider.reportSdkCaughtException(th);
                            }
                            AnonymousClass2.this.hp.onFeedAdLoad(arrayList);
                            com.kwad.components.ad.feed.monitor.b.a(AnonymousClass2.this.cc.getPosId(), (List<KsFeedAd>) arrayList);
                        }
                    });
                    return;
                }
            }
            com.kwad.components.ad.feed.monitor.b.e(com.kwad.sdk.core.network.e.aSq.errorCode, com.kwad.sdk.core.network.e.aSq.msg + str);
            onError(com.kwad.sdk.core.network.e.aSq.errorCode, com.kwad.sdk.core.network.e.aSq.msg + str);
            com.kwad.sdk.core.d.c.d("KsAdFeedLoadManager", "loadFeedAd onError");
        }

        @Override // com.kwad.components.core.request.d, com.kwad.components.core.request.l
        public final void onError(final int i, final String str) {
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.e.2.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    AnonymousClass2.this.hp.onError(i, str);
                }
            });
            com.kwad.components.ad.feed.monitor.b.e(i, str);
            if (i == com.kwad.sdk.core.network.e.aSl.errorCode || i == com.kwad.sdk.core.network.e.aSq.errorCode) {
                return;
            }
            com.kwad.components.ad.feed.monitor.b.g(i, str);
        }
    }

    public static void a(KsScene ksScene, @NonNull final KsLoadManager.FeedAdListener feedAdListener, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!l.Gq().Fw()) {
            com.kwad.sdk.core.d.c.e("KsAdFeedLoadManager", "loadConfigFeedAd please init sdk first");
            by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.feed.e.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    KsLoadManager.FeedAdListener.this.onError(com.kwad.sdk.core.network.e.aSq.errorCode, com.kwad.sdk.core.network.e.aSq.msg + "sdk not init");
                }
            });
            return;
        }
        SceneImpl covert = SceneImpl.covert(ksScene);
        com.kwad.sdk.commercial.convert.e.c(covert);
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        com.kwad.components.ad.feed.monitor.b.B(covert.getAdNum());
        boolean b = t.wT().b(covert, "loadConfigFeedAd");
        covert.setAdStyle(1);
        KsAdLoadManager.M().a(new a.C0736a().e(new ImpInfo(covert)).aZ(b).a(new AnonymousClass2(feedAdListener, covert, z, elapsedRealtime2, elapsedRealtime)).wc());
    }
}
