package com.hihonor.adsdk.base.i.i;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final String hnadsb = "RemoteJson";
    private final JSONObject hnadsa = new JSONObject();

    public a hnadsa(String str, Object obj) {
        try {
            this.hnadsa.put(str, obj);
        } catch (JSONException e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsb, "put param error. " + e.getMessage(), new Object[0]);
        }
        return this;
    }

    @NonNull
    public String toString() {
        return this.hnadsa.toString();
    }
}
