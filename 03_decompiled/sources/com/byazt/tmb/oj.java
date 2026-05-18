package com.byazt.tmb;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 2066})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class oj {
    public List<uj> st;

    public oj(JSONObject jSONObject) {
        JSONArray optJSONArray;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("components")) == null) {
            return;
        }
        this.st = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            this.st.add(new uj(optJSONArray.optJSONObject(i), 3));
        }
    }

    public static boolean ix(zw zwVar) {
        oj mo;
        List<uj> list;
        return (zwVar == null || (mo = zwVar.mo()) == null || (list = mo.st) == null || list.isEmpty()) ? false : true;
    }

    public static List<uj> st(zw zwVar) {
        oj mo;
        if (zwVar == null || (mo = zwVar.mo()) == null) {
            return null;
        }
        return mo.st;
    }
}
