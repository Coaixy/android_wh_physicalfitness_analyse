package com.byazt.lja;

import com.byazt.hd.x;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.nf.mi;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1131, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    /* JADX INFO: Access modifiers changed from: private */
    public x st() {
        x xVar = new x(jf.getContext(), 1, dm.iy().eb());
        boolean st = xVar.st(0);
        st(st ? 1 : 0, System.currentTimeMillis(), 0L);
        try {
            xVar.ix(0);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void st(JSONObject jSONObject, int i) {
        if (System.currentTimeMillis() - com.byazt.bq.st.st().ix() > st(i)) {
            mi.st(new lg("reg_sensor") { // from class: com.byazt.lja.l.1
                @Override // java.lang.Runnable
                public void run() {
                    l.this.st();
                }
            });
        }
    }
}
