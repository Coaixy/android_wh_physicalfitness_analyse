package com.byazt.gfo;

import com.byazt.hd.ax;
import com.huawei.openalliance.ad.constant.ba;
import java.io.File;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 189, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public long eb;
    public String ix;
    public long k;
    public String l;
    public long st;

    public st(JSONObject jSONObject) {
        this.st = jSONObject.optLong(ba.D);
        this.ix = jSONObject.optString("url");
        this.l = jSONObject.optString("file_hash");
        this.k = jSONObject.optLong("effective_time");
        this.eb = jSONObject.optLong("expiration_time");
    }

    public JSONObject eb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ba.D, this.st);
            jSONObject.put("url", this.ix);
            jSONObject.put("file_hash", this.l);
            jSONObject.put("effective_time", this.k);
            jSONObject.put("expiration_time", this.eb);
        } catch (Exception e) {
            ax.ix("BrandVideo", e.getMessage());
        }
        return jSONObject;
    }

    public String ix() {
        return this.l;
    }

    public boolean k() {
        return System.currentTimeMillis() >= this.eb;
    }

    public long l() {
        return this.k;
    }

    public String st() {
        return this.ix;
    }

    public boolean ix(String str) {
        File file = new File(str, this.l);
        if (!file.exists()) {
            return false;
        }
        try {
            return file.delete();
        } catch (Exception unused) {
            return false;
        }
    }

    public long st(String str) {
        File file = new File(str, this.l);
        return file.exists() ? file.lastModified() : System.currentTimeMillis();
    }
}
