package com.byazt.cr;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends com.byazt.se.eb<JSONObject, JSONObject> {
    public com.byazt.hv.mp l;
    public AtomicBoolean st = new AtomicBoolean(false);
    public AtomicBoolean ix = new AtomicBoolean(false);

    public k(com.byazt.hv.mp mpVar) {
        this.l = mpVar;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar) {
        iyVar.st("businessStatusNotify", (com.byazt.se.eb<?, ?>) new k(mpVar));
    }

    @Override // com.byazt.se.eb
    @Nullable
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null || this.l == null) {
            return jSONObject2;
        }
        int optInt = jSONObject.optInt("status", 0);
        if (optInt == 0) {
            this.l.re(0);
        } else if (optInt == 1) {
            int optInt2 = jSONObject.optInt("completed", 0);
            int optInt3 = jSONObject.optInt("finished", 0);
            if (optInt2 == 1 && this.st.compareAndSet(false, true)) {
                this.l.re(1);
            }
            if (optInt3 == 1 && this.ix.compareAndSet(false, true)) {
                this.l.re(2);
            }
        }
        return jSONObject2;
    }
}
