package com.kwad.sdk.core.webview.c;

import androidx.annotation.Nullable;
import com.huawei.openalliance.ad.constant.br;
import com.kwad.sdk.utils.ac;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements com.kwad.sdk.core.b {
    public String bbZ;
    public String bca;
    public String data;

    @Override // com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.bbZ = jSONObject.optString("action");
        this.data = jSONObject.optString("data");
        this.bca = jSONObject.optString(br.f.L);
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.putValue(jSONObject, "action", this.bbZ);
        ac.putValue(jSONObject, "data", this.data);
        ac.putValue(jSONObject, br.f.L, this.bca);
        return jSONObject;
    }
}
