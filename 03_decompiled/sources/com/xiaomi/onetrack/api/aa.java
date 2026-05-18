package com.xiaomi.onetrack.api;

import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class aa implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11870a;
    public final /* synthetic */ m b;

    public aa(m mVar, String str) {
        this.b = mVar;
        this.f11870a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.xiaomi.onetrack.util.o.a().a(this.f11870a);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{41, 92, 0, 97, Ascii.SYN, 7, 2, 14, 123, 93, 71}, "f2e5df"), ijiami_1011.s.s.s.d(new byte[]{68, 1, Ascii.NAK, 44, 91, 16, Ascii.NAK, 4, 92, 83, 82, 47, 83, 68, 4, Ascii.ETB, 71, 12, 19, 95, Ascii.DC2}, "7dae5c") + e.toString());
        }
    }
}
