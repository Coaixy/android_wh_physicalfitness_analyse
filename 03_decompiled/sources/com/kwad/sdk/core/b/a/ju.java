package com.kwad.sdk.core.b.a;

import com.kwad.sdk.m.a.b;
import com.vivo.push.PushClientConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ju implements com.kwad.sdk.core.d<b.a> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(b.a aVar, JSONObject jSONObject) {
        a2(aVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(b.a aVar, JSONObject jSONObject) {
        return b2(aVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        aVar.bmn = jSONObject.optString("typeStr");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.bmn)) {
            aVar.bmn = "";
        }
        aVar.bmo = jSONObject.optString("valueStr");
        if (obj.toString().equals(aVar.bmo)) {
            aVar.bmo = "";
        }
        aVar.bmp = jSONObject.optString("listValueType");
        if (obj.toString().equals(aVar.bmp)) {
            aVar.bmp = "";
        }
        aVar.bmq = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("valueStrList");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                aVar.bmq.add((String) optJSONArray.opt(i));
            }
        }
        aVar.fieldName = jSONObject.optString("fieldName");
        Object obj2 = JSONObject.NULL;
        if (obj2.toString().equals(aVar.fieldName)) {
            aVar.fieldName = "";
        }
        aVar.className = jSONObject.optString(PushClientConstants.TAG_CLASS_NAME);
        if (obj2.toString().equals(aVar.className)) {
            aVar.className = "";
        }
        aVar.bmr = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("childParamList");
        if (optJSONArray2 != null) {
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                b.a aVar2 = new b.a();
                aVar2.parseJson(optJSONArray2.optJSONObject(i2));
                aVar.bmr.add(aVar2);
            }
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.bmn;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "typeStr", aVar.bmn);
        }
        String str2 = aVar.bmo;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "valueStr", aVar.bmo);
        }
        String str3 = aVar.bmp;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "listValueType", aVar.bmp);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "valueStrList", aVar.bmq);
        String str4 = aVar.fieldName;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "fieldName", aVar.fieldName);
        }
        String str5 = aVar.className;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, PushClientConstants.TAG_CLASS_NAME, aVar.className);
        }
        com.kwad.sdk.utils.ac.putValue(jSONObject, "childParamList", aVar.bmr);
        return jSONObject;
    }
}
