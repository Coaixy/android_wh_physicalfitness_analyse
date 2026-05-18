package com.kwad.components.core.emotion;

import androidx.annotation.Nullable;
import com.kwad.sdk.components.d;
import com.kwad.sdk.core.a.e;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.br;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class EmotionPackageResponse extends BaseResultData {
    private static final String TAG = "EmotionPackageResponse";
    private static final long serialVersionUID = 2114619600151182932L;
    private JSONArray data;

    public String getFullJson() {
        return toJson().toString();
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.b
    public void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        String optString = jSONObject.optString("data");
        if (!br.isNullString(optString)) {
            optString = ((e) d.f(e.class)).getResponseData(optString);
        }
        try {
            this.data = new JSONArray(optString);
        } catch (JSONException e) {
            c.w(TAG, "parseJson error" + e.getMessage());
        }
    }

    @Override // com.kwad.sdk.core.response.model.BaseResultData, com.kwad.sdk.core.b
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        ac.putValue(json, "data", this.data);
        return json;
    }
}
