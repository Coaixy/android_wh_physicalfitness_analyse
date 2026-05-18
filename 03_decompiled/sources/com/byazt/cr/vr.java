package com.byazt.cr;

import android.os.Handler;
import android.os.Looper;
import com.byazt.se.k;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 188})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class vr extends com.byazt.se.k<JSONObject, JSONObject> {
    public com.byazt.tmb.zw ix;
    public long k;
    public com.byazt.ww.re l;
    public WeakReference<com.byazt.hv.mp> st;

    public vr(com.byazt.hv.mp mpVar, com.byazt.tmb.zw zwVar) {
        this.st = new WeakReference<>(mpVar);
        this.ix = zwVar;
    }

    @Override // com.byazt.se.k
    public void k() {
    }

    public static void st(com.byazt.se.iy iyVar, final com.byazt.hv.mp mpVar, final com.byazt.tmb.zw zwVar) {
        iyVar.st("requestVideoDelayCallback", new k.ix() { // from class: com.byazt.cr.vr.1
            @Override // com.byazt.se.k.ix
            public com.byazt.se.k st() {
                return new vr(com.byazt.hv.mp.this, zwVar);
            }
        });
    }

    @Override // com.byazt.se.k
    public void st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        com.byazt.hv.mp mpVar = this.st.get();
        if (mpVar != null && jSONObject != null) {
            this.l = new com.byazt.ww.re() { // from class: com.byazt.cr.vr.2
                @Override // com.byazt.ww.re
                public void st() {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byazt.cr.vr.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                vr.this.st((vr) new JSONObject());
                            } catch (Exception e) {
                                com.byazt.hd.ax.k("requestVideoDelay", e.getMessage());
                            }
                        }
                    }, vr.this.k);
                }
            };
            int optInt = jSONObject.optInt("delay", -1);
            if (optInt < 0) {
                return;
            }
            this.k = optInt;
            if (mpVar.l() != null && mpVar.l().E_()) {
                this.l.st();
                return;
            } else {
                mpVar.st(this.l);
                return;
            }
        }
        l();
    }
}
