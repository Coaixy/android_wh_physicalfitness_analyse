package com.kwad.components.core.innerEc.live.f;

import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.core.utils.JsonHelper;
import com.kwad.sdk.core.d.c;
import java.util.Map;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    public String WW;
    public long WX;
    public String WY;
    public String WZ;
    public Map<String, String> Xa;
    public boolean Xb;
    public boolean Xc;
    public String Xd;
    public boolean Xe;
    public long Xf;
    public boolean Xg;
    public String Xh;
    public int action;

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        if (this.Xa != null) {
            try {
                JsonHelper.putValue(json, "throughInfo", new JSONObject(this.Xa));
            } catch (Throwable th) {
                c.printStackTrace(th);
            }
        }
        return json;
    }
}
