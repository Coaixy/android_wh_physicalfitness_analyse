package com.byazt.cr;

import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t extends com.byazt.se.eb<JSONObject, JSONObject> {
    public WeakReference<com.byazt.hv.mp> st;

    public t(com.byazt.hv.mp mpVar) {
        this.st = new WeakReference<>(mpVar);
    }

    public JSONObject l() {
        com.byazt.hv.mp mpVar;
        JSONObject jSONObject = new JSONObject();
        try {
            WeakReference<com.byazt.hv.mp> weakReference = this.st;
            return (weakReference == null || (mpVar = weakReference.get()) == null) ? jSONObject : mpVar.gi();
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar) {
        iyVar.st("getAppManage", (com.byazt.se.eb<?, ?>) new t(mpVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        return l();
    }
}
