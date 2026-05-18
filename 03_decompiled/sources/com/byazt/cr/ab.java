package com.byazt.cr;

import com.byazt.qc.SSWebView;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ab extends com.byazt.se.eb<JSONObject, JSONObject> {
    public WeakReference<SSWebView> st;

    public ab(SSWebView sSWebView) {
        this.st = new WeakReference<>(sSWebView);
    }

    public static void st(com.byazt.se.iy iyVar, SSWebView sSWebView) {
        iyVar.st("preventTouchEvent", (com.byazt.se.eb<?, ?>) new ab(sSWebView));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean optBoolean = jSONObject.optBoolean("isPrevent", false);
            SSWebView sSWebView = this.st.get();
            if (sSWebView != null) {
                sSWebView.setIsPreventTouchEvent(optBoolean);
                jSONObject2.put("success", true);
            } else {
                jSONObject2.put("success", false);
            }
        } catch (Throwable unused) {
            jSONObject2.put("success", false);
        }
        return jSONObject2;
    }
}
