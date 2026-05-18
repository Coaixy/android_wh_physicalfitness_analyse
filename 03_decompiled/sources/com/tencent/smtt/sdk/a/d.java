package com.tencent.smtt.sdk.a;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private int f10183a;
    private long b;
    private List<b> c;

    private d() {
    }

    public int a() {
        return this.f10183a;
    }

    public long b() {
        return this.b;
    }

    public List<b> c() {
        return this.c;
    }

    public static d a(String str) {
        JSONException e;
        d dVar;
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            dVar = new d();
            try {
                dVar.f10183a = jSONObject.optInt("ret_code", -1);
                dVar.b = jSONObject.optLong("next_req_interval", 1000L);
                JSONArray optJSONArray = jSONObject.optJSONArray("cmds");
                if (optJSONArray != null) {
                    dVar.c = new ArrayList();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        b a2 = b.a(optJSONArray.optJSONObject(i));
                        if (a2 != null) {
                            dVar.c.add(a2);
                        }
                    }
                }
            } catch (JSONException e2) {
                e = e2;
                e.printStackTrace();
                return dVar;
            }
        } catch (JSONException e3) {
            e = e3;
            dVar = null;
        }
        return dVar;
    }
}
