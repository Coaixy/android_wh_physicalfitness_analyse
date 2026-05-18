package com.byazt.we;

import android.text.TextUtils;
import com.alipay.sdk.util.f;
import com.byazt.we.st;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 718, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public st eb;
    public String ix;
    public final Map<String, st> k = new HashMap();
    public boolean l;
    public JSONObject re;
    public String st;

    public l(JSONObject jSONObject) {
        this.l = false;
        String next = jSONObject.keys().next();
        this.ix = next;
        JSONObject optJSONObject = jSONObject.optJSONObject(next);
        this.st = optJSONObject.optString("version");
        boolean optBoolean = optJSONObject.optBoolean("lazyLoad");
        this.l = optBoolean;
        if (optBoolean) {
            this.re = optJSONObject;
        } else {
            st(optJSONObject);
        }
    }

    private void st(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("events");
        for (int i = 0; i < optJSONArray.length(); i++) {
            st stVar = new st(optJSONArray.optJSONObject(i));
            this.k.put(stVar.st(), stVar);
            if (stVar.st().equals(jSONObject.optString("main"))) {
                this.eb = stVar;
            }
        }
    }

    public String ix() {
        return this.ix;
    }

    public List<st> l(st stVar, JSONObject jSONObject, Map<String, Object> map) {
        List<st.C0304st> k = stVar.k();
        ArrayList arrayList = new ArrayList();
        for (st.C0304st c0304st : k) {
            if (c0304st != null && st(c0304st.ix(), jSONObject, map)) {
                arrayList.add(st(c0304st.st()));
            }
        }
        return arrayList;
    }

    public List<st> ix(st stVar, JSONObject jSONObject, Map<String, Object> map) {
        return st(jSONObject, map, stVar.re());
    }

    public st st(String str) {
        if (this.l) {
            st(this.re);
        }
        return this.k.get(str);
    }

    public st st() {
        if (this.l) {
            st(this.re);
        }
        return this.eb;
    }

    public List<st> st(st stVar, JSONObject jSONObject, Map<String, Object> map) {
        return st(jSONObject, map, stVar.eb());
    }

    private List<st> st(JSONObject jSONObject, Map<String, Object> map, List<st.C0304st> list) {
        st st;
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return arrayList;
        }
        for (st.C0304st c0304st : list) {
            if (c0304st != null && (st = st(c0304st.st())) != null && st(c0304st.ix(), jSONObject, map)) {
                arrayList.add(st);
            }
        }
        return arrayList;
    }

    private static boolean st(String str, JSONObject jSONObject, Map<String, Object> map) {
        if (TextUtils.isEmpty(str) || map == null) {
            return true;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    jSONObject.put(key, entry.getValue());
                }
            }
            if (str.startsWith("${") && str.endsWith(f.d)) {
                return Boolean.parseBoolean(com.byazt.fb.st.st(str.substring(2, str.length() - 1)).st(jSONObject).toString());
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
