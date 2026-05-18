package com.kwad.components.core.innerEc.qcpx;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.f;
import com.kwad.sdk.core.adlog.c;
import com.kwad.sdk.core.network.e;
import com.kwad.sdk.core.network.g;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.by;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static void a(AdTemplate adTemplate, final Context context, final int i, final String str, final String str2) {
        int i2 = 4;
        if (!l.HTTP_CODE_ERROR_MSG.equals(str) && i != e.aSo.errorCode) {
            int i3 = e.aSp.errorCode;
            i2 = 3;
        }
        c.t(adTemplate, i2);
        by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.qcpx.b.3
            @Override // java.lang.Runnable
            public final void run() {
                String str3 = str2;
                if (!TextUtils.isEmpty(str)) {
                    str3 = str;
                }
                com.kwad.sdk.core.d.c.w("ReceiveQcpxRequestHelper", "notifyError errorCode: " + i + ", errorMsg: " + str + ", defaultToast: " + str2 + ", targetToast: " + str3);
                ae.c(context, str3, 0);
            }
        });
    }

    public static void h(final Context context, final AdTemplate adTemplate) {
        final Map<String, String> qV = f.qV();
        if (qV == null) {
            com.kwad.sdk.core.d.c.d("ReceiveQcpxRequestHelper", "requestReceiveQcpx: map is null");
            return;
        }
        if (adTemplate == null) {
            com.kwad.sdk.core.d.c.d("ReceiveQcpxRequestHelper", "requestReceiveQcpx: adTemplate is null");
            return;
        }
        if (!com.kwad.sdk.core.response.b.a.dF(com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
            com.kwad.sdk.core.d.c.d("ReceiveQcpxRequestHelper", "requestReceiveQcpx: there is no qcpx");
            return;
        }
        final ReceiveQcpxBody newInstance = ReceiveQcpxBody.newInstance(adTemplate);
        final String str = newInstance.receiveToast;
        final String str2 = newInstance.receiveFailToast;
        new l<a, ReceiveQcpxResultData>() { // from class: com.kwad.components.core.innerEc.qcpx.b.1
            @NonNull
            private static ReceiveQcpxResultData aP(String str3) {
                ReceiveQcpxResultData receiveQcpxResultData = new ReceiveQcpxResultData();
                receiveQcpxResultData.parseJson(new JSONObject(str3));
                return receiveQcpxResultData;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            @NonNull
            /* renamed from: tk, reason: merged with bridge method [inline-methods] */
            public a createRequest() {
                return new a(qV, newInstance);
            }

            @Override // com.kwad.sdk.core.network.l
            @NonNull
            public final /* synthetic */ ReceiveQcpxResultData parseData(String str3) {
                return aP(str3);
            }
        }.request(new g<a, ReceiveQcpxResultData>() { // from class: com.kwad.components.core.innerEc.qcpx.b.2
            private static void a(@NonNull a aVar) {
                com.kwad.sdk.core.d.c.w("ReceiveQcpxRequestHelper", "request onStartRequest: " + aVar.getUrl());
            }

            private void m(int i, String str3) {
                com.kwad.sdk.core.d.c.w("ReceiveQcpxRequestHelper", "request onError: errorCode: " + i + ", errorMsg: " + str3);
                b.a(AdTemplate.this, context, i, str3, str2);
            }

            @Override // com.kwad.sdk.core.network.g
            public final /* synthetic */ void onError(@NonNull a aVar, int i, String str3) {
                m(i, str3);
            }

            @Override // com.kwad.sdk.core.network.g
            public final /* synthetic */ void onStartRequest(@NonNull a aVar) {
                a(aVar);
            }

            @Override // com.kwad.sdk.core.network.g
            public final /* synthetic */ void onSuccess(@NonNull a aVar, @NonNull ReceiveQcpxResultData receiveQcpxResultData) {
                a(receiveQcpxResultData);
            }

            private void a(@NonNull ReceiveQcpxResultData receiveQcpxResultData) {
                com.kwad.sdk.core.d.c.w("ReceiveQcpxRequestHelper", "request onSuccess: " + receiveQcpxResultData.errorMsg);
                b.a(AdTemplate.this, context, "success", str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(AdTemplate adTemplate, final Context context, final String str, final String str2) {
        c.cw(adTemplate);
        by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.qcpx.b.4
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.sdk.core.d.c.w("ReceiveQcpxRequestHelper", "notifySuccess: " + str + ", toast: " + str2);
                ae.c(context, str2, 0);
            }
        });
    }
}
