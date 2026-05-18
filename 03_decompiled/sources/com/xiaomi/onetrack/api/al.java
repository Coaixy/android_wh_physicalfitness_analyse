package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class al implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11881a;
    public final /* synthetic */ OneTrack.UserIdType b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Map d;
    public final /* synthetic */ m e;

    public al(m mVar, String str, OneTrack.UserIdType userIdType, boolean z, Map map) {
        this.e = mVar;
        this.f11881a = str;
        this.b = userIdType;
        this.c = z;
        this.d = map;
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
            com.xiaomi.onetrack.util.aa.g(this.f11881a);
            com.xiaomi.onetrack.util.aa.h(this.b.getUserIdType());
            if (this.c) {
                return;
            }
            JSONObject a2 = com.xiaomi.onetrack.util.r.a((Map<String, Object>) this.d, false);
            z = this.e.j;
            if (!z) {
                a2.put(ijiami_1011.s.s.s.d(new byte[]{Ascii.ETB, 13, 1}, "bde4e4"), this.f11881a);
                a2.put(ijiami_1011.s.s.s.d(new byte[]{68, 15, 84, 108, 71, Ascii.FS, 17, 0}, "1f033e"), this.b.getUserIdType());
            }
            f = this.e.f(ijiami_1011.s.s.s.d(new byte[]{88, 77, 62, 88, 95, 95, 8, 11}, "79a408"));
            configuration = this.e.f;
            iEventHook = this.e.h;
            vVar = this.e.i;
            z2 = this.e.j;
            String c = h.c(a2, configuration, iEventHook, f, vVar, z2);
            jVar = this.e.b;
            jVar.a(ijiami_1011.s.s.s.d(new byte[]{14, 16, 106, 10, 10, 86, 8, 11}, "ad5fe1"), c);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{123, 93, 7, 55, 65, 5, 2, 14, 123, 93, 71}, "43bc3d"), ijiami_1011.s.s.s.d(new byte[]{89, 89, 82, 13, 90, 16, 4, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 95, 69, 92}, "565d40") + e.toString());
        }
    }
}
