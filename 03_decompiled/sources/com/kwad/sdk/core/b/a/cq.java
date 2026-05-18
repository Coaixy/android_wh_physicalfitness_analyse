package com.kwad.sdk.core.b.a;

import com.kwad.components.ad.reward.h;
import com.tencent.open.SocialConstants;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class cq implements com.kwad.sdk.core.d<h.c> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(h.c cVar, JSONObject jSONObject) {
        a2(cVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(h.c cVar, JSONObject jSONObject) {
        return b2(cVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(h.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cVar.style = jSONObject.optInt("style");
        cVar.title = jSONObject.optString("title");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(cVar.title)) {
            cVar.title = "";
        }
        cVar.ts = jSONObject.optString("closeBtnText");
        if (obj.toString().equals(cVar.ts)) {
            cVar.ts = "";
        }
        cVar.tt = jSONObject.optString("continueBtnText");
        if (obj.toString().equals(cVar.tt)) {
            cVar.tt = "";
        }
        cVar.tu = jSONObject.optString("viewDetailText");
        if (obj.toString().equals(cVar.tu)) {
            cVar.tu = "";
        }
        cVar.f6462tv = jSONObject.optString("unWatchedVideoTime");
        if (obj.toString().equals(cVar.f6462tv)) {
            cVar.f6462tv = "";
        }
        cVar.tw = jSONObject.optString("iconUrl");
        if (obj.toString().equals(cVar.tw)) {
            cVar.tw = "";
        }
        cVar.tx = jSONObject.optString(SocialConstants.PARAM_APP_DESC);
        if (obj.toString().equals(cVar.tx)) {
            cVar.tx = "";
        }
        cVar.ty = jSONObject.optString("descTxt");
        if (obj.toString().equals(cVar.ty)) {
            cVar.ty = "";
        }
        cVar.tz = jSONObject.optString("currentPlayTime");
        if (obj.toString().equals(cVar.tz)) {
            cVar.tz = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(h.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = cVar.style;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "style", i);
        }
        String str = cVar.title;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "title", cVar.title);
        }
        String str2 = cVar.ts;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "closeBtnText", cVar.ts);
        }
        String str3 = cVar.tt;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "continueBtnText", cVar.tt);
        }
        String str4 = cVar.tu;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "viewDetailText", cVar.tu);
        }
        String str5 = cVar.f6462tv;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "unWatchedVideoTime", cVar.f6462tv);
        }
        String str6 = cVar.tw;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "iconUrl", cVar.tw);
        }
        String str7 = cVar.tx;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, SocialConstants.PARAM_APP_DESC, cVar.tx);
        }
        String str8 = cVar.ty;
        if (str8 != null && !str8.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "descTxt", cVar.ty);
        }
        String str9 = cVar.tz;
        if (str9 != null && !str9.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "currentPlayTime", cVar.tz);
        }
        return jSONObject;
    }
}
