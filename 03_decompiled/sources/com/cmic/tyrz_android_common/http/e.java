package com.cmic.tyrz_android_common.http;

import android.net.Network;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final String f4032a;
    private final Map<String, Object> b;
    String c;
    private final String d;
    private boolean e = false;
    private Network f;

    public e(String str, Map<String, Object> map, Map<String, Object> map2, String str2) {
        this.f4032a = str;
        this.b = map == null ? new HashMap<>() : map;
        this.c = a(map2);
        this.d = str2;
        a();
    }

    public String a(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map == null) {
            return "";
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public String b() {
        return this.c;
    }

    public Map<String, Object> c() {
        return this.b;
    }

    public String d() {
        return this.d;
    }

    public Network e() {
        return this.f;
    }

    public String f() {
        return this.f4032a;
    }

    private void a() {
        this.b.put("Content-Type", "application/json");
        this.b.put("Connection", "close");
    }

    public void a(Network network) {
        this.f = network;
    }
}
