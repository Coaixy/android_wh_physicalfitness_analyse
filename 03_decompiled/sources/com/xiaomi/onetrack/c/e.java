package com.xiaomi.onetrack.c;

import android.content.Intent;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f11936a;
    public final /* synthetic */ d b;

    public e(d dVar, Intent intent) {
        this.b = dVar;
        this.f11936a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String action = this.f11936a.getAction();
        if (action.equals(ijiami_1011.s.s.s.d(new byte[]{3, 87, 93, 74, 11, 88, 5, 75, 91, 94, 67, 3, 12, 77, Ascii.ETB, 89, 7, 69, 8, 10, 92, Ascii.RS, 100, 37, 48, 124, 124, 118, 59, 126, 39, 35}, "b998d1")) || action.equals(ijiami_1011.s.s.s.d(new byte[]{83, 15, 7, 75, 93, 92, 5, 75, 91, 94, 67, 3, 92, Ascii.NAK, 77, 88, 81, 65, 8, 10, 92, Ascii.RS, 100, 37, 96, 36, 38, 119, 109, 122, 47}, "2ac925"))) {
            com.xiaomi.onetrack.util.p.a(ijiami_1011.s.s.s.d(new byte[]{33, 78, 87, 91, Ascii.NAK, 120, 0, 11, 83, 87, 82, Ascii.DC4}, "d825a5"), ijiami_1011.s.s.s.d(new byte[]{74, 83, 19, 83, 1, 91, 65, 10, 92, Ascii.US, 88, 0, 95}, "90a6d5"));
            s.a().a(action.equals(ijiami_1011.s.s.s.d(new byte[]{86, 86, 84, 17, 86, 10, 5, 75, 91, 94, 67, 3, 89, 76, Ascii.RS, 2, 90, Ascii.ETB, 8, 10, 92, Ascii.RS, 100, 37, 101, 125, 117, 45, 102, 44, 47}, "780c9c")) ? 0 : 2, false);
            com.xiaomi.onetrack.a.c.b.a().b();
        }
    }
}
