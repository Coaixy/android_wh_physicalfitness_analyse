package com.kwad.sdk.core.request.model;

import android.content.Context;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.be;
import com.kwad.sdk.utils.bf;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d extends com.kwad.sdk.core.response.a.a {
    public String aWA;
    public String aWB;
    public int aWC;
    public int operatorType;

    public static d Nm() {
        d dVar = new d();
        try {
            Context TU = ServiceProvider.TU();
            dVar.aWA = bf.dP(TU);
            dVar.aWB = ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Fx();
            dVar.aWC = aq.dA(TU);
            dVar.operatorType = aq.e(TU, bf.dS(TU), be.useNetworkStateDisable());
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return dVar;
    }

    public static d Nn() {
        d dVar = new d();
        dVar.aWC = aq.dA(ServiceProvider.getContext());
        return dVar;
    }
}
