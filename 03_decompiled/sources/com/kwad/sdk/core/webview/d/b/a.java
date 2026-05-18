package com.kwad.sdk.core.webview.d.b;

import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.br;
import org.json.JSONException;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.sdk.core.response.a.a {

    @Deprecated
    public boolean PV;
    public String Qw;
    public AdTemplate adTemplate;

    @Deprecated
    public boolean aqt;
    public int aqv;
    public d aqw;
    public int bci;
    public int bcj;
    public int mO;
    public boolean Qi = true;
    public long creativeId = -1;
    public int adStyle = -1;
    public boolean bck = false;
    public boolean bcl = false;

    public final boolean PC() {
        return 1 == this.aqv;
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        try {
            if (this.mO == 0 && this.bcj == 0) {
                if (jSONObject != null && jSONObject.has("logParam")) {
                    JSONObject optJSONObject = jSONObject.optJSONObject("logParam");
                    this.mO = optJSONObject.getInt("itemClickType");
                    this.bcj = optJSONObject.getInt("sceneType");
                    this.bck = optJSONObject.optBoolean("isCallbackOnly");
                }
                String optString = jSONObject.optString("adTemplate");
                if (br.isNullString(optString)) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject(optString);
                    AdTemplate adTemplate = new AdTemplate();
                    this.adTemplate = adTemplate;
                    adTemplate.parseJson(jSONObject2);
                } catch (JSONException e) {
                    ServiceProvider.reportSdkCaughtException(e);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
