package com.byazt.we;

import com.huawei.openalliance.ad.constant.br;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 718, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public String ix;
    public int l;
    public String st;
    public final Map<String, String> k = new HashMap();
    public List<C0304st> eb = new ArrayList();
    public final List<C0304st> re = new ArrayList();
    public final List<C0304st> mi = new ArrayList();

    @com.byazt.od.st(st = {0, 1, 718, 230})
    /* renamed from: com.byazt.we.st$st, reason: collision with other inner class name */
    public static class C0304st {
        public String ix;
        public String st;

        public C0304st(String str, String str2) {
            this.st = str;
            this.ix = str2;
        }

        public String ix() {
            return this.ix;
        }

        public String st() {
            return this.st;
        }
    }

    public st(JSONObject jSONObject) {
        st(jSONObject);
    }

    public List<C0304st> eb() {
        return this.re;
    }

    public String ix() {
        return this.ix;
    }

    public List<C0304st> k() {
        return this.eb;
    }

    public Map<String, String> l() {
        return this.k;
    }

    public List<C0304st> re() {
        return this.mi;
    }

    public String st() {
        return this.st;
    }

    public void st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.st = jSONObject.optString("name");
        this.l = jSONObject.optInt("index");
        this.ix = jSONObject.optString("scheme");
        JSONObject optJSONObject = jSONObject.optJSONObject("params");
        Iterator<String> keys = optJSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.k.put(next, optJSONObject.optString(next));
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("next");
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                if (optJSONObject2 != null) {
                    this.eb.add(new C0304st(optJSONObject2.optString("name"), optJSONObject2.optString("condition")));
                }
            }
        } else {
            JSONObject optJSONObject3 = jSONObject.optJSONObject("next");
            if (optJSONObject3 != null) {
                this.eb.add(new C0304st(optJSONObject3.optString("name"), optJSONObject3.optString("condition")));
            }
        }
        JSONObject optJSONObject4 = jSONObject.optJSONObject(br.f.L);
        if (optJSONObject4 == null) {
            optJSONObject4 = new JSONObject();
        }
        JSONArray optJSONArray2 = optJSONObject4.optJSONArray("success");
        if (optJSONArray2 == null) {
            optJSONArray2 = new JSONArray();
        }
        for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
            JSONObject optJSONObject5 = optJSONArray2.optJSONObject(i2);
            if (optJSONObject5 != null) {
                this.re.add(new C0304st(optJSONObject5.optString("name"), optJSONObject5.optString("condition")));
            }
        }
        JSONArray optJSONArray3 = optJSONObject4.optJSONArray("fail");
        if (optJSONArray3 == null) {
            optJSONArray3 = new JSONArray();
        }
        for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
            JSONObject optJSONObject6 = optJSONArray3.optJSONObject(i3);
            if (optJSONObject6 != null) {
                this.mi.add(new C0304st(optJSONObject6.optString("name"), optJSONObject6.optString("condition")));
            }
        }
    }
}
