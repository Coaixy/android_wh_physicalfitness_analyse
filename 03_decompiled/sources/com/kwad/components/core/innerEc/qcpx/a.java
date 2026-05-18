package com.kwad.components.core.innerEc.qcpx;

import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.components.d;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.h;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.core.innerEc.b.a {
    private ReceiveQcpxBody aag;

    public a(Map<String, String> map, ReceiveQcpxBody receiveQcpxBody) {
        super(map);
        this.aag = receiveQcpxBody;
        ro();
    }

    private void ro() {
        ReceiveQcpxBody receiveQcpxBody = this.aag;
        if (receiveQcpxBody == null) {
            return;
        }
        JSONObject json = receiveQcpxBody.toJson();
        Iterator<String> keys = json.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String optString = json.optString(next);
            c.d("ReceiveQcpxRequest", "appendBody putBody key: " + next + ", value: " + optString);
            putBody(next, optString);
        }
    }

    @Override // com.kwad.sdk.core.network.d, com.kwad.sdk.core.network.b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.b
    public final boolean encryptDisable() {
        return true;
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final String getUrl() {
        if (com.kwad.components.core.a.oF.booleanValue()) {
            try {
                d.f(DevelopMangerComponents.class);
            } catch (Throwable th) {
                c.printStackTraceOnly(th);
            }
        }
        return h.EM();
    }

    @Override // com.kwad.sdk.core.network.d
    public final boolean needDeviceInfoBody() {
        return false;
    }
}
