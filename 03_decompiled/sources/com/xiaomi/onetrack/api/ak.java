package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import kotlin.io.encoding.Base64;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ak implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11880a;
    public final /* synthetic */ String b;
    public final /* synthetic */ m c;

    public ak(m mVar, Object obj, String str) {
        this.c = mVar;
        this.f11880a = obj;
        this.b = str;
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
            if (!com.xiaomi.onetrack.util.r.b(this.f11880a)) {
                com.xiaomi.onetrack.util.r.a(ijiami_1011.s.s.s.d(new byte[]{45, 13, 85, 102, 17, 0, 2, 14, 123, 93, 71}, "bc02ca"), this.b);
                return;
            }
            f = this.c.f(ijiami_1011.s.s.s.d(new byte[]{90, 70, Base64.padSymbol, Ascii.NAK, 16, 9, 7, 12, 94, 85, 104, Ascii.NAK, 80, 70}, "52bebf"));
            JSONObject put = new JSONObject().put(this.b, this.f11880a);
            configuration = this.c.f;
            iEventHook = this.c.h;
            vVar = this.c.i;
            z = this.c.j;
            String a2 = h.a(put, configuration, iEventHook, f, vVar, z);
            jVar = this.c.b;
            jVar.a(ijiami_1011.s.s.s.d(new byte[]{95, 66, 57, 73, 16, 91, 7, 12, 94, 85, 104, Ascii.NAK, 85, 66}, "06f9b4"), a2);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{124, 93, 84, 55, 74, 82, 2, 14, 123, 93, 71}, "331c83"), ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 82, SignedBytes.MAX_POWER_OF_TWO, 108, 71, 1, 19, 53, SignedBytes.MAX_POWER_OF_TWO, 95, 81, 15, 10, 82, Ascii.DC4, 74, 93, 10, 6, 9, 87, 16, 82, Ascii.DC4, Ascii.DC4, 88, 70, 3}, "f7494d") + e.toString());
        }
    }
}
