package com.kwad.sdk.core.b.a;

import com.kwad.sdk.monitor.b;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class lh implements com.kwad.sdk.core.d<b.C0811b> {
    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ void a(b.C0811b c0811b, JSONObject jSONObject) {
        a2(c0811b, jSONObject);
    }

    @Override // com.kwad.sdk.core.d
    public final /* bridge */ /* synthetic */ JSONObject b(b.C0811b c0811b, JSONObject jSONObject) {
        return b2(c0811b, jSONObject);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static void a2(b.C0811b c0811b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c0811b.bii = jSONObject.optInt("enable_monitor");
        c0811b.bij = jSONObject.optString("c_sc_name");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c0811b.bij)) {
            c0811b.bij = "";
        }
        c0811b.bik = jSONObject.optString("c_pcl_name");
        if (obj.toString().equals(c0811b.bik)) {
            c0811b.bik = "";
        }
        c0811b.bil = jSONObject.optString("m_gam_name");
        if (obj.toString().equals(c0811b.bil)) {
            c0811b.bil = "";
        }
        c0811b.bim = jSONObject.optString("m_gsv_name");
        if (obj.toString().equals(c0811b.bim)) {
            c0811b.bim = "";
        }
        c0811b.bin = jSONObject.optString("m_gpv_name");
        if (obj.toString().equals(c0811b.bin)) {
            c0811b.bin = "";
        }
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    private static JSONObject b2(b.C0811b c0811b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = c0811b.bii;
        if (i != 0) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "enable_monitor", i);
        }
        String str = c0811b.bij;
        if (str != null && !str.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "c_sc_name", c0811b.bij);
        }
        String str2 = c0811b.bik;
        if (str2 != null && !str2.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "c_pcl_name", c0811b.bik);
        }
        String str3 = c0811b.bil;
        if (str3 != null && !str3.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "m_gam_name", c0811b.bil);
        }
        String str4 = c0811b.bim;
        if (str4 != null && !str4.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "m_gsv_name", c0811b.bim);
        }
        String str5 = c0811b.bin;
        if (str5 != null && !str5.equals("")) {
            com.kwad.sdk.utils.ac.putValue(jSONObject, "m_gpv_name", c0811b.bin);
        }
        return jSONObject;
    }
}
