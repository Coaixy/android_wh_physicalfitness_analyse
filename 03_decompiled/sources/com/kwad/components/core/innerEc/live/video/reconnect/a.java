package com.kwad.components.core.innerEc.live.video.reconnect;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.kwad.sdk.core.b {
    public String TW;
    public JSONObject TX;
    public String Xs;

    public final void a(String str, JSONObject jSONObject) {
        this.TW = str;
        this.TX = jSONObject;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            this.Xs = jSONObject.optString("livePlayData");
        }
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        return this.TX;
    }
}
