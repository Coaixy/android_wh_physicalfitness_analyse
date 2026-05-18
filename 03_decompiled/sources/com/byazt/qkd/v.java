package com.byazt.qkd;

import com.baidu.mobads.sdk.internal.d;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 270, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v extends st {
    public String eb;
    public long ix;
    public int k;
    public long l;
    public String re;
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
            jSONObject.put("error_code", this.k);
            jSONObject.put("error_message", this.eb);
            jSONObject.put("error_message_server", this.re);
            st(jSONObject);
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    public void ix(long j) {
        this.l = j;
    }

    public void l(String str) {
        this.re = str;
    }

    public void st(String str) {
        this.st = str;
    }

    public void ix(String str) {
        this.eb = str;
    }

    public void st(long j) {
        this.ix = j;
    }

    public void st(int i) {
        this.k = i;
    }
}
