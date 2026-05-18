package com.byazt.tmb;

import com.umeng.socialize.net.dplus.CommonNetImpl;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 145})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class jf {
    public int st = 1;
    public int ix = 1;

    public void ix(int i) {
        this.ix = i;
    }

    public JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ah", this.st);
            jSONObject.put(CommonNetImpl.AM, this.ix);
        } catch (Exception e) {
            com.byazt.hd.ax.l(e.toString());
        }
        return jSONObject;
    }

    public void st(int i) {
        this.st = i;
    }

    public boolean ix() {
        return this.ix == 1;
    }

    public boolean st() {
        return this.st == 1;
    }
}
