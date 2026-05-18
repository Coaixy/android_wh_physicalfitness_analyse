package com.xiaomi.push;

import com.cdo.oaps.ad.OapsKey;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cc {

    /* renamed from: a, reason: collision with root package name */
    private int f12099a;

    /* renamed from: a, reason: collision with other field name */
    private long f218a;

    /* renamed from: a, reason: collision with other field name */
    private String f219a;
    private long b;
    private long c;

    public cc() {
        this(0, 0L, 0L, null);
    }

    public int a() {
        return this.f12099a;
    }

    public cc(int i, long j, long j2, Exception exc) {
        this.f12099a = i;
        this.f218a = j;
        this.c = j2;
        this.b = System.currentTimeMillis();
        if (exc != null) {
            this.f219a = exc.getClass().getSimpleName();
        }
    }

    public cc a(JSONObject jSONObject) {
        this.f218a = jSONObject.getLong("cost");
        this.c = jSONObject.getLong(OapsKey.KEY_SIZE);
        this.b = jSONObject.getLong("ts");
        this.f12099a = jSONObject.getInt("wt");
        this.f219a = jSONObject.optString("expt");
        return this;
    }

    /* renamed from: a, reason: collision with other method in class */
    public JSONObject m300a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f218a);
        jSONObject.put(OapsKey.KEY_SIZE, this.c);
        jSONObject.put("ts", this.b);
        jSONObject.put("wt", this.f12099a);
        jSONObject.put("expt", this.f219a);
        return jSONObject;
    }
}
