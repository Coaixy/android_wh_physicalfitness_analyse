package com.byazt.cr;

import androidx.annotation.NonNull;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class iy extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.tmb.zw st;

    public iy(com.byazt.tmb.zw zwVar) {
        this.st = zwVar;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.tmb.zw zwVar) {
        iyVar.st("getLiveSaasAuthStatus", (com.byazt.se.eb<?, ?>) new iy(zwVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(@NonNull JSONObject jSONObject, @NonNull com.byazt.se.re reVar) throws Exception {
        com.byazt.tmb.uh st;
        com.byazt.tmb.zw zwVar;
        JSONObject jSONObject2 = new JSONObject();
        com.byazt.tmb.iy iyVar = null;
        if (jSONObject != null) {
            try {
                st = com.byazt.tmb.uh.st(jSONObject.optJSONObject("live_info"));
                JSONObject optJSONObject = jSONObject.optJSONObject("deep_link");
                if (optJSONObject != null) {
                    iyVar = new com.byazt.tmb.iy(optJSONObject);
                }
            } catch (Throwable th) {
                com.byazt.hd.ax.k("glsas", "method:" + th.getMessage());
            }
        } else {
            st = null;
        }
        if (iyVar == null && (zwVar = this.st) != null) {
            iyVar = zwVar.ps();
        }
        if (st == null) {
            st = this.st.vn();
        }
        jSONObject2.put("has_live_silent_auth", st != null && st.l());
        jSONObject2.put("has_install_douyin", com.byazt.ie.st.st(iyVar));
        jSONObject2.put("has_live_authed", com.byazt.qd.ix.st().eb() == 2);
        boolean z = st != null && st.k();
        if (z) {
            z = com.byazt.qd.ix.st().l() == 2;
        }
        jSONObject2.put("has_playable_auth_switch", z);
        JSONObject jSONObject3 = new JSONObject();
        if (st != null) {
            jSONObject3.put("aweme_agreements", st.eb());
            jSONObject3.put("aweme_privacy", st.re());
        }
        jSONObject2.put("aweme_auth_protocol", jSONObject3);
        return jSONObject2;
    }
}
