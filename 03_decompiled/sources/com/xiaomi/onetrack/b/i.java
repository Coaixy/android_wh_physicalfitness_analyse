package com.xiaomi.onetrack.b;

import com.google.common.base.Ascii;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f11926a;
    public final /* synthetic */ h b;

    public i(h hVar, ArrayList arrayList) {
        this.b = hVar;
        this.f11926a = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (p.f12021a) {
            p.a(s.d(new byte[]{115, 86, 15, 87, 88, 4, 37, 7, Byte.MAX_VALUE, 81, 89, 7, 87, 92, 19}, "09a11c"), s.d(new byte[]{71, Ascii.SYN, 93, 85, Ascii.SYN, 1, 91, 69}, "2f94bd") + this.f11926a);
        }
        this.b.b((ArrayList<l>) this.f11926a);
    }
}
