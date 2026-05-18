package com.xiaomi.onetrack.c;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.xiaomi.onetrack.f.b f11937a;
    public final /* synthetic */ c b;

    public f(c cVar, com.xiaomi.onetrack.f.b bVar) {
        this.b = cVar;
        this.f11937a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.b.b(this.f11937a);
            com.xiaomi.onetrack.a.a.a().a(this.f11937a);
            com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{39, 71, 87, 93, SignedBytes.MAX_POWER_OF_TWO, 125, 0, 11, 83, 87, 82, Ascii.DC4}, "b12340"), ijiami_1011.s.s.s.d(new byte[]{88, 83, 80, 38, SignedBytes.MAX_POWER_OF_TWO, 85, 15, 17, 8, 16}, "974c60") + this.f11937a.e() + ijiami_1011.s.s.s.d(new byte[]{87, 0, 17, 5, 94}, "3aedd8") + this.f11937a.g().toString());
            s.a().a(this.f11937a.f(), false);
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.b(ijiami_1011.s.s.s.d(new byte[]{39, 19, 1, 89, 17, 122, 0, 11, 83, 87, 82, Ascii.DC4}, "bed7e7"), ijiami_1011.s.s.s.d(new byte[]{112, Ascii.DC4, 1, 13, 66, Byte.MAX_VALUE, 0, 11, 83, 87, 82, Ascii.DC4, Ascii.ESC, 3, 0, 7, 115, 68, 4, 11, 70, 16, 82, Ascii.RS, 86, 7, Ascii.DC4, Ascii.ETB, 95, 93, 15, 95, Ascii.DC2}, "5bdc62"), e);
        }
    }
}
