package com.byazt.qkd;

import com.baidu.mobads.sdk.internal.d;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t extends st {
    public long ix;
    public long k;
    public long l;
    public String st;

    @Override // com.byazt.qkd.k
    public void a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.st);
            jSONObject.put("preload_size", this.ix);
            jSONObject.put(d.b, this.l);
            jSONObject.put("local_cache", this.k);
            st(jSONObject);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public void ix(long j) {
        this.l = j;
    }

    public void l(long j) {
        this.k = j;
    }

    public void st(String str) {
        this.st = str;
    }

    public void st(long j) {
        this.ix = j;
    }
}
