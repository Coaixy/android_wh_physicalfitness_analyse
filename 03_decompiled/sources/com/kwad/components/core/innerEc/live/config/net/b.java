package com.kwad.components.core.innerEc.live.config.net;

import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.utils.ac;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    public i TH;
    public d TI;
    public e TJ;

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        i iVar = new i();
        this.TH = iVar;
        ac.a(iVar, jSONObject.optString("webSocketLiveServer"));
        d dVar = new d();
        this.TI = dVar;
        ac.a(dVar, jSONObject.optString("commonData"));
        e eVar = new e();
        this.TJ = eVar;
        ac.a(eVar, jSONObject.optString("livePlayData"));
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.a(jSONObject, "webSocketLiveServer", this.TH);
        ac.a(jSONObject, "commonData", this.TI);
        ac.a(jSONObject, "livePlayData", this.TJ);
        return jSONObject;
    }
}
