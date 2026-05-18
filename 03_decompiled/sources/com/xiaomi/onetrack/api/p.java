package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11906a;
    public final /* synthetic */ Number b;
    public final /* synthetic */ m c;

    public p(m mVar, String str, Number number) {
        this.c = mVar;
        this.f11906a = str;
        this.b = number;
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
            f = this.c.f(ijiami_1011.s.s.s.d(new byte[]{14, 16, 59, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO, 93, 7, 12, 94, 85, 104, 15, 15, 7, Ascii.SYN, 0, 95, 87, 15, 17}, "adde22"));
            JSONObject put = new JSONObject().put(this.f11906a, this.b);
            configuration = this.c.f;
            iEventHook = this.c.h;
            vVar = this.c.i;
            z = this.c.j;
            String b = h.b(put, configuration, iEventHook, f, vVar, z);
            jVar = this.c.b;
            jVar.a(ijiami_1011.s.s.s.d(new byte[]{12, 77, 107, 73, 67, 89, 7, 12, 94, 85, 104, 15, 13, 90, 70, 92, 92, 83, 15, 17}, "c94916"), b);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{46, 90, 83, 100, 70, 85, 2, 14, 123, 93, 71}, "a46044"), ijiami_1011.s.s.s.d(new byte[]{70, Ascii.DC2, 6, Ascii.DC4, 104, 67, 14, 3, 91, 92, 82, 47, 93, 2, 17, 3, 85, 84, 15, 17, Ascii.DC2, 67, 94, 8, 84, 13, 6, 70, 93, 67, 19, 10, SignedBytes.MAX_POWER_OF_TWO, 10}, "3acf81") + e.toString());
        }
    }
}
