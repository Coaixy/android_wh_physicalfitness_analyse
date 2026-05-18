package com.kwad.sdk.mobileid;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.mobileid.model.CMTokenResponse;
import com.kwad.sdk.mobileid.model.UaidTokenResponse;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.be;
import com.kwad.sdk.utils.bf;
import com.kwad.sdk.utils.bi;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private static String traceId;

    private static void C(final com.kwad.sdk.commercial.c.a aVar) {
        GlobalThreadPools.NY().execute(new bi() { // from class: com.kwad.sdk.mobileid.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (com.kwad.sdk.commercial.c.a.this != null) {
                    com.kwad.sdk.core.d.c.d("UAIDMonitor", "asyncReport json: " + com.kwad.sdk.commercial.c.a.this.toJson().toString());
                }
                com.kwad.sdk.commercial.c.y(com.kwad.sdk.commercial.c.a.this);
            }
        });
    }

    public static void a(Context context, d dVar) {
        traceId = UUID.randomUUID().toString();
        C(a(context, 1, dVar));
    }

    public static void b(Context context, d dVar) {
        C(a(context, 2, dVar));
    }

    public static void c(Context context, d dVar) {
        C(a(context, 4, dVar));
    }

    public static void b(Context context, int i, String str) {
        UaidInfo a2 = a(context, 3, new d(false, "uaidTokenCanRequest"));
        a2.token = null;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        a2.errorCode = sb.toString();
        a2.errorMsg = str;
        a2.result = 0;
        C(a2);
    }

    public static void c(Context context, int i, String str) {
        UaidInfo a2 = a(context, 5, new d(false, "uaidTokenCanRequest"));
        a2.uaid = null;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        a2.errorCode = sb.toString();
        a2.errorMsg = str;
        a2.result = 0;
        C(a2);
    }

    public static void a(Context context, CMTokenResponse cMTokenResponse) {
        UaidInfo a2 = a(context, 3, new d(true, "uaidTokenCanRequest"));
        a2.token = cMTokenResponse.getResultToken();
        a2.errorCode = cMTokenResponse.getResultCode();
        a2.errorMsg = cMTokenResponse.getResultMsg();
        a2.result = !TextUtils.isEmpty(a2.token) ? 1 : 0;
        C(a2);
    }

    public static void a(Context context, @Nullable UaidTokenResponse uaidTokenResponse) {
        UaidInfo a2 = a(context, 5, new d(true, "uaidTokenCanRequest"));
        a2.uaid = uaidTokenResponse.uaid;
        StringBuilder sb = new StringBuilder();
        sb.append(uaidTokenResponse.result);
        a2.errorCode = sb.toString();
        a2.errorMsg = uaidTokenResponse.errorMsg;
        a2.result = !TextUtils.isEmpty(a2.token) ? 1 : 0;
        C(a2);
    }

    private static UaidInfo a(Context context, int i, d dVar) {
        boolean useNetworkStateDisable = be.useNetworkStateDisable();
        boolean usePhoneStateDisable = be.usePhoneStateDisable();
        String dS = bf.dS(context);
        return UaidInfo.newBuilder().eV(i).hb(traceId).ha(dVar.Sc()).hc(dVar.Sd()).eW(aq.e(context, dS, useNetworkStateDisable)).eX(aq.dA(context)).cf((dS == null || TextUtils.isEmpty(dS.trim())) ? false : true).cd(!useNetworkStateDisable).ce(!usePhoneStateDisable).Se();
    }
}
