package com.byazt.yw;

import com.byazt.oeb.m;
import com.byazt.oeb.t;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1598, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends ix {
    public long ix;

    public st(k kVar) {
        super(kVar);
    }

    @Override // com.byazt.yw.ix
    public long[] ix() {
        return eb.l;
    }

    @Override // com.byazt.yw.ix
    public String k() {
        return "ab";
    }

    @Override // com.byazt.yw.ix
    public boolean l() throws JSONException {
        JSONObject st = this.st.k().st();
        if (this.st.k().sl() == 0 || st == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("header", this.st.k().st());
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("_gen_time", currentTimeMillis);
        JSONObject l = com.byazt.co.st.l(com.byazt.co.st.st(com.byazt.co.ix.st(this.st.getContext(), this.st.k().st(), this.st.mi().k(), true, com.byazt.un.st.k()), com.byazt.co.st.l), jSONObject);
        if (l == null) {
            return false;
        }
        com.byazt.un.st.sl().ix(!t.st(com.byazt.un.st.re(), l), l);
        if (m.ix) {
            m.st("getAbConfig ".concat(String.valueOf(l)), null);
        }
        this.st.k().st(l);
        this.ix = currentTimeMillis;
        return true;
    }

    @Override // com.byazt.yw.ix
    public long st() {
        long q = this.st.l().q();
        if (q < 600000) {
            q = 600000;
        }
        return this.ix + q;
    }
}
