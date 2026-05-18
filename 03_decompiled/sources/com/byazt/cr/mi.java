package com.byazt.cr;

import com.byazt.se.k;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi extends com.byazt.se.k<JSONObject, JSONObject> {
    public WeakReference<com.byazt.hv.mp> st;

    public mi(com.byazt.hv.mp mpVar) {
        this.st = new WeakReference<>(mpVar);
    }

    @Override // com.byazt.se.k
    public void k() {
    }

    public static void st(com.byazt.se.iy iyVar, final com.byazt.hv.mp mpVar) {
        iyVar.st("commonConvert", new k.ix() { // from class: com.byazt.cr.mi.1
            @Override // com.byazt.se.k.ix
            public com.byazt.se.k st() {
                return new mi(com.byazt.hv.mp.this);
            }
        });
    }

    @Override // com.byazt.se.k
    public void st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        com.byazt.ow.st mp;
        JSONObject ix;
        com.byazt.hv.dm.iy().rt();
        JSONObject jSONObject2 = new JSONObject();
        try {
            WeakReference<com.byazt.hv.mp> weakReference = this.st;
            if (weakReference == null) {
                com.byazt.vl.ax.st().st("commonConvert", "js", 1, jSONObject2);
                com.byazt.qd.ix.st().k(null);
                return;
            }
            com.byazt.hv.mp mpVar = weakReference.get();
            if (mpVar == null) {
                l();
                com.byazt.vl.ax.st().st("commonConvert", "js", 2, jSONObject2);
                com.byazt.qd.ix.st().k(null);
                return;
            }
            if (jSONObject == null) {
                com.byazt.vl.ax.st().st("commonConvert", "js", 3, jSONObject2);
                com.byazt.qd.ix.st().k(null);
                return;
            }
            com.byazt.tmb.zw st = com.byazt.hv.st.st(jSONObject);
            int optInt = jSONObject.optInt("j_live_saas_param_interaction_type", -1);
            int optInt2 = jSONObject.optInt("j_download_adapter_mode", 0);
            int optInt3 = jSONObject.optInt("j_common_convert_source", 0);
            if (st == null) {
                com.byazt.vl.ax.st().st("commonConvert", "js", 4, jSONObject2);
                com.byazt.qd.ix.st().k(st);
                return;
            }
            st.st(true);
            jSONObject2.putOpt("live_interaction_type", Integer.valueOf(st.tj()));
            jSONObject2.putOpt(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, st.oe());
            if (st.sc() == null && (mp = st.mp()) != null && (ix = mp.ix()) != null) {
                st.st(com.byazt.tmb.ax.st(ix));
            }
            mpVar.st(optInt3, st, optInt, optInt2);
            com.byazt.vl.ax.st().st("commonConvert", "js", 0, jSONObject2);
            com.byazt.qd.ix.st().k(st);
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 200);
                st((mi) jSONObject3);
            } catch (Exception e) {
                com.byazt.hd.ax.st("xeasy", e.getMessage());
            }
        } catch (Throwable th) {
            com.byazt.vl.ax.st().st("commonConvert", "js", 0, jSONObject2);
            com.byazt.qd.ix.st().k(null);
            throw th;
        }
    }
}
