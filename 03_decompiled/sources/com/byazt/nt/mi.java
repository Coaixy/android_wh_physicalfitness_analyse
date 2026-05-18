package com.byazt.nt;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1028, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public long ix;
    public Map<String, Long> k = new HashMap();
    public long l;
    public String st;

    private mi(String str, long j) {
        this.st = str;
        this.ix = j;
        this.l = j;
    }

    public static mi st(String str) {
        return new mi(str, SystemClock.elapsedRealtime());
    }

    public long ix(String str) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.l;
        this.l = SystemClock.elapsedRealtime();
        this.k.put(str, Long.valueOf(elapsedRealtime));
        return elapsedRealtime;
    }

    public long st() {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.ix;
        this.k.put(this.st, Long.valueOf(elapsedRealtime));
        return elapsedRealtime;
    }

    public void st(JSONObject jSONObject) {
        st(jSONObject, 0L);
    }

    public void st(JSONObject jSONObject, long j) {
        if (jSONObject == null) {
            return;
        }
        for (Map.Entry<String, Long> entry : this.k.entrySet()) {
            String key = entry.getKey();
            Long value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value.longValue() > j) {
                try {
                    jSONObject.put(key, value);
                } catch (JSONException unused) {
                }
            }
        }
    }
}
