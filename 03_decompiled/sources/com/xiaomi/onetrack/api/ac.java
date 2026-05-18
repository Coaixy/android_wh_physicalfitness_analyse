package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ac implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f11872a;

    public ac(m mVar) {
        this.f11872a = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Configuration configuration;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        j jVar;
        try {
            configuration = this.f11872a.f;
            iEventHook = this.f11872a.h;
            vVar = this.f11872a.i;
            z = this.f11872a.j;
            String a2 = h.a(configuration, iEventHook, vVar, z);
            jVar = this.f11872a.b;
            jVar.a(ijiami_1011.s.s.s.d(new byte[]{87, 13, 4, 70, 19, 3, 2, 14, 109, 83, 67, 7, 103, 16, Ascii.NAK, 83, Ascii.NAK, Ascii.ETB, Ascii.DC2}, "8ca2ab"), a2);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{125, 13, 3, 101, SignedBytes.MAX_POWER_OF_TWO, 3, 2, 14, 123, 93, 71}, "2cf12b"), ijiami_1011.s.s.s.d(new byte[]{5, Ascii.NAK, 81, 70, 81, 16, 4, 11, 70, 16, 82, Ascii.DC4, Ascii.DC4, 14, 66, 92, Ascii.DC4}, "fa0f4f") + e.toString());
        }
    }
}
