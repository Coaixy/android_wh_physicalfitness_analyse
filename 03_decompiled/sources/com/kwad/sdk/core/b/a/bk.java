package com.kwad.sdk.core.b.a;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bk implements com.kwad.sdk.core.d<com.kwad.sdk.commercial.a.b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(com.kwad.sdk.commercial.a.b bVar, JSONObject jSONObject) {
        a2(bVar, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(com.kwad.sdk.commercial.a.b bVar, JSONObject jSONObject) {
        return b2(bVar, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(com.kwad.sdk.commercial.a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.status = jSONObject.optInt("status");
        bVar.url = jSONObject.optString("url");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(bVar.url)) {
            bVar.url = "";
        }
        bVar.aJn = jSONObject.optString("url_host");
        if (obj.toString().equals(bVar.aJn)) {
            bVar.aJn = "";
        }
        bVar.downloadId = jSONObject.optString("download_id");
        if (obj.toString().equals(bVar.downloadId)) {
            bVar.downloadId = "";
        }
        bVar.aJo = jSONObject.optString("apk_package");
        if (obj.toString().equals(bVar.aJo)) {
            bVar.aJo = "";
        }
        bVar.aJp = jSONObject.optString("apk_name");
        if (obj.toString().equals(bVar.aJp)) {
            bVar.aJp = "";
        }
        bVar.aJq = jSONObject.optLong("apk_size");
        bVar.downloadTime = jSONObject.optLong("download_time");
        bVar.aJr = jSONObject.optLong("apk_cur_size");
        bVar.aJs = jSONObject.optInt("apk_install_type");
        bVar.aJt = jSONObject.optInt("apk_install_source");
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(com.kwad.sdk.commercial.a.b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = bVar.status;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "status", i);
        }
        String str = bVar.url;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "url", bVar.url);
        }
        String str2 = bVar.aJn;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "url_host", bVar.aJn);
        }
        String str3 = bVar.downloadId;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "download_id", bVar.downloadId);
        }
        String str4 = bVar.aJo;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "apk_package", bVar.aJo);
        }
        String str5 = bVar.aJp;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "apk_name", bVar.aJp);
        }
        long j = bVar.aJq;
        if (j != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "apk_size", j);
        }
        long j2 = bVar.downloadTime;
        if (j2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "download_time", j2);
        }
        long j3 = bVar.aJr;
        if (j3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "apk_cur_size", j3);
        }
        int i2 = bVar.aJs;
        if (i2 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "apk_install_type", i2);
        }
        int i3 = bVar.aJt;
        if (i3 != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "apk_install_source", i3);
        }
        return jSONObject;
    }
}
