package com.igexin.sdk.router.site;

import com.huawei.openalliance.ad.constant.ba;
import com.igexin.c.a.c.a;
import com.igexin.push.core.e;
import com.igexin.push.g.q;
import com.igexin.sdk.router.boatman.receive.IBoatResult;
import com.igexin.sdk.router.boatman.receive.Site;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class InitSite extends Site<JSONObject, JSONObject> {
    @Override // com.igexin.sdk.router.boatman.receive.Site
    public String getTag() {
        return "tag_extension_init";
    }

    @Override // com.igexin.sdk.router.boatman.receive.Site
    public JSONObject onArrived(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            jSONObject.put(ba.D, e.A);
            jSONObject.put("deviceId", e.H);
            jSONObject.put("userPushService", q.b(e.l, q.c, ""));
        } catch (JSONException e) {
            a.a(e);
        }
        return jSONObject;
    }

    @Override // com.igexin.sdk.router.boatman.receive.Site
    public void onArrived(JSONObject jSONObject, IBoatResult<JSONObject> iBoatResult) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(ba.D, e.A);
            jSONObject.put("deviceId", e.H);
            jSONObject.put("userPushService", q.b(e.l, q.b, ""));
            iBoatResult.onResult(jSONObject);
        } catch (JSONException e) {
            a.a(e);
        }
    }
}
