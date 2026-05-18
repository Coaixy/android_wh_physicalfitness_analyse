package com.kwad.components.core.innerEc.live.reconnect;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.b;
import com.kwad.sdk.core.d.c;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements b {
    public int TV;
    public String TW;
    public JSONObject TX;
    public String Xi = "";

    public final void a(String str, JSONObject jSONObject) {
        this.TW = str;
        this.TX = jSONObject;
    }

    @Override // com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            this.TV = jSONObject.optInt("liveErrorCode");
            JSONObject optJSONObject = jSONObject.optJSONObject("liveData");
            if (optJSONObject != null) {
                this.Xi = optJSONObject.toString();
            }
        } catch (Throwable th) {
            c.printStackTraceOnly(th);
        }
    }

    @Override // com.kwad.sdk.core.b
    public final JSONObject toJson() {
        return this.TX;
    }
}
