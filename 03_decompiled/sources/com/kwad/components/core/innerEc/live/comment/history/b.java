package com.kwad.components.core.innerEc.live.comment.history;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.f;
import com.kwad.components.core.innerEc.live.i.e;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.o;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private final Set<a> Tq = new HashSet();
    private final AdTemplate Tr;

    public interface a {
        void c(HistoryCommentsResponse historyCommentsResponse);

        void rB();
    }

    public b(AdTemplate adTemplate) {
        this.Tr = adTemplate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Throwable th) {
        Iterator<a> it = this.Tq.iterator();
        while (it.hasNext()) {
            it.next().rB();
        }
    }

    public final void b(a aVar) {
        this.Tq.remove(aVar);
    }

    public final void rz() {
        new l<com.kwad.components.core.innerEc.live.comment.history.a, HistoryCommentsResponse>() { // from class: com.kwad.components.core.innerEc.live.comment.history.b.1
            @NonNull
            private static HistoryCommentsResponse aF(String str) {
                JSONObject jSONObject = new JSONObject(str);
                HistoryCommentsResponse historyCommentsResponse = new HistoryCommentsResponse();
                historyCommentsResponse.parseJson(jSONObject);
                return historyCommentsResponse;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            @NonNull
            /* renamed from: rA, reason: merged with bridge method [inline-methods] */
            public com.kwad.components.core.innerEc.live.comment.history.a createRequest() {
                return new com.kwad.components.core.innerEc.live.comment.history.a(com.kwad.components.core.innerEc.live.base.b.ru().aB(e.aI(b.this.Tr)).aA(e.aJ(b.this.Tr)).aC(e.getKwaiUserId()), f.qV());
            }

            @Override // com.kwad.sdk.core.network.l
            @NonNull
            public final /* synthetic */ HistoryCommentsResponse parseData(String str) {
                return aF(str);
            }
        }.request(new o<com.kwad.components.core.innerEc.live.comment.history.a, HistoryCommentsResponse>() { // from class: com.kwad.components.core.innerEc.live.comment.history.b.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull com.kwad.components.core.innerEc.live.comment.history.a aVar, @NonNull final HistoryCommentsResponse historyCommentsResponse) {
                super.onSuccess(aVar, historyCommentsResponse);
                c.d("HistoryCommentsService", "fetchHistoryComments success");
                by.postOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.comment.history.b.2.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        b.this.a(historyCommentsResponse);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull com.kwad.components.core.innerEc.live.comment.history.a aVar, int i, final String str) {
                super.onError(aVar, i, str);
                c.d("HistoryCommentsService", "fetchHistoryComments error: " + str);
                by.postOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.comment.history.b.2.2
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        c.c("HistoryCommentsService", "fetchHistoryComments error", str);
                        b.this.f(new Throwable(str));
                    }
                });
            }
        });
    }

    private void b(HistoryCommentsResponse historyCommentsResponse) {
        Iterator<a> it = this.Tq.iterator();
        while (it.hasNext()) {
            it.next().c(historyCommentsResponse);
        }
    }

    public final void a(a aVar) {
        this.Tq.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(HistoryCommentsResponse historyCommentsResponse) {
        b(historyCommentsResponse);
    }
}
