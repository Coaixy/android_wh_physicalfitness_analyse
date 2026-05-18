package com.byazt.cr;

import com.byazt.se.k;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg extends com.byazt.se.k<JSONObject, JSONObject> {
    public WeakReference<com.byazt.hv.mp> st;

    public lg(com.byazt.hv.mp mpVar) {
        this.st = new WeakReference<>(mpVar);
    }

    @Override // com.byazt.se.k
    public void k() {
    }

    public static void st(com.byazt.se.iy iyVar, final com.byazt.hv.mp mpVar) {
        iyVar.st("newClickEvent", new k.ix() { // from class: com.byazt.cr.lg.1
            @Override // com.byazt.se.k.ix
            public com.byazt.se.k st() {
                return new lg(com.byazt.hv.mp.this);
            }
        });
    }

    @Override // com.byazt.se.k
    public void st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        com.byazt.hv.mp mpVar = this.st.get();
        if (mpVar == null) {
            l();
        } else {
            mpVar.dm(jSONObject);
        }
    }
}
