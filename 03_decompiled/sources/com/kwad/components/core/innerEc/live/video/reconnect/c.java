package com.kwad.components.core.innerEc.live.video.reconnect;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.f;
import com.kwad.components.core.innerEc.live.i.e;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.ILiveFetchCallback;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IPlayerReconnect;
import com.kwad.components.offline.api.core.adInnerEc.longconnection.ServerException;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.o;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements IPlayerReconnect {
    private final String Ub;
    private final Set<Object> Xt = new HashSet();

    public c(String str) {
        this.Ub = str;
    }

    private static void sK() {
        com.kwad.sdk.core.d.c.i("LivePlayerReconnectManager", "requestPlaySuccess");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sL() {
        com.kwad.sdk.core.d.c.i("LivePlayerReconnectManager", "fetchDataSource error");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IPlayerReconnect
    public final void fetchDataSource(int i, String str, String str2, ILiveFetchCallback iLiveFetchCallback) {
        try {
            a(i, str, str2, iLiveFetchCallback);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IPlayerReconnect
    public final void stopReconnect() {
    }

    private void a(int i, final String str, final String str2, final ILiveFetchCallback iLiveFetchCallback) {
        com.kwad.sdk.core.d.c.i("LivePlayerReconnectManager", "fetchDataSource reason: " + i);
        new l<b, LiveGetPlayUrlResult>() { // from class: com.kwad.components.core.innerEc.live.video.reconnect.c.1
            @NonNull
            private static LiveGetPlayUrlResult aN(String str3) {
                JSONObject jSONObject = new JSONObject(str3);
                LiveGetPlayUrlResult liveGetPlayUrlResult = new LiveGetPlayUrlResult();
                liveGetPlayUrlResult.parseJson(jSONObject);
                return liveGetPlayUrlResult;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            @NonNull
            /* renamed from: sM, reason: merged with bridge method [inline-methods] */
            public b createRequest() {
                com.kwad.components.core.innerEc.live.base.b aC = com.kwad.components.core.innerEc.live.base.b.ru().aB(str).aA(str2).aC(e.getKwaiUserId());
                Map qV = f.qV();
                if (qV == null) {
                    qV = new HashMap();
                }
                return new b(aC, qV);
            }

            @Override // com.kwad.sdk.core.network.l
            @NonNull
            public final /* synthetic */ LiveGetPlayUrlResult parseData(String str3) {
                return aN(str3);
            }
        }.request(new o<b, LiveGetPlayUrlResult>() { // from class: com.kwad.components.core.innerEc.live.video.reconnect.c.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull b bVar, @NonNull final LiveGetPlayUrlResult liveGetPlayUrlResult) {
                super.onSuccess(bVar, liveGetPlayUrlResult);
                com.kwad.sdk.core.d.c.d("LivePlayerReconnectManager", "requestStartPlay response: " + liveGetPlayUrlResult);
                if (liveGetPlayUrlResult.isResultOk()) {
                    com.kwad.sdk.core.d.c.d("LivePlayerReconnectManager", "requestStartPlay success");
                    by.postOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.video.reconnect.c.2.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            c.this.a(liveGetPlayUrlResult.mPlayUrlConfig, iLiveFetchCallback);
                        }
                    });
                } else {
                    com.kwad.sdk.core.d.c.d("LivePlayerReconnectManager", "requestStartPlay success but newPlayConfig is null");
                    by.postOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.video.reconnect.c.2.2
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            c cVar = c.this;
                            com.kwad.sdk.core.network.e eVar = com.kwad.sdk.core.network.e.aSq;
                            new ServerException(eVar.errorCode, 0, eVar.msg);
                            c.sL();
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull b bVar, final int i2, final String str3) {
                super.onError(bVar, i2, str3);
                com.kwad.sdk.core.d.c.d("LivePlayerReconnectManager", "requestStartPlay error, errorCode: " + i2 + ", errorMsg: " + str3);
                by.postOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.video.reconnect.c.2.3
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        c cVar = c.this;
                        new ServerException(i2, 0, str3);
                        c.sL();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(a aVar, ILiveFetchCallback iLiveFetchCallback) {
        if (iLiveFetchCallback != null) {
            try {
                iLiveFetchCallback.onSucceed(aVar.Xs);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
                return;
            }
        }
        sK();
    }
}
