package com.kwad.sdk.m.b.a;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.utils.ac;
import java.util.List;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends com.kwad.sdk.commercial.c.a {
    public int aXJ;
    public List<b> bmD;

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        for (b bVar : this.bmD) {
            ac.putValue(jSONObject, bVar.key, bVar.value);
        }
        ac.putValue(jSONObject, "func_ratio_count", this.aXJ);
        JSONObject jSONObject2 = new JSONObject();
        ac.putValue(jSONObject2, "ranger", jSONObject);
        return jSONObject2;
    }
}
