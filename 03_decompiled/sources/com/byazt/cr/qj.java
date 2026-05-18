package com.byazt.cr;

import androidx.annotation.Nullable;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 11})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class qj extends com.byazt.se.eb<JSONObject, JSONObject> {
    public final com.byazt.hv.mp st;

    public qj(com.byazt.hv.mp mpVar) {
        this.st = mpVar;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar) {
        iyVar.st("pageFinished", (com.byazt.se.eb<?, ?>) new qj(mpVar));
    }

    @Override // com.byazt.se.eb
    @Nullable
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        com.byazt.hv.mp mpVar = this.st;
        if (mpVar != null) {
            mpVar.ax();
        }
        return jSONObject2;
    }
}
