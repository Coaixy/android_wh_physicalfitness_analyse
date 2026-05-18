package com.byazt.cr;

import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ax extends com.byazt.se.eb<JSONObject, JSONObject> {
    public JSONObject st;

    public ax(JSONObject jSONObject) {
        this.st = jSONObject;
    }

    public static void st(com.byazt.se.iy iyVar, JSONObject jSONObject) {
        iyVar.st("getData", (com.byazt.se.eb<?, ?>) new ax(jSONObject));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        return com.byazt.yj.ix.st(this.st, jSONObject);
    }
}
