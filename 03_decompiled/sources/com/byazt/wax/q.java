package com.byazt.wax;

import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 201, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class q {
    public final Long eb;
    public final String ix;
    public final Long k;
    public final Boolean l;
    public final Long mi;
    public final Integer re;
    public final String st;

    public q(String str, String str2, Boolean bool, Long l, Long l2, Integer num, Long l3) {
        this.st = str;
        this.ix = str2;
        this.l = bool;
        this.k = l;
        this.eb = l2;
        this.re = num;
        this.mi = l3;
    }

    @NonNull
    public JSONObject ix() {
        JSONObject jSONObject = new JSONObject();
        e.st(jSONObject, "id", this.st);
        e.st(jSONObject, "req_id", this.ix);
        e.st(jSONObject, "is_track_limited", this.l);
        e.st(jSONObject, "take_ms", this.k);
        e.st(jSONObject, CrashHianalyticsData.TIME, this.eb);
        e.st(jSONObject, "query_times", this.re);
        e.st(jSONObject, "hw_id_version_code", this.mi);
        return jSONObject;
    }

    @NonNull
    public Map<String, String> st() {
        HashMap hashMap = new HashMap();
        e.st(hashMap, "id", this.st);
        e.st(hashMap, "req_id", this.ix);
        e.st(hashMap, "is_track_limited", String.valueOf(this.l));
        e.st(hashMap, "take_ms", String.valueOf(this.k));
        e.st(hashMap, CrashHianalyticsData.TIME, String.valueOf(this.eb));
        e.st(hashMap, "query_times", String.valueOf(this.re));
        e.st(hashMap, "hw_id_version_code", String.valueOf(this.mi));
        return hashMap;
    }

    public String toString() {
        return ix().toString();
    }

    @Nullable
    @AnyThread
    public static q st(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new q(jSONObject.optString("id", null), jSONObject.optString("req_id", null), jSONObject.has("is_track_limited") ? Boolean.valueOf(jSONObject.optBoolean("is_track_limited")) : null, jSONObject.has("take_ms") ? Long.valueOf(jSONObject.optLong("take_ms", -1L)) : null, jSONObject.has(CrashHianalyticsData.TIME) ? Long.valueOf(jSONObject.optLong(CrashHianalyticsData.TIME, -1L)) : null, jSONObject.has("query_times") ? Integer.valueOf(jSONObject.optInt("query_times", -1)) : null, jSONObject.has("hw_id_version_code") ? Long.valueOf(jSONObject.optLong("hw_id_version_code", -1L)) : null);
        } catch (JSONException e) {
            com.byazt.oeb.m.st(e);
            return null;
        }
    }
}
