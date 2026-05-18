package com.kwad.sdk.core.webview.c;

import androidx.annotation.Nullable;
import com.kwad.sdk.utils.ac;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements com.kwad.sdk.core.b {
    private final String aHI;
    private final int result;

    public e(int i, String str) {
        this.result = i;
        this.aHI = str;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.putValue(jSONObject, "result", this.result);
        ac.putValue(jSONObject, com.hihonor.adsdk.base.g.j.e.a.hnadst, this.aHI);
        return jSONObject;
    }
}
