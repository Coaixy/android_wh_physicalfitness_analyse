package com.xiaomi.onetrack.c;

import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f11948a;
    public final /* synthetic */ p b;

    public q(p pVar, boolean z) {
        this.b = pVar;
        this.f11948a = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a();
        try {
            if (this.f11948a) {
                int[] iArr = {0, 1, 2};
                for (int i = 0; i < 3; i++) {
                    int i2 = iArr[i];
                    int a2 = com.xiaomi.onetrack.b.n.a(i2);
                    if (!this.b.hasMessages(i2)) {
                        this.b.sendEmptyMessageDelayed(i2, a2);
                    }
                }
            }
        } catch (Exception e) {
            com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{101, 67, 91, 10, 87, 1, 53, 12, 95, 85, 69}, "037e6e"), ijiami_1011.s.s.s.d(new byte[]{92, 0, 71, 51, 82, 81, 4, 12, 68, 85, 69, 70, 87, Ascii.ETB, 65, 14, 69, 8, 65}, "2e3a72") + e);
        }
    }
}
