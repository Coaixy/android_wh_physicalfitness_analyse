package com.byazt.hv;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, 180})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class p {
    public long ix;
    public Map<String, Long> k = new HashMap();
    public long l;
    public String st;

    private p(String str, long j) {
        this.st = str;
        this.ix = j;
        this.l = j;
    }

    public static p st(String str) {
        return new p(str, SystemClock.elapsedRealtime());
    }

    public long ix(String str) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.l;
        this.l = elapsedRealtime;
        this.k.put(str, Long.valueOf(j));
        return j;
    }

    public long st() {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.ix;
        this.k.put(this.st, Long.valueOf(elapsedRealtime));
        return elapsedRealtime;
    }

    public void st(String str, long j) {
        this.k.put(str, Long.valueOf(j));
    }

    public long ix() {
        return SystemClock.elapsedRealtime() - this.ix;
    }

    public void st(JSONObject jSONObject, long j) {
        if (jSONObject == null) {
            return;
        }
        for (Map.Entry<String, Long> entry : this.k.entrySet()) {
            String key = entry.getKey();
            Long value = entry.getValue();
            if (!TextUtils.isEmpty(key) && (value.longValue() > j || key.equals("armor_load_cost"))) {
                try {
                    jSONObject.put(key, value);
                } catch (JSONException unused) {
                }
            }
        }
    }

    public JSONObject st(long j) {
        JSONObject jSONObject = new JSONObject();
        st(jSONObject, j);
        return jSONObject;
    }
}
