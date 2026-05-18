package com.byazt.cr;

import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class f extends com.byazt.se.eb<JSONObject, JSONObject> {
    public WeakReference<com.byazt.hv.mp> st;

    public f(com.byazt.hv.mp mpVar) {
        this.st = new WeakReference<>(mpVar);
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar) {
        iyVar.st("getPlayTimeCurrent", (com.byazt.se.eb<?, ?>) new f(mpVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<com.byazt.hv.mp> weakReference = this.st;
        if (weakReference != null && weakReference.get() != null) {
            com.byazt.hv.mp mpVar = this.st.get();
            jSONObject2.put("currentTime", mpVar != null ? mpVar.y() : 0);
        }
        return jSONObject2;
    }
}
