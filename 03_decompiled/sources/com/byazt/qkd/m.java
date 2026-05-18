package com.byazt.qkd;

import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m extends st {
    public long ix;
    public String st;

    public m(String str, long j) {
        this.st = str;
        this.ix = j;
    }

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.st);
            jSONObject.put("preload_size", this.ix);
            st(jSONObject);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }
}
