package com.kwad.sdk.core.b.a;

import com.igexin.assist.sdk.AssistPushConsts;
import com.opos.mobad.activity.VideoActivity;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class cs implements com.kwad.sdk.core.d<com.kwad.components.core.webview.tachikoma.c.g> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.components.core.webview.tachikoma.c.g gVar, JSONObject jSONObject) {
        a2(gVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.components.core.webview.tachikoma.c.g gVar, JSONObject jSONObject) {
        return b2(gVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.components.core.webview.tachikoma.c.g gVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        gVar.Qk = jSONObject.optString(AssistPushConsts.MSG_TYPE_PAYLOAD);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(gVar.Qk)) {
            gVar.Qk = "";
        }
        gVar.actionType = jSONObject.optInt(VideoActivity.EXTRA_KEY_ACTION_TYPE);
        gVar.aoJ = jSONObject.optInt("adCacheId");
        gVar.ON = jSONObject.optString("creativeId");
        if (obj.toString().equals(gVar.ON)) {
            gVar.ON = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.components.core.webview.tachikoma.c.g gVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = gVar.Qk;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, AssistPushConsts.MSG_TYPE_PAYLOAD, gVar.Qk);
        }
        int i = gVar.actionType;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, VideoActivity.EXTRA_KEY_ACTION_TYPE, i);
        }
        int i2 = gVar.aoJ;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adCacheId", i2);
        }
        String str2 = gVar.ON;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "creativeId", gVar.ON);
        }
        return jSONObject;
    }
}
