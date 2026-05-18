package com.kwad.components.core.innerEc.followuser;

import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.f;
import com.kwad.components.offline.api.core.adInnerEc.Callback;
import com.kwad.sdk.core.network.g;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.utils.by;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public static void a(String str, final Callback callback) {
        final Map<String, String> qV = f.qV();
        if (qV == null) {
            a(callback, "-100", "user not login");
            return;
        }
        b ay = ay(str);
        if (ay != null) {
            final a ax = a.ax(ay.SK);
            new l<c, FollowUserResultData>() { // from class: com.kwad.components.core.innerEc.followuser.d.1
                @NonNull
                private static FollowUserResultData az(String str2) {
                    FollowUserResultData followUserResultData = new FollowUserResultData();
                    followUserResultData.parseJson(new JSONObject(str2));
                    return followUserResultData;
                }

                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.core.network.a
                @NonNull
                /* renamed from: rp, reason: merged with bridge method [inline-methods] */
                public c createRequest() {
                    return new c(qV, ax);
                }

                @Override // com.kwad.sdk.core.network.l
                @NonNull
                public final /* synthetic */ FollowUserResultData parseData(String str2) {
                    return az(str2);
                }
            }.request(new g<c, FollowUserResultData>() { // from class: com.kwad.components.core.innerEc.followuser.d.2
                private static void a(@NonNull c cVar) {
                    com.kwad.sdk.core.d.c.w("FollowUserRequestHelper", "onStartRequest: " + cVar.getUrl());
                }

                private void l(int i, String str2) {
                    Callback callback2 = Callback.this;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    d.a(callback2, sb.toString(), str2);
                }

                private void rq() {
                    d.a(Callback.this, "success");
                }

                @Override // com.kwad.sdk.core.network.g
                public final /* synthetic */ void onError(@NonNull c cVar, int i, String str2) {
                    l(i, str2);
                }

                @Override // com.kwad.sdk.core.network.g
                public final /* synthetic */ void onStartRequest(@NonNull c cVar) {
                    a(cVar);
                }

                @Override // com.kwad.sdk.core.network.g
                public final /* synthetic */ void onSuccess(@NonNull c cVar, @NonNull FollowUserResultData followUserResultData) {
                    rq();
                }
            });
        } else {
            a(callback, "-101", "params from h5 not legal: " + str);
        }
    }

    private static b ay(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            b bVar = new b();
            bVar.parseJson(jSONObject);
            return bVar;
        } catch (JSONException e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(final Callback callback, final String str, final String str2) {
        com.kwad.sdk.core.d.c.w("FollowUserRequestHelper", "notifyError errorCode: " + str + ", errorMsg: " + str2);
        if (callback != null) {
            by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.followuser.d.3
                @Override // java.lang.Runnable
                public final void run() {
                    Callback.this.onFail(str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(final Callback callback, final String str) {
        com.kwad.sdk.core.d.c.w("FollowUserRequestHelper", "notifySuccess: ");
        if (callback != null) {
            by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.followuser.d.4
                @Override // java.lang.Runnable
                public final void run() {
                    Callback.this.onSuccess(str);
                }
            });
        }
    }
}
