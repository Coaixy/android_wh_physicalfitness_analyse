package com.byazt.wq;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1736, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static void st(com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, Map<String, Object> map) {
        if (com.byazt.cm.ix.ix().tp()) {
            String q = ixVar != null ? ixVar.q() : null;
            ix gu = com.byazt.cm.ix.ix().gu();
            if (gu != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("lt_days", Integer.valueOf(gu.st()));
                    jSONObject.putOpt("rule_id", gu.l(q));
                } catch (Exception e) {
                    com.byazt.orw.ix.k("AdLoadEventManager", "put 元素 异常：" + e.getMessage());
                }
                try {
                    jSONObject.putOpt("score", Float.valueOf(com.byazt.cm.st.v().st(q)));
                } catch (Exception e2) {
                    com.byazt.orw.ix.k("AdLoadEventManager", "put 元素异常：" + e2.getMessage());
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("dis_c", Integer.valueOf(st.ix(q)));
                    jSONObject2.putOpt("ins_d", Integer.valueOf(st.eb()));
                    jSONObject2.putOpt("act_d", Integer.valueOf(st.ix()));
                    jSONObject2.putOpt("act_times", Integer.valueOf(st.k()));
                    jSONObject.putOpt("active_target", jSONObject2);
                } catch (Exception e3) {
                    com.byazt.orw.ix.k("AdLoadEventManager", "put 元素异常：" + e3.getMessage());
                }
                if (ixVar != null && ixVar.y() != null) {
                    Map<String, Object> y = ixVar.y();
                    if (y.containsKey(MediationConstant.KEY_USE_POLICY)) {
                        try {
                            jSONObject.putOpt("user_enter", y.get(MediationConstant.KEY_USE_POLICY));
                        } catch (Exception e4) {
                            com.byazt.orw.ix.k("AdLoadEventManager", "put 元素异常：" + e4.getMessage());
                        }
                    }
                }
                map.put("dynamic_policy", jSONObject);
            }
        }
    }
}
