package com.xiaomi.onetrack.c;

import com.google.common.base.Ascii;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.xiaomi.onetrack.api.j f11942a;

    public k(com.xiaomi.onetrack.api.j jVar) {
        this.f11942a = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            List<JSONObject> c = i.c();
            if (c != null && c.size() > 0) {
                for (JSONObject jSONObject : c) {
                    this.f11942a.a(jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{0, Ascii.DC2, 3, 15, 77, 47, 0, 8, 87}, "edfa9a")), jSONObject.optString(ijiami_1011.s.s.s.d(new byte[]{6, 85, 65, 83}, "b4524e")));
                }
            }
            i.c(true);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{45, 6, 70, 71, 10, 67, 10, 36, 81, 83, 82, Ascii.NAK, 16, 46, 83, 94, 4, 86, 4, Ascii.ETB}, "cc20e1"), ijiami_1011.s.s.s.d(new byte[]{87, 70, 88, Ascii.CAN, 84, 79, 4, 11, 70, 16, 82, Ascii.DC4, 70, 93, 75, 2, 17}, "429819") + e.toString());
        }
        boolean unused = i.l = false;
    }
}
