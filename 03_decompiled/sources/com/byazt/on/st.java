package com.byazt.on;

import android.app.Dialog;
import com.byazt.tmb.a;
import com.byazt.tmb.zw;
import com.byazt.uj.re;
import com.byazt.vl.ax;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.mi.st {
    public final zw st;

    public st(zw zwVar) {
        this.st = zwVar;
    }

    @Override // com.byazt.mi.st
    public boolean st(String str, Dialog dialog) {
        return false;
    }

    @Override // com.byazt.mi.st
    public boolean st(re reVar, String str, Dialog dialog) {
        if (!"7:1".equals(reVar.st())) {
            return false;
        }
        ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.on.st.1
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                com.byazt.ir.ix st = com.byazt.ir.ix.ix().st("stats_feedback_cannot_close");
                if (st.this.st != null) {
                    st.re(st.this.st.kr()).dm(st.this.st.oe());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("render_control", a.ix(st.this.st));
                    jSONObject.put("ad_info", st.this.st.hx());
                    jSONObject.put("render_sequence", a.ix(st.this.st));
                    st.ix(jSONObject.toString());
                }
                return st;
            }
        }, "stats_feedback_cannot_close");
        return true;
    }

    public static void st(com.byazt.ld.ix ixVar, zw zwVar) {
        if (ixVar == null || zwVar == null) {
            return;
        }
        ixVar.st(new st(zwVar));
    }
}
