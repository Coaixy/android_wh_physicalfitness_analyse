package com.byazt.cr;

import com.byazt.se.k;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm extends com.byazt.se.k<JSONObject, JSONObject> {
    public com.byazt.tmb.zw ix;
    public com.byazt.ww.k l;
    public WeakReference<com.byazt.hv.mp> st;

    public dm(com.byazt.hv.mp mpVar, com.byazt.tmb.zw zwVar) {
        this.st = new WeakReference<>(mpVar);
        this.ix = zwVar;
    }

    @Override // com.byazt.se.k
    public void k() {
    }

    public static void st(com.byazt.se.iy iyVar, final com.byazt.hv.mp mpVar, final com.byazt.tmb.zw zwVar) {
        iyVar.st("getNetworkData", new k.ix() { // from class: com.byazt.cr.dm.1
            @Override // com.byazt.se.k.ix
            public com.byazt.se.k st() {
                return new dm(com.byazt.hv.mp.this, zwVar);
            }
        });
    }

    @Override // com.byazt.se.k
    public void st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        com.byazt.hv.mp mpVar = this.st.get();
        if (mpVar == null) {
            l();
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        this.l = new com.byazt.ww.k() { // from class: com.byazt.cr.dm.2
            @Override // com.byazt.ww.k
            public void st(boolean z, List<com.byazt.tmb.zw> list, boolean z2) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (z) {
                        jSONObject2.put("creatives", com.byazt.hv.mp.st(list));
                        jSONObject2.put("is_cache", z2);
                        if (z2) {
                            jSONObject2.put("prefetch_opt_time", currentTimeMillis - com.byazt.xj.ix.st().l(dm.this.ix));
                        }
                        dm.this.st((dm) jSONObject2);
                    } else {
                        dm.this.st((dm) jSONObject2);
                    }
                    com.byazt.hv.dm.iy().rt();
                } catch (Throwable th) {
                    com.byazt.hd.ax.l("DoGetAdsFromNetwork", "onAdLoaded error", th);
                }
            }
        };
        if (jSONObject != null && jSONObject.optBoolean("is_first_request", false) && com.byazt.xj.ix.st().st(this.ix, this.l)) {
            return;
        }
        mpVar.st(jSONObject, this.l);
    }
}
