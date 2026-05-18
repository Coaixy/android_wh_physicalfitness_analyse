package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f11907a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ m c;

    public q(m mVar, boolean z, Map map) {
        this.c = mVar;
        this.f11907a = z;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        JSONObject f;
        Configuration configuration;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z2;
        j jVar;
        try {
            if (!this.f11907a) {
                JSONObject a2 = com.xiaomi.onetrack.util.r.a((Map<String, Object>) this.b, false);
                z = this.c.j;
                if (!z) {
                    String u = com.xiaomi.onetrack.util.aa.u();
                    String w = com.xiaomi.onetrack.util.aa.w();
                    a2.put(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 8, 80}, "5a471c"), u);
                    a2.put(ijiami_1011.s.s.s.d(new byte[]{66, 88, 85, 106, 66, Ascii.CAN, 17, 0}, "71156a"), w);
                }
                f = this.c.f(ijiami_1011.s.s.s.d(new byte[]{9, Ascii.ETB, 62, 94, 88, 3, 14, 16, 70}, "fca27d"));
                configuration = this.c.f;
                iEventHook = this.c.h;
                vVar = this.c.i;
                z2 = this.c.j;
                String d = h.d(a2, configuration, iEventHook, f, vVar, z2);
                jVar = this.c.b;
                jVar.a(ijiami_1011.s.s.s.d(new byte[]{14, 17, 105, 95, 88, 84, 14, 16, 70}, "ae6373"), d);
            }
            com.xiaomi.onetrack.util.aa.v();
            com.xiaomi.onetrack.util.aa.x();
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{120, 8, 7, 49, 16, 4, 2, 14, 123, 93, 71}, "7fbebe"), ijiami_1011.s.s.s.d(new byte[]{88, 89, 84, 12, 65, Ascii.ETB, 65, 0, SignedBytes.MAX_POWER_OF_TWO, 66, 88, Ascii.DC4, 14}, "463c4c") + e.toString());
        }
    }
}
