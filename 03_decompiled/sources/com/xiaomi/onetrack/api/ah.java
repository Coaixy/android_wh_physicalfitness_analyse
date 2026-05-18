package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ah implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11877a;
    public final /* synthetic */ m b;

    public ah(m mVar, String str) {
        this.b = mVar;
        this.f11877a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean e;
        JSONObject f;
        Configuration configuration;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        j jVar;
        try {
            JSONArray jSONArray = new JSONArray(this.f11877a);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && optJSONObject.has(ijiami_1011.s.s.s.d(new byte[]{123}, "33d112")) && optJSONObject.has(ijiami_1011.s.s.s.d(new byte[]{118}, "42d0e8"))) {
                    i iVar = new i(optJSONObject.optJSONObject(ijiami_1011.s.s.s.d(new byte[]{122}, "2f7aa8")));
                    e = this.b.e(iVar.a());
                    if (!e) {
                        JSONObject optJSONObject2 = optJSONObject.optJSONObject(ijiami_1011.s.s.s.d(new byte[]{38}, "d9df5d"));
                        f = this.b.f(iVar.a());
                        configuration = this.b.f;
                        iEventHook = this.b.h;
                        vVar = this.b.i;
                        z = this.b.j;
                        String a2 = h.a(iVar, optJSONObject2, configuration, iEventHook, f, vVar, z);
                        jVar = this.b.b;
                        jVar.a(iVar.a(), a2);
                    }
                }
                com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{118, 86, 83, 102, 74, 82, 2, 14, 123, 93, 71}, "986283"), ijiami_1011.s.s.s.d(new byte[]{90, 0, 67, 93, 67, 90, 15, 69, 91, 67, Ascii.ETB, 3, 95, 69, Ascii.ETB, 78, 16, 90, 19, 69, 90, 81, 68, 70, 92, 90, 67, Ascii.NAK, 120, Ascii.ETB, 65, 10, SignedBytes.MAX_POWER_OF_TWO, 16, Ascii.NAK, 36, 16, Ascii.NAK}, "25c705"));
            }
        } catch (Exception e2) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{122, 92, 93, 54, 17, 3, 2, 14, 123, 93, 71}, "528bcb"), ijiami_1011.s.s.s.d(new byte[]{76, Ascii.SYN, 82, 7, 93, 33, Ascii.ETB, 0, 92, 68, 113, Ascii.DC4, 87, 9, 123, 81, Ascii.SYN, 1, 19, Ascii.ETB, 93, 66, 13, 70}, "8d3d6d") + e2.toString());
        }
    }
}
