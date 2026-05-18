package com.kwad.components.core.innerEc.live.comment.sendcomment;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.f;
import com.kwad.components.core.innerEc.live.i.e;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.o;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private final AdTemplate Tr;

    public interface a {
        void a(LiveSendCommentResponse liveSendCommentResponse, com.kwad.components.core.innerEc.live.base.b bVar);
    }

    public b(AdTemplate adTemplate) {
        this.Tr = adTemplate;
    }

    public final void a(String str, final a aVar) {
        final com.kwad.components.core.innerEc.live.base.b aC = com.kwad.components.core.innerEc.live.base.b.ru().aB(e.aI(this.Tr)).aA(e.aJ(this.Tr)).aD(str).aC(e.getKwaiUserId());
        new l<com.kwad.components.core.innerEc.live.comment.sendcomment.a, LiveSendCommentResponse>() { // from class: com.kwad.components.core.innerEc.live.comment.sendcomment.b.1
            @NonNull
            private static LiveSendCommentResponse aG(String str2) {
                JSONObject jSONObject = new JSONObject(str2);
                LiveSendCommentResponse liveSendCommentResponse = new LiveSendCommentResponse();
                liveSendCommentResponse.parseJson(jSONObject);
                return liveSendCommentResponse;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            @NonNull
            /* renamed from: rC, reason: merged with bridge method [inline-methods] */
            public com.kwad.components.core.innerEc.live.comment.sendcomment.a createRequest() {
                return new com.kwad.components.core.innerEc.live.comment.sendcomment.a(aC, f.qV());
            }

            @Override // com.kwad.sdk.core.network.l
            @NonNull
            public final /* synthetic */ LiveSendCommentResponse parseData(String str2) {
                return aG(str2);
            }
        }.request(new o<com.kwad.components.core.innerEc.live.comment.sendcomment.a, LiveSendCommentResponse>() { // from class: com.kwad.components.core.innerEc.live.comment.sendcomment.b.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull com.kwad.components.core.innerEc.live.comment.sendcomment.a aVar2, @NonNull final LiveSendCommentResponse liveSendCommentResponse) {
                super.onSuccess(aVar2, liveSendCommentResponse);
                c.d("LiveSendCommentService", "sendComment success");
                by.postOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.comment.sendcomment.b.2.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        aVar.a(liveSendCommentResponse, aC);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull com.kwad.components.core.innerEc.live.comment.sendcomment.a aVar2, final int i, final String str2) {
                super.onError(aVar2, i, str2);
                c.d("LiveSendCommentService", "sendComment error: " + str2);
                by.postOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.live.comment.sendcomment.b.2.2
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                    }
                });
            }
        });
    }
}
