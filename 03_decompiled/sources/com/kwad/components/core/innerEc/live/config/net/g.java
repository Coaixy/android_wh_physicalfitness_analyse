package com.kwad.components.core.innerEc.live.config.net;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g extends com.kwad.sdk.core.response.a.a {
    public b TT = new b();
    public a TU = new a();
    public int TV;
    public String TW;
    public JSONObject TX;

    public final void a(String str, JSONObject jSONObject) {
        this.TW = str;
        this.TX = jSONObject;
    }

    public final boolean isValid() {
        return this.TV == 1 && !TextUtils.isEmpty(this.TT.TI.liveStreamId);
    }

    public final boolean rF() {
        return this.TV != 1;
    }

    public final boolean rG() {
        return this.TV == 601;
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public JSONObject toJson() {
        return this.TX;
    }
}
