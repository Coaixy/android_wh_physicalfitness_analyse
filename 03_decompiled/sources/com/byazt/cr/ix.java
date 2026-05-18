package com.byazt.cr;

import com.byazt.qc.SSWebView;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends com.byazt.se.eb<JSONObject, JSONObject> {
    public String ix;
    public SSWebView st;

    public ix(SSWebView sSWebView, String str) {
        this.st = sSWebView;
        this.ix = str;
    }

    public JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (com.byazt.hv.dm.iy().ix(com.byazt.hv.jf.getContext()) && this.st != null) {
                jSONObject.put("code", 0);
                jSONObject.put("codeMsg", "success");
                this.st.st(2, com.byazt.hv.dm.iy().eb());
                return jSONObject;
            }
            jSONObject.put("code", -1);
            jSONObject.put("codeMsg", "unavailable");
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static void st(com.byazt.se.iy iyVar, SSWebView sSWebView, String str) {
        iyVar.st("start_twist_observer", (com.byazt.se.eb<?, ?>) new ix(sSWebView, str));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        return l();
    }
}
