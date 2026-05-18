package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class af implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11875a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ m c;

    public af(m mVar, String str, Map map) {
        this.c = mVar;
        this.f11875a = str;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean d;
        JSONObject f;
        Configuration configuration;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        j jVar;
        try {
            d = this.c.d(this.f11875a);
            if (d) {
                return;
            }
            JSONObject a2 = com.xiaomi.onetrack.util.r.a((Map<String, Object>) this.b, true);
            f = this.c.f(this.f11875a);
            String str = this.f11875a;
            configuration = this.c.f;
            iEventHook = this.c.h;
            vVar = this.c.i;
            z = this.c.j;
            String a3 = h.a(str, a2, configuration, iEventHook, f, vVar, z);
            jVar = this.c.b;
            jVar.a(this.f11875a, a3);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{121, 89, 87, 100, 70, 87, 2, 14, 123, 93, 71}, "672046"), ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 85, 80, 95, Ascii.DC2, 12, 4, 66, 16, 82, Ascii.DC4, 16, 93, 70, 9, Ascii.DC4}, "b24342") + e.toString());
        }
    }
}
