package com.amap.api.col.p0003nsl;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Boolean> f3155a;
    private AtomicBoolean b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static y f3156a = new y(0);
    }

    public /* synthetic */ y(byte b) {
        this();
    }

    public static y a() {
        return a.f3156a;
    }

    private void b() {
        this.f3155a.put("feature_mvt", Boolean.TRUE);
        Map<String, Boolean> map = this.f3155a;
        Boolean bool = Boolean.FALSE;
        map.put("feature_gltf", bool);
        this.f3155a.put("feature_terrain", bool);
    }

    private y() {
        this.f3155a = new ConcurrentHashMap();
        this.b = new AtomicBoolean(false);
        b();
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("mvt_able");
        mg.a(optString, true);
        this.f3155a.put("feature_mvt", Boolean.valueOf(mg.a(optString, true)));
        this.f3155a.put("feature_gltf", Boolean.valueOf(mg.a(jSONObject.optString("gltf_able"), false)));
        this.f3155a.put("feature_terrain", Boolean.valueOf(mg.a(jSONObject.optString("terrain_able"), false)));
        this.b.set(true);
    }

    public final boolean a(String str) {
        if (this.f3155a.containsKey(str)) {
            return this.f3155a.get(str).booleanValue();
        }
        return false;
    }
}
