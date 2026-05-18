package com.kwad.components.core.innerEc.live.b.c;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.EmptyResultData;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.o;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j extends com.kwad.components.core.innerEc.live.b.a.a {
    private AdTemplate Tr;

    private void sA() {
        new l<com.kwad.components.core.innerEc.live.h.a, EmptyResultData>() { // from class: com.kwad.components.core.innerEc.live.b.c.j.1
            @NonNull
            private static EmptyResultData aJ(String str) {
                JSONObject jSONObject = new JSONObject(str);
                EmptyResultData emptyResultData = new EmptyResultData();
                emptyResultData.parseJson(jSONObject);
                return emptyResultData;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            @NonNull
            /* renamed from: sB, reason: merged with bridge method [inline-methods] */
            public com.kwad.components.core.innerEc.live.h.a createRequest() {
                com.kwad.components.core.innerEc.live.base.b aC = com.kwad.components.core.innerEc.live.base.b.ru().aB(com.kwad.components.core.innerEc.live.i.e.aI(j.this.Tr)).aA(com.kwad.components.core.innerEc.live.i.e.aJ(j.this.Tr)).aC(com.kwad.components.core.innerEc.live.i.e.getKwaiUserId());
                com.kwad.sdk.core.d.c.d("LiveStopPlayPresenter", "liveParam: " + aC.toString());
                Map qV = com.kwad.components.core.innerEc.f.qV();
                if (qV == null) {
                    qV = new HashMap();
                }
                return new com.kwad.components.core.innerEc.live.h.a(aC, qV);
            }

            @Override // com.kwad.sdk.core.network.l
            @NonNull
            public final /* synthetic */ EmptyResultData parseData(String str) {
                return aJ(str);
            }
        }.request(new o<com.kwad.components.core.innerEc.live.h.a, EmptyResultData>() { // from class: com.kwad.components.core.innerEc.live.b.c.j.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull com.kwad.components.core.innerEc.live.h.a aVar, @NonNull EmptyResultData emptyResultData) {
                super.onSuccess(aVar, emptyResultData);
                com.kwad.sdk.core.d.c.d("LiveStopPlayPresenter", "requestStopPlay success");
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull com.kwad.components.core.innerEc.live.h.a aVar, int i, String str) {
                super.onError(aVar, i, str);
                com.kwad.sdk.core.d.c.d("LiveStopPlayPresenter", "requestStartPlay error");
            }
        });
    }

    @Override // com.kwad.components.core.innerEc.live.b.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.Tr = this.TC.mAdTemplate;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        sA();
    }
}
