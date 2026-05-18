package com.byazt.o;

import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 179, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public int dm;
    public String ix;
    public String st;
    public long l = -2147483648L;
    public int k = Integer.MIN_VALUE;
    public long eb = -2147483648L;
    public double re = -2.147483648E9d;
    public double mi = -2.147483648E9d;

    public String eb() {
        return this.ix;
    }

    public String ix() {
        return this.st;
    }

    public double k() {
        return this.mi;
    }

    public long l() {
        return this.l;
    }

    public int mi() {
        return this.dm;
    }

    public double re() {
        return this.re;
    }

    public JSONObject st() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(this.ix)) {
                jSONObject.putOpt("audio_url", this.ix);
            }
            if (!TextUtils.isEmpty(this.st)) {
                jSONObject.putOpt("file_hash", this.st);
            }
            long j = this.l;
            if (j > 0) {
                jSONObject.put(OapsKey.KEY_SIZE, j);
            }
            int i = this.k;
            if (i >= 0) {
                jSONObject.put("reward_audio_cached_type", i);
            }
            long j2 = this.eb;
            if (j2 >= 0) {
                jSONObject.put("audio_preload_size", j2);
            }
            double d = this.re;
            if (d > 0.0d) {
                jSONObject.put("audio_duration", d);
            }
            double d2 = this.mi;
            if (d2 > 0.0d) {
                jSONObject.put("start", d2);
            }
            int i2 = this.dm;
            if (i2 > 0) {
                jSONObject.put("repeat_count", i2);
            }
            return jSONObject;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public void ix(long j) {
        this.eb = j;
    }

    public void ix(String str) {
        this.ix = str;
    }

    public void ix(double d) {
        this.re = d;
    }

    public void ix(int i) {
        if (i < 0) {
            i = 0;
        }
        this.dm = i;
    }

    public void st(String str) {
        this.st = str;
    }

    public void st(long j) {
        this.l = j;
    }

    public void st(int i) {
        this.k = i;
    }

    public void st(double d) {
        this.mi = d;
    }
}
