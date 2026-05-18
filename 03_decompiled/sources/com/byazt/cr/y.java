package com.byazt.cr;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 193})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class y extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.gx.ix st;

    public y(com.byazt.gx.ix ixVar) {
        this.st = ixVar;
    }

    public JSONObject l() {
        return new JSONObject();
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.gx.ix ixVar) {
        iyVar.st("RendUgenDownloadDialogState", (com.byazt.se.eb<?, ?>) new y(ixVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        st(jSONObject);
        return l();
    }

    private void st(JSONObject jSONObject) {
        if (jSONObject == null || this.st == null) {
            return;
        }
        int optInt = jSONObject.optInt("code");
        if (optInt == 200) {
            this.st.st();
        } else {
            this.st.st(optInt, jSONObject.optString(MediationConstant.KEY_ERROR_MSG));
        }
    }
}
