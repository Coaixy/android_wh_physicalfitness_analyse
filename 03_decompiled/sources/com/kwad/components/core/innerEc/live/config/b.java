package com.kwad.components.core.innerEc.live.config;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.f;
import com.kwad.components.core.innerEc.live.config.net.LiveStartPlayResult;
import com.kwad.components.core.innerEc.live.config.net.g;
import com.kwad.components.core.innerEc.live.config.net.h;
import com.kwad.components.core.innerEc.live.i.d;
import com.kwad.components.core.innerEc.live.i.e;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ServerException;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.o;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private final Set<a> TA = new HashSet();
    public com.kwad.components.core.innerEc.live.c.a TB;
    private com.kwad.components.core.innerEc.live.b.a.b TC;
    private final AdTemplate mAdTemplate;

    public b(AdTemplate adTemplate) {
        this.mAdTemplate = adTemplate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(g gVar) {
        try {
            d.a(this.TC, gVar, gVar.isValid());
            for (a aVar : this.TA) {
                if (gVar.rF()) {
                    aVar.a(gVar);
                } else {
                    aVar.b(gVar);
                }
            }
            if (gVar.TV == 601) {
                this.TC.Ul.h(new ServerException(gVar.TV, 0, "startPlay error"));
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(g gVar) {
        try {
            for (a aVar : this.TA) {
                if (gVar.rF()) {
                    aVar.a(gVar);
                } else {
                    aVar.b(gVar);
                }
            }
            if (gVar.TV == 601) {
                this.TC.Ul.h(new ServerException(gVar.TV, 0, "startPlay error"));
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Throwable th) {
        try {
            if (!(th instanceof ServerException)) {
                c.e("LivePlayConfigService", "onStartPlayRequestError error", th);
                return;
            }
            ServerException serverException = (ServerException) th;
            if (serverException.errorCode == 601) {
                this.TC.Ul.h(serverException);
            } else {
                c.e("LivePlayConfigService", "onStartPlayRequestError error", th);
            }
        } catch (Throwable th2) {
            ServiceProvider.reportSdkCaughtException(th2);
        }
    }

    public final void rD() {
        new l<h, LiveStartPlayResult>() { // from class: com.kwad.components.core.innerEc.live.config.b.1
            @NonNull
            private static LiveStartPlayResult aH(String str) {
                c.d("LivePlayConfigService", "parseData dataBody: " + str);
                JSONObject jSONObject = new JSONObject(str);
                LiveStartPlayResult liveStartPlayResult = new LiveStartPlayResult();
                liveStartPlayResult.parseJson(jSONObject);
                return liveStartPlayResult;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            @NonNull
            /* renamed from: rE, reason: merged with bridge method [inline-methods] */
            public h createRequest() {
                c.d("LivePlayConfigService", "createRequest call ");
                com.kwad.components.core.innerEc.live.base.b aC = com.kwad.components.core.innerEc.live.base.b.ru().aB(e.aI(b.this.mAdTemplate)).aA(e.aJ(b.this.mAdTemplate)).aC(e.getKwaiUserId());
                c.d("LivePlayConfigService", "liveParam: " + aC.toString());
                Map qV = f.qV();
                if (qV == null) {
                    qV = new HashMap();
                }
                return new h(aC, qV);
            }

            @Override // com.kwad.sdk.core.network.l
            @NonNull
            public final /* synthetic */ LiveStartPlayResult parseData(String str) {
                return aH(str);
            }
        }.request(new o<h, LiveStartPlayResult>() { // from class: com.kwad.components.core.innerEc.live.config.b.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull h hVar, @NonNull final LiveStartPlayResult liveStartPlayResult) {
                super.onSuccess(hVar, liveStartPlayResult);
                boolean isValid = liveStartPlayResult.mStartPlayConfig.isValid();
                c.d("LivePlayConfigService", "requestStartPlay success isValid: " + isValid + " liveEnd: " + liveStartPlayResult.mStartPlayConfig.rG());
                if (isValid) {
                    by.postOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.config.b.2.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            c.i("LivePlayConfigService", "fetchDataSource success");
                            b.this.c(liveStartPlayResult.mStartPlayConfig);
                        }
                    });
                    return;
                }
                if (liveStartPlayResult.mStartPlayConfig.rG()) {
                    by.postOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.config.b.2.2
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            c.i("LivePlayConfigService", "fetchDataSource success but live end");
                            b.this.d(liveStartPlayResult.mStartPlayConfig);
                        }
                    });
                    c.d("LivePlayConfigService", "requestStartPlay liveEnd");
                    com.kwad.sdk.core.network.e eVar = com.kwad.sdk.core.network.e.aSq;
                    onError(hVar, eVar.errorCode, eVar.msg);
                    return;
                }
                if (liveStartPlayResult.mStartPlayConfig.rF()) {
                    c.d("LivePlayConfigService", "requestStartPlay isLiveError");
                    onError(hVar, liveStartPlayResult.mStartPlayConfig.TV, "");
                } else {
                    c.d("LivePlayConfigService", "requestStartPlay success but newPlayConfig is null");
                    com.kwad.sdk.core.network.e eVar2 = com.kwad.sdk.core.network.e.aSq;
                    onError(hVar, eVar2.errorCode, eVar2.msg);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull h hVar, final int i, final String str) {
                super.onError(hVar, i, str);
                c.d("LivePlayConfigService", "requestStartPlay error");
                by.postOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.config.b.2.3
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        c.e("LivePlayConfigService", "fetchDataSource error");
                        b.this.g(new ServerException(i, -1, str));
                    }
                });
            }
        });
    }

    public final void b(a aVar) {
        this.TA.remove(aVar);
    }

    public final void a(a aVar) {
        this.TA.add(aVar);
    }

    public final void a(com.kwad.components.core.innerEc.live.b.a.b bVar) {
        this.TC = bVar;
        this.TB = bVar.Ul;
    }
}
