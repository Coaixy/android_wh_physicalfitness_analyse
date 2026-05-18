package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class u implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11911a;
    public final /* synthetic */ long b;
    public final /* synthetic */ m c;

    public u(m mVar, String str, long j) {
        this.c = mVar;
        this.f11911a = str;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        Configuration configuration;
        JSONObject f;
        Configuration configuration2;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        try {
            configuration = this.c.f;
            if (!configuration.isAutoTrackActivityAction()) {
                com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{125, 86, 93, 103, 74, 86, 2, 14, 123, 93, 71}, "288387"), ijiami_1011.s.s.s.d(new byte[]{87, 95, 94, 81, 81, 87, 79, 4, 71, 68, 88, 50, 70, 81, 83, 92, 121, 83, Ascii.NAK, 12, 68, 89, 67, Ascii.US, 117, 83, 68, 94, 87, 94, 65, 12, 65, 16, 81, 7, 88, 67, 85, Ascii.ESC, Ascii.CAN, 89, 6, 11, 93, 66, 82, 70, 91, 94, 85, 67, 74, 81, 2, 14, 109, SignedBytes.MAX_POWER_OF_TWO, 86, 70, 68, 81, 69, 68, 93, 16, 4, 19, 87, 94, 67}, "400780"));
                return;
            }
            f = this.c.f(ijiami_1011.s.s.s.d(new byte[]{88, 86, 0, Ascii.NAK, 75, 89, 2, 14, 109, SignedBytes.MAX_POWER_OF_TWO, 86}, "78ea98"));
            String str = this.f11911a;
            String d = ijiami_1011.s.s.s.d(new byte[]{10, 91, 87, Ascii.NAK, 71, 88, 2, 14, 109, SignedBytes.MAX_POWER_OF_TWO, 86}, "e52a59");
            long j = this.b;
            configuration2 = this.c.f;
            iEventHook = this.c.h;
            vVar = this.c.i;
            z = this.c.j;
            com.xiaomi.onetrack.util.aa.i(h.a(str, d, j, configuration2, iEventHook, f, vVar, z));
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{122, 94, 81, 50, SignedBytes.MAX_POWER_OF_TWO, 88, 2, 14, 123, 93, 71}, "504f29"), ijiami_1011.s.s.s.d(new byte[]{66, 82, 78, 1, 54, 80, 6, 0, 119, 94, 83, 34, 80, 71, 89, 68, 3, 67, 19, 10, SignedBytes.MAX_POWER_OF_TWO, 10}, "138df1") + e.toString());
        }
    }
}
