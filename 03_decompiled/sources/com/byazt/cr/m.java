package com.byazt.cr;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class m extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.hv.mp ix;
    public String l;
    public com.byazt.tmb.zw st;

    public m(com.byazt.tmb.zw zwVar, com.byazt.hv.mp mpVar, String str) {
        this.st = zwVar;
        this.ix = mpVar;
        this.l = str;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.tmb.zw zwVar, com.byazt.hv.mp mpVar) {
        iyVar.st("getEstimatedInteractionAreaInfo", (com.byazt.se.eb<?, ?>) new m(zwVar, mpVar, "getEstimatedInteractionAreaInfo"));
        iyVar.st("interactionAreaInfo", (com.byazt.se.eb<?, ?>) new m(zwVar, mpVar, "interactionAreaInfo"));
    }

    @Override // com.byazt.se.eb
    @Nullable
    public JSONObject st(@NonNull JSONObject jSONObject, @NonNull com.byazt.se.re reVar) throws Exception {
        com.byazt.tmb.e eVar;
        com.byazt.tmb.e eVar2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        com.byazt.qe.m l = this.ix.l();
        String str = this.l;
        str.hashCode();
        if (!str.equals("interactionAreaInfo")) {
            if (str.equals("getEstimatedInteractionAreaInfo") && l != null) {
                return l.getEstimatedInteractionAreaInfo();
            }
            return null;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("areas");
        if (optJSONArray == null || optJSONArray.length() <= 0 || (jSONObject3 = optJSONArray.getJSONObject(0)) == null) {
            eVar = null;
            eVar2 = null;
        } else {
            eVar = com.byazt.tmb.e.st(jSONObject3);
            if (l != null) {
                l.setEasyPlayInteractionAreaInfo(eVar);
                eVar2 = com.byazt.tmb.e.st(l.getEstimatedInteractionAreaInfo());
            } else {
                eVar2 = null;
            }
        }
        if (eVar2 == null) {
            if (l == null) {
                return null;
            }
            l.st(com.byazt.tmb.e.ix(null, eVar), 1.0d);
            this.ix.ix("canMakeVisiable", (JSONObject) null);
            return null;
        }
        if (eVar == null) {
            l.st(null, -1.0d);
            l.l();
            this.ix.ix("expressWebviewRecycle", (JSONObject) null);
            return null;
        }
        double st = com.byazt.tmb.e.st(eVar2, eVar);
        double d = eVar.l * eVar.k;
        double d2 = eVar2.l * eVar2.k;
        if (d2 == 0.0d) {
            l.st(com.byazt.tmb.e.ix(eVar2, eVar), 1.0d);
            jSONObject2 = null;
            this.ix.ix("canMakeVisiable", (JSONObject) null);
        } else {
            jSONObject2 = null;
            if (d == 0.0d) {
                l.st(null, -1.0d);
                l.l();
                this.ix.ix("expressWebviewRecycle", (JSONObject) null);
            } else {
                double d3 = st / d;
                boolean z = d3 >= 0.8d;
                com.byazt.hd.ax.st("xeasy", "A:" + d2 + " B:" + d + " o:" + st + " R:" + d3);
                if (!z) {
                    l.st(null, -1.0d);
                    l.l();
                    this.ix.ix("expressWebviewRecycle", (JSONObject) null);
                    return null;
                }
                l.st(com.byazt.tmb.e.ix(eVar2, eVar), (st - d2) / d2);
                this.ix.ix("canMakeVisiable", (JSONObject) null);
                return null;
            }
        }
        return jSONObject2;
    }
}
