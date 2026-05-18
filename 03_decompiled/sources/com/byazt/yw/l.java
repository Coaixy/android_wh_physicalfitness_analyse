package com.byazt.yw;

import com.byazt.oeb.t;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1598, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends ix {
    public l(k kVar) {
        super(kVar);
    }

    @Override // com.byazt.yw.ix
    public long[] ix() {
        return eb.l;
    }

    @Override // com.byazt.yw.ix
    public String k() {
        return "c";
    }

    @Override // com.byazt.yw.ix
    public boolean l() throws JSONException {
        JSONObject st = this.st.k().st();
        if (this.st.k().sl() == 0 || st == null || this.st.l().dm() + 21600000 > System.currentTimeMillis()) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("header", st);
        jSONObject.put("_gen_time", System.currentTimeMillis());
        JSONObject ix = com.byazt.co.st.ix(com.byazt.co.st.st(com.byazt.co.ix.st(this.st.getContext(), this.st.k().st(), this.st.mi().l(), true, com.byazt.un.st.k()), com.byazt.co.st.l), jSONObject);
        com.byazt.un.st.sl().st(!t.st(ix, this.st.l().mi()), ix);
        if (ix == null) {
            return false;
        }
        this.st.l().st(ix);
        return true;
    }

    @Override // com.byazt.yw.ix
    public long st() {
        return this.st.l().dm() + 21600000;
    }
}
