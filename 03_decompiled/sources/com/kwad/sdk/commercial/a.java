package com.kwad.sdk.commercial;

import androidx.annotation.Nullable;
import com.kwad.sdk.utils.ac;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.sdk.core.response.a.a {
    public double aIH;
    public List<f> aII;
    public String minVersion;

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.aIH = jSONObject.optDouble("default_ratio", 0.0d);
        this.minVersion = jSONObject.optString("min_version", "");
        List<JSONObject> h = ac.h(jSONObject.optJSONArray("rule_set"));
        if (h != null) {
            this.aII = new ArrayList();
            for (JSONObject jSONObject2 : h) {
                f fVar = new f();
                fVar.parseJson(jSONObject2);
                this.aII.add(fVar);
            }
        }
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        ac.putValue(jSONObject, "default_ratio", this.aIH);
        ac.putValue(jSONObject, "min_version", this.minVersion);
        ac.putValue(jSONObject, "rule_set", this.aII);
        afterToJson(jSONObject);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.a.a
    public final String toString() {
        return "RefineConfRatio{defaultRatio=" + this.aIH + ", minVersion='" + this.minVersion + "', ruleSet=" + this.aII + '}';
    }
}
