package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class aj implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f11879a;
    public final /* synthetic */ m b;

    public aj(m mVar, Map map) {
        this.b = mVar;
        this.f11879a = map;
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
            f = this.b.f(ijiami_1011.s.s.s.d(new byte[]{88, 76, 109, 68, Ascii.DC4, 93, 7, 12, 94, 85, 104, Ascii.NAK, 82, 76}, "7824f2"));
            JSONObject a2 = com.xiaomi.onetrack.util.r.a((Map<String, Object>) this.f11879a, false);
            configuration = this.b.f;
            iEventHook = this.b.h;
            vVar = this.b.i;
            z = this.b.j;
            String a3 = h.a(a2, configuration, iEventHook, f, vVar, z);
            jVar = this.b.b;
            jVar.a(ijiami_1011.s.s.s.d(new byte[]{9, Ascii.NAK, 57, 72, 75, 86, 7, 12, 94, 85, 104, Ascii.NAK, 3, Ascii.NAK}, "faf899"), a3);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{43, 87, 87, 97, 70, 5, 2, 14, 123, 93, 71}, "d9254d"), ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 85, 16, 55, 67, 81, 19, 53, SignedBytes.MAX_POWER_OF_TWO, 95, 81, 15, 10, 85, 68, 15, 81, 68, 65, 0, SignedBytes.MAX_POWER_OF_TWO, 66, 88, Ascii.DC4, 92}, "f0db04") + e.toString());
        }
    }
}
