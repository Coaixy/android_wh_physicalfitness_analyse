package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f11905a;
    public final /* synthetic */ m b;

    public o(m mVar, Map map) {
        this.b = mVar;
        this.f11905a = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject f;
        Configuration configuration;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        j jVar;
        try {
            f = this.b.f(ijiami_1011.s.s.s.d(new byte[]{91, 67, 106, Ascii.DC2, 68, 13, 7, 12, 94, 85, 104, 15, 90, 84, 71, 7, 91, 7, 15, 17}, "475b6b"));
            JSONObject jSONObject = new JSONObject(this.f11905a);
            configuration = this.b.f;
            iEventHook = this.b.h;
            vVar = this.b.i;
            z = this.b.j;
            String b = h.b(jSONObject, configuration, iEventHook, f, vVar, z);
            jVar = this.b.b;
            jVar.a(ijiami_1011.s.s.s.d(new byte[]{13, 68, 106, 17, 65, 13, 7, 12, 94, 85, 104, 15, 12, 83, 71, 4, 94, 7, 15, 17}, "b05a3b"), b);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{46, 86, 0, 101, 70, 86, 2, 14, 123, 93, 71}, "a8e147"), ijiami_1011.s.s.s.d(new byte[]{68, Ascii.DC2, 82, 69, 50, 16, 14, 3, 91, 92, 82, 47, 95, 2, 69, 82, 15, 7, 15, 17, Ascii.DC2, 93, 86, Ascii.SYN, 17, 4, 69, 69, 13, 16, 91}, "1a77bb") + e.toString());
        }
    }
}
