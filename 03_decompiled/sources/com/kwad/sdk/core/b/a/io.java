package com.kwad.sdk.core.b.a;

import com.kwad.sdk.monitor.MediaMessageInfo;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class io implements com.kwad.sdk.core.d<MediaMessageInfo> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(MediaMessageInfo mediaMessageInfo, JSONObject jSONObject) {
        a2(mediaMessageInfo, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(MediaMessageInfo mediaMessageInfo, JSONObject jSONObject) {
        return b2(mediaMessageInfo, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(MediaMessageInfo mediaMessageInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        mediaMessageInfo.MJ = jSONObject.optString(com.umeng.analytics.pro.bm.F);
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(mediaMessageInfo.MJ)) {
            mediaMessageInfo.MJ = "";
        }
        mediaMessageInfo.bie = jSONObject.optString("permission_list");
        if (obj.toString().equals(mediaMessageInfo.bie)) {
            mediaMessageInfo.bie = "";
        }
        mediaMessageInfo.bif = jSONObject.optString("appid");
        if (obj.toString().equals(mediaMessageInfo.bif)) {
            mediaMessageInfo.bif = "";
        }
        mediaMessageInfo.big = jSONObject.optInt("device_os_id");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(MediaMessageInfo mediaMessageInfo, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = mediaMessageInfo.MJ;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.umeng.analytics.pro.bm.F, mediaMessageInfo.MJ);
        }
        String str2 = mediaMessageInfo.bie;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "permission_list", mediaMessageInfo.bie);
        }
        String str3 = mediaMessageInfo.bif;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "appid", mediaMessageInfo.bif);
        }
        int i = mediaMessageInfo.big;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "device_os_id", i);
        }
        return jSONObject;
    }
}
