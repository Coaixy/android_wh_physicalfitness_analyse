package com.kwad.sdk.core.b.a;

import com.heytap.msp.mobad.api.params.INativeAdvanceData;
import com.kwad.components.core.webview.jshandler.WebCardVideoPositionHandler;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class hk implements com.kwad.sdk.core.d<WebCardVideoPositionHandler.VideoPosition.KSAdJSCornerModel> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(WebCardVideoPositionHandler.VideoPosition.KSAdJSCornerModel kSAdJSCornerModel, JSONObject jSONObject) {
        a2(kSAdJSCornerModel, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(WebCardVideoPositionHandler.VideoPosition.KSAdJSCornerModel kSAdJSCornerModel, JSONObject jSONObject) {
        return b2(kSAdJSCornerModel, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(WebCardVideoPositionHandler.VideoPosition.KSAdJSCornerModel kSAdJSCornerModel, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        kSAdJSCornerModel.topLeft = jSONObject.optDouble(INativeAdvanceData.POSITION_TOP_LEFT);
        kSAdJSCornerModel.topRight = jSONObject.optDouble(INativeAdvanceData.POSITION_TOP_RIGHT);
        kSAdJSCornerModel.bottomRight = jSONObject.optDouble(INativeAdvanceData.POSITION_BOTTOM_RIGHT);
        kSAdJSCornerModel.bottomLeft = jSONObject.optDouble(INativeAdvanceData.POSITION_BOTTOM_LEFT);
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(WebCardVideoPositionHandler.VideoPosition.KSAdJSCornerModel kSAdJSCornerModel, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        double d = kSAdJSCornerModel.topLeft;
        if (d != 0.0d) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, INativeAdvanceData.POSITION_TOP_LEFT, d);
        }
        double d2 = kSAdJSCornerModel.topRight;
        if (d2 != 0.0d) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, INativeAdvanceData.POSITION_TOP_RIGHT, d2);
        }
        double d3 = kSAdJSCornerModel.bottomRight;
        if (d3 != 0.0d) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, INativeAdvanceData.POSITION_BOTTOM_RIGHT, d3);
        }
        double d4 = kSAdJSCornerModel.bottomLeft;
        if (d4 != 0.0d) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, INativeAdvanceData.POSITION_BOTTOM_LEFT, d4);
        }
        return jSONObject;
    }
}
