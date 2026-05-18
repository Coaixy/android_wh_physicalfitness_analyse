package com.byazt.cr;

import android.text.TextUtils;
import com.byazt.pw.BaseConstants;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 172})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class j extends com.byazt.se.eb<JSONObject, JSONObject> {
    public final com.byazt.hv.mp st;

    public j(com.byazt.hv.mp mpVar) {
        this.st = mpVar;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar) {
        iyVar.st("sendLog", (com.byazt.se.eb<?, ?>) new j(mpVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        long j;
        JSONObject jSONObject2;
        com.byazt.ww.eb ebVar;
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (jSONObject != null) {
                JSONObject optJSONObject = jSONObject.optJSONObject("extJson");
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString(com.huawei.openalliance.ad.constant.x.cy);
                    String optString2 = optJSONObject.optString("tag");
                    String optString3 = optJSONObject.optString("label");
                    if (!this.st.re(optString3)) {
                        jSONObject3.put("code", 1);
                        jSONObject3.put("msg", "is not reportclickother");
                        return jSONObject3;
                    }
                    com.byazt.tmb.zw dm = this.st.dm();
                    if (com.byazt.tmb.ut.ix(dm) && TextUtils.equals(optString3, "track")) {
                        jSONObject3.put("code", 1);
                        jSONObject3.put("msg", "track is not send");
                        return jSONObject3;
                    }
                    long j2 = 0;
                    try {
                        j = Long.parseLong(optJSONObject.optString("value"));
                    } catch (Exception unused) {
                        j = 0;
                    }
                    if (j == 0 && dm != null) {
                        try {
                            j = Long.parseLong(dm.yj());
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        j2 = Long.parseLong(optJSONObject.optString("ext_value"));
                    } catch (Exception unused3) {
                    }
                    long j3 = j2;
                    JSONObject jSONObject4 = new JSONObject();
                    String optString4 = optJSONObject.optString(BaseConstants.EVENT_LABEL_EXTRA);
                    if (!TextUtils.isEmpty(optString4)) {
                        try {
                            jSONObject4 = new JSONObject(optString4);
                        } catch (Exception unused4) {
                        }
                    }
                    this.st.st(optString3, jSONObject4);
                    if ("click".equals(optString3)) {
                        jSONObject2 = this.st.t(jSONObject4);
                        WeakReference<com.byazt.ww.eb> m = this.st.m();
                        if (m != null && (ebVar = m.get()) != null) {
                            ebVar.ix();
                        }
                    } else {
                        jSONObject2 = jSONObject4;
                    }
                    String st = this.st.st(optString2, optString3);
                    String optString5 = jSONObject2.optString("log_extra");
                    if (dm != null && optString3.contains("sanfang") && TextUtils.isEmpty(optString5)) {
                        jSONObject2.putOpt("log_extra", dm.oe());
                    }
                    com.byazt.zc.k.st(optString, st, optString3, j, j3, jSONObject2, this.st.by());
                    jSONObject3.put("code", 0);
                } else {
                    jSONObject3.put("code", 1);
                    jSONObject3.put("msg", "extJson is null");
                }
            } else {
                jSONObject3.put("code", 1);
                jSONObject3.put("msg", "params is null");
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            jSONObject3.put("code", 1);
            jSONObject3.put("msg", "exception: " + th.getMessage());
        }
        return jSONObject3;
    }
}
