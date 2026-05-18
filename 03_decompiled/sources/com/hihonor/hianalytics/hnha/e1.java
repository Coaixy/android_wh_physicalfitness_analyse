package com.hihonor.hianalytics.hnha;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.mmkv.MMKV;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e1 extends g1 {
    public e1(Context context) {
    }

    public static Map<String, Map<String, List<g1>>> a(Context context, String str, boolean z) {
        SharedPreferences c = com.hihonor.hianalytics.util.p.c("cached_v2_1");
        if (c == null || context == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            Map<String, String> b = com.hihonor.hianalytics.util.p.b(c);
            int size = b.size();
            if (size == 0) {
                j2.a("ActionData", "parseAppActionDate No data");
                return hashMap;
            }
            if (size > 800) {
                j2.e("ActionData", "parseAppActionDate The number of data obtained is too muchWithSize=" + size);
                return hashMap;
            }
            Iterator<Map.Entry<String, String>> it = b.entrySet().iterator();
            while (it.hasNext()) {
                a(it.next(), context, hashMap);
            }
        } else {
            a(str, com.hihonor.hianalytics.util.p.a("cached_v2_1", str, ""), context, hashMap);
        }
        return hashMap;
    }

    public static Map<String, Map<String, List<g1>>> b(Context context, String str, boolean z) {
        MMKV b = com.hihonor.hianalytics.util.m.b("cached_v2_1");
        if (b == null || context == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            Map<String, String> b2 = com.hihonor.hianalytics.util.m.b(b);
            int size = b2.size();
            if (size == 0) {
                j2.a("ActionData", "parseAppActionDateNew No data");
                return hashMap;
            }
            if (size > 800) {
                j2.e("ActionData", "parseAppActionDateNew The number of data obtained is too muchWithSize=" + size);
                return hashMap;
            }
            Iterator<Map.Entry<String, String>> it = b2.entrySet().iterator();
            while (it.hasNext()) {
                a(it.next(), context, hashMap);
            }
        } else {
            a(str, com.hihonor.hianalytics.util.m.a("cached_v2_1", str, ""), context, hashMap);
        }
        return hashMap;
    }

    private static void a(String str, String str2, Context context, Map<String, Map<String, List<g1>>> map) {
        try {
            if (TextUtils.isEmpty(str2)) {
                j2.a("ActionData", "No data from cache sp!");
                return;
            }
            HashMap hashMap = new HashMap();
            JSONArray jSONArray = new JSONArray(str2);
            int length = jSONArray.length();
            j2.c("ActionData", "readDataToAppAction arrayLen=" + length);
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                e1 e1Var = new e1(context);
                e1Var.a(optJSONObject);
                e1Var.b(com.hihonor.hianalytics.util.g.a(str, e1Var.e));
                g1.a(hashMap, e1Var, TextUtils.isEmpty(e1Var.h) ? "noExHashFlag" : e1Var.h);
            }
            map.put(str, hashMap);
            j2.c("ActionData", "readDataToAppAction usersDataSize=" + map.size());
        } catch (JSONException unused) {
            j2.e("ActionData", "readDataToAppAction events is not json format");
        }
    }

    public void b(String str) {
        String str2 = this.e;
        if ((str2 != null && !str2.isEmpty()) || str == null || str.isEmpty()) {
            return;
        }
        this.e = str;
    }

    private static void a(Map.Entry<String, String> entry, Context context, Map<String, Map<String, List<g1>>> map) {
        a(entry.getKey(), entry.getValue(), context, map);
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f5081a = jSONObject.optString("eventtime", "");
        this.b = jSONObject.optString("event", "");
        this.d = jSONObject.optString("type", "");
        a((String) s1.a(jSONObject.optString("properties"), r1.c().b()).second);
        if (jSONObject.has("event_session_name")) {
            this.f = jSONObject.optString("event_session_name");
            this.g = jSONObject.optString("first_session_event");
        }
        this.h = jSONObject.optString("nc_common_flag");
    }
}
