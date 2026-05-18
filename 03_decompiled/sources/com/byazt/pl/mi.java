package com.byazt.pl;

import com.byazt.hd.ax;
import com.byazt.ty.t;
import com.huawei.hms.ads.ClickAreaSource;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 265, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements dm {
    public com.byazt.qf.ix st;

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(t tVar) {
        try {
            JSONObject eb = tVar.eb();
            JSONObject jSONObject = new JSONObject(eb.optString("template_Plugin"));
            JSONObject optJSONObject = eb.optJSONObject(ClickAreaSource.CREATIVE);
            com.byazt.ft.dm st = new re(jSONObject, optJSONObject, eb.optJSONObject("AdSize"), new JSONObject(eb.optString("diff_template_Plugin"))).st(tVar.k(), tVar.t(), optJSONObject.optDouble("score_exact_i18n"), optJSONObject.optString("comment_num_i18n"), tVar);
            try {
                JSONObject jSONObject2 = new JSONObject(optJSONObject.optString("dynamic_creative"));
                st.st(jSONObject2.optString("color"));
                st.st(jSONObject2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.st.st(st);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.pl.dm
    public void st(com.byazt.qf.ix ixVar) {
        this.st = ixVar;
    }

    @Override // com.byazt.pl.dm
    public void st(final t tVar) {
        if (tVar.ek() == 1) {
            ix(tVar);
        } else {
            com.byazt.qh.eb.st(new com.byazt.id.lg("dynamicparse") { // from class: com.byazt.pl.mi.1
                @Override // java.lang.Runnable
                public void run() {
                    mi.this.ix(tVar);
                }
            }, 5);
        }
    }
}
