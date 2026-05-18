package com.kwad.sdk.core.b.a;

import com.kwad.components.core.innerEc.logger.BaseInnerEcMsg;
import com.umeng.socialize.common.SocializeConstants;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bz implements com.kwad.sdk.core.d<BaseInnerEcMsg> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(BaseInnerEcMsg baseInnerEcMsg, JSONObject jSONObject) {
        a2(baseInnerEcMsg, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(BaseInnerEcMsg baseInnerEcMsg, JSONObject jSONObject) {
        return b2(baseInnerEcMsg, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(BaseInnerEcMsg baseInnerEcMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        baseInnerEcMsg.adStyle = jSONObject.optInt("ad_style");
        baseInnerEcMsg.materialType = jSONObject.optInt("material_type");
        baseInnerEcMsg.userId = jSONObject.optString(SocializeConstants.TENCENT_UID);
        if (JSONObject.NULL.toString().equals(baseInnerEcMsg.userId)) {
            baseInnerEcMsg.userId = "";
        }
        baseInnerEcMsg.status = jSONObject.optInt("status");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(BaseInnerEcMsg baseInnerEcMsg, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = baseInnerEcMsg.adStyle;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "ad_style", i);
        }
        int i2 = baseInnerEcMsg.materialType;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "material_type", i2);
        }
        String str = baseInnerEcMsg.userId;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, SocializeConstants.TENCENT_UID, baseInnerEcMsg.userId);
        }
        int i3 = baseInnerEcMsg.status;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "status", i3);
        }
        return jSONObject;
    }
}
