package com.byazt.ij;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.openalliance.ad.constant.bf;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1280, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public float eb;
    public int ix;
    public float k;
    public long l;
    public int st;

    public ix(JSONObject jSONObject) {
        this.st = 0;
        this.ix = 0;
        this.l = 0L;
        this.k = 0.1f;
        this.eb = 0.1f;
        if (jSONObject == null) {
            return;
        }
        this.st = jSONObject.optInt(CrashHianalyticsData.TIME);
        this.ix = jSONObject.optInt("type");
        this.l = jSONObject.optLong("duration");
        this.k = (float) jSONObject.optDouble("intensity");
        this.eb = (float) jSONObject.optDouble(bf.ar);
        if (this.ix == 1 || this.l < 100) {
            st(100L);
        }
    }

    public int getType() {
        return this.ix;
    }

    public long ix() {
        return this.l;
    }

    public float k() {
        return this.eb;
    }

    public float l() {
        return this.k;
    }

    public int st() {
        return this.st;
    }

    public void st(long j) {
        this.l = j;
    }
}
