package com.byazt.bgu;

import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {
    public static volatile dm st;

    private dm() {
    }

    public static dm st() {
        if (st == null) {
            synchronized (k.class) {
                try {
                    if (st == null) {
                        st = new dm();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void st(int i, int i2, com.byazt.js.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        com.byazt.ytr.st st2 = com.byazt.ytr.st.st(ixVar.q());
        if (st2.st("report_api_hijack", 0) == 0) {
            return;
        }
        int i3 = i2 - i;
        if (i <= 0 || i3 <= st2.st("check_api_hijack_version_code_diff", 500)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version_code_diff", i3);
            jSONObject.put("installed_version_code", i2);
            jSONObject.put("hijack_type", 1);
        } catch (JSONException e) {
            ax.st(e);
        }
        com.byazt.lt.st.st().ix("api_hijack", jSONObject, ixVar);
    }
}
