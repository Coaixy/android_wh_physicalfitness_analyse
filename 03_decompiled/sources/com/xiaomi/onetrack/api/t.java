package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class t implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11910a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ m c;

    public t(m mVar, String str, boolean z) {
        this.c = mVar;
        this.f11910a = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Configuration configuration;
        JSONObject f;
        Configuration configuration2;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        j jVar;
        try {
            configuration = this.c.f;
            if (!configuration.isAutoTrackActivityAction()) {
                com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{125, 13, 83, 48, 67, 4, 2, 14, 123, 93, 71}, "2c6d1e"), ijiami_1011.s.s.s.d(new byte[]{82, 90, 86, 3, 90, 81, 79, 4, 71, 68, 88, 50, 67, 84, 91, 14, 114, 85, Ascii.NAK, 12, 68, 89, 67, Ascii.US, 112, 86, 76, 12, 92, 88, 65, 12, 65, 16, 81, 7, 93, 70, 93, 73, 19, 95, 6, 11, 93, 66, 82, 70, 94, 91, 93, 17, 65, 87, 2, 14, 109, SignedBytes.MAX_POWER_OF_TWO, 86, 70, 67, 80, 75, 16, 94, 83, 65, 0, 68, 85, 89, Ascii.DC2}, "158e36"));
                return;
            }
            f = this.c.f(ijiami_1011.s.s.s.d(new byte[]{10, 92, 84, 16, 66, 0, 2, 14, 109, SignedBytes.MAX_POWER_OF_TWO, 86}, "e21d0a"));
            String str = this.f11910a;
            String d = ijiami_1011.s.s.s.d(new byte[]{90, 90, 4, 66, SignedBytes.MAX_POWER_OF_TWO, 89, 2, 14, 109, SignedBytes.MAX_POWER_OF_TWO, 86}, "54a628");
            configuration2 = this.c.f;
            iEventHook = this.c.h;
            boolean z2 = this.b;
            vVar = this.c.i;
            z = this.c.j;
            String a2 = h.a(str, d, configuration2, iEventHook, f, z2, vVar, z);
            jVar = this.c.b;
            jVar.a(ijiami_1011.s.s.s.d(new byte[]{88, 95, 92, Ascii.ETB, 65, 2, 2, 14, 109, SignedBytes.MAX_POWER_OF_TWO, 86}, "719c3c"), a2);
            if (com.xiaomi.onetrack.util.p.f12021a) {
                com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{123, 92, 83, 102, 67, 82, 2, 14, 123, 93, 71}, "426213"), ijiami_1011.s.s.s.d(new byte[]{71, 19, 2, 1, 9, 103, 0, 2, 87, 99, 67, 7, 65, Ascii.NAK, 34, Ascii.ETB, Ascii.SYN, 88}, "3acbb7"));
            }
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{42, 13, 81, 96, 75, 89, 2, 14, 123, 93, 71}, "ec4498"), ijiami_1011.s.s.s.d(new byte[]{82, 19, Ascii.DC2, 11, Ascii.EM, 77, 19, 4, 81, 91, 103, 7, 84, 3, 53, 16, 88, 75, Ascii.NAK, 36, 71, 68, 88, 70, 86, Ascii.DC4, Ascii.DC4, 11, 75, 3, 65}, "3ffd99") + e.toString());
        }
    }
}
