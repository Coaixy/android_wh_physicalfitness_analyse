package com.byazt.yrd;

import com.byazt.hd.ax;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 156, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static void ix(String str, long j) {
        st(str, null, j);
    }

    public static void st(String str, long j) {
        com.byazt.bgu.eb eb = com.byazt.bgu.re.st().eb(j);
        if (eb.x()) {
            return;
        }
        eb.l.setRefer(str);
        com.byazt.lt.st.st().ix("lp_app_dialog_click", eb);
    }

    public static void st(String str, JSONObject jSONObject, long j) {
        com.byazt.lt.st.st().ix(str, jSONObject, com.byazt.bgu.re.st().eb(j));
    }

    public static void st(String str, com.byazt.bgu.eb ebVar) {
        com.byazt.lt.st.st().ix(str, ebVar);
    }

    public static void st(int i, com.byazt.bgu.eb ebVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("error_code", Integer.valueOf(i));
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.lt.st.st().ix("lp_compliance_error", jSONObject, ebVar);
    }

    public static void st(int i, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("error_code", Integer.valueOf(i));
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.lt.st.st().ix("lp_compliance_error", jSONObject, com.byazt.bgu.re.st().eb(j));
    }
}
