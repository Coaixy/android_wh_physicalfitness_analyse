package com.kwad.sdk.core.b.a;

import com.kwad.components.ad.j.b;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class gu implements com.kwad.sdk.core.d<b.a> {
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
        aVar.MI = jSONObject.optString("device_model");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(aVar.MI)) {
            aVar.MI = "";
        }
        aVar.MJ = jSONObject.optString(com.umeng.analytics.pro.bm.F);
        if (obj.toString().equals(aVar.MJ)) {
            aVar.MJ = "";
        }
        aVar.MK = jSONObject.optString("os_version");
        if (obj.toString().equals(aVar.MK)) {
            aVar.MK = "";
        }
        aVar.ML = jSONObject.optString("rom_name");
        if (obj.toString().equals(aVar.ML)) {
            aVar.ML = "";
        }
        aVar.MM = jSONObject.optString("device_id");
        if (obj.toString().equals(aVar.MM)) {
            aVar.MM = "";
        }
        aVar.status = jSONObject.optInt("status");
        aVar.MN = jSONObject.optString("install_check_record");
        if (obj.toString().equals(aVar.MN)) {
            aVar.MN = "";
        }
        aVar.MO = jSONObject.optString("local_installer_pkgs");
        if (obj.toString().equals(aVar.MO)) {
            aVar.MO = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(b.a aVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = aVar.MI;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "device_model", aVar.MI);
        }
        String str2 = aVar.MJ;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, com.umeng.analytics.pro.bm.F, aVar.MJ);
        }
        String str3 = aVar.MK;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "os_version", aVar.MK);
        }
        String str4 = aVar.ML;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "rom_name", aVar.ML);
        }
        String str5 = aVar.MM;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "device_id", aVar.MM);
        }
        int i = aVar.status;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "status", i);
        }
        String str6 = aVar.MN;
        if (str6 != null && !str6.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "install_check_record", aVar.MN);
        }
        String str7 = aVar.MO;
        if (str7 != null && !str7.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "local_installer_pkgs", aVar.MO);
        }
        return jSONObject;
    }
}
