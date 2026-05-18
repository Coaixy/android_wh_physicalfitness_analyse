package com.hihonor.adsdk.base.g;

import android.text.TextUtils;
import com.hihonor.adsdk.base.AdSlot;
import com.hihonor.adsdk.base.c;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    private static String hnadsa = "AdParseAdSlot";

    private static String hnadsa(int i) {
        return 2 == i ? c.y.hnadsa : 1 == i ? c.y.hnadsb : "";
    }

    public static String hnadsa(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getAdContext())) {
            return "";
        }
        String hnadsa2 = hnadsa(adSlot.getDataType());
        if (TextUtils.isEmpty(hnadsa2)) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(adSlot.getAdContext());
            return jSONObject.has(hnadsa2) ? String.valueOf(jSONObject.get(hnadsa2)) : "";
        } catch (JSONException e) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "getKeyWords but has JSONException " + e.getMessage(), new Object[0]);
            return "";
        }
    }
}
