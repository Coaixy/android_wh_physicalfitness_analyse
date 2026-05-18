package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.ServiceQualityEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ab implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ServiceQualityEvent f11871a;
    public final /* synthetic */ m b;

    public ab(m mVar, ServiceQualityEvent serviceQualityEvent) {
        this.b = mVar;
        this.f11871a = serviceQualityEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        Configuration configuration;
        OneTrack.IEventHook iEventHook;
        com.xiaomi.onetrack.util.v vVar;
        boolean z;
        j jVar;
        try {
            ServiceQualityEvent serviceQualityEvent = this.f11871a;
            configuration = this.b.f;
            iEventHook = this.b.h;
            vVar = this.b.i;
            z = this.b.j;
            String a2 = h.a(serviceQualityEvent, configuration, iEventHook, vVar, z);
            jVar = this.b.b;
            jVar.a(ijiami_1011.s.s.s.d(new byte[]{13, SignedBytes.MAX_POWER_OF_TWO, 58, SignedBytes.MAX_POWER_OF_TWO, 83, 16, Ascii.ETB, 12, 81, 85, 104, Ascii.ETB, Ascii.ETB, 85, 9, 90, 66, Ascii.ESC}, "b4e36b"), a2);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{Byte.MAX_VALUE, 91, 3, 49, 19, 84, 2, 14, 123, 93, 71}, "05fea5"), ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 69, 7, 6, 92, 122, 4, 17, 115, 70, 86, 15, 13, 86, 4, 9, 82, 113, Ascii.ETB, 0, 92, 68, Ascii.ETB, 3, 19, 69, 9, Ascii.ETB, 13, Ascii.DC4}, "a7fe74") + e.toString());
        }
    }
}
