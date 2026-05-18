package com.kwad.components.core.webview.tachikoma.c;

import com.kwad.sdk.utils.ac;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l extends com.kwad.sdk.core.response.a.a {
    public int atK;
    public int atL = -1;
    public int atM;

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.putValue(jSONObject, "insertScreenAdShowStrategy", this.atK);
        ac.putValue(jSONObject, "isAutoShow", this.atM);
        int i = this.atL;
        if (i != -1) {
            ac.putValue(jSONObject, "triggerType", i);
        }
        return jSONObject;
    }
}
