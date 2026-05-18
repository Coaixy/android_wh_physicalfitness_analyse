package com.kwad.sdk.core.request.model;

import androidx.annotation.Nullable;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.bf;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements com.kwad.sdk.core.b {
    private static c aWz;
    private double latitude;
    private double longitude;
    private int type;

    public static c Nl() {
        com.kwad.sdk.internal.api.a aVar;
        c cVar = aWz;
        if (cVar != null) {
            return cVar;
        }
        try {
            aWz = new c();
            com.kwad.sdk.utils.c.a df = bf.df(((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getContext());
            if (df != null && (aVar = df.brL) != null) {
                aWz.latitude = aVar.getLatitude();
                aWz.longitude = df.brL.getLongitude();
                aWz.type = df.type;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return aWz;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.putValue(jSONObject, "latitude", this.latitude);
        ac.putValue(jSONObject, "longitude", this.longitude);
        ac.putValue(jSONObject, "type", this.type);
        return jSONObject;
    }
}
