package com.byazt.lja;

import android.os.Message;
import com.byazt.hd.ab;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.hd.x;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1131, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends st implements ab.st {
    public x ix;
    public final ab st = new ab(lg.st().getLooper(), this);

    public void st(JSONObject jSONObject, int i) {
        int st = st(i);
        if (ix(i)) {
            st(jSONObject, com.byazt.bq.st.st().ix(), st);
        } else if (l(i)) {
            st(jSONObject, com.byazt.bq.st.st().l(), st);
        }
    }

    private void st(JSONObject jSONObject, long j, long j2) {
        if (System.currentTimeMillis() - j > j2) {
            this.ix = st();
            this.st.removeCallbacksAndMessages(null);
            this.st.sendEmptyMessage(1);
        }
    }

    private x st() {
        x xVar = new x(jf.getContext(), 1, dm.iy().eb());
        boolean st = xVar.st(0);
        ax.ix("csj_sen", "reg res:".concat(String.valueOf(st)));
        if (st) {
            return xVar;
        }
        st(0, System.currentTimeMillis(), 0L);
        xVar.ix(0);
        return null;
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            x xVar = this.ix;
            if (xVar != null) {
                xVar.ix(0);
            }
            st(3, 0L, System.currentTimeMillis());
            return;
        }
        x xVar2 = this.ix;
        if (xVar2 == null) {
            return;
        }
        xVar2.st(new x.l() { // from class: com.byazt.lja.ix.1
            @Override // com.byazt.hd.x.l
            public void st() {
                ix.this.st(1, System.currentTimeMillis(), 0L);
                if (ix.this.st != null) {
                    ix.this.st.removeCallbacksAndMessages(null);
                }
                if (ix.this.ix != null) {
                    ix.this.ix.ix(0);
                }
            }
        });
        this.st.sendEmptyMessageDelayed(2, st(jf.ix().co()));
    }
}
