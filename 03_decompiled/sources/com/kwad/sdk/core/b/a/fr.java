package com.kwad.sdk.core.b.a;

import com.kwad.components.core.webview.jshandler.j;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class fr implements com.kwad.sdk.core.d<j.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(j.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(j.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(j.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.aoY = jSONObject.optInt("playableSrc");
        bVar.aoZ = jSONObject.optInt("isMiddleEnd");
        bVar.aaw = jSONObject.optInt("adType");
        bVar.apa = jSONObject.optString("showTime");
        if (JSONObject.NULL.toString().equals(bVar.apa)) {
            bVar.apa = "";
        }
        bVar.convertCount = jSONObject.optInt("convertCount");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(j.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = bVar.aoY;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "playableSrc", i);
        }
        int i2 = bVar.aoZ;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "isMiddleEnd", i2);
        }
        int i3 = bVar.aaw;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "adType", i3);
        }
        String str = bVar.apa;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "showTime", bVar.apa);
        }
        int i4 = bVar.convertCount;
        if (i4 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "convertCount", i4);
        }
        return jSONObject;
    }
}
