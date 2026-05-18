package com.opos.exoplayer.core.video;

import com.opos.exoplayer.core.i.n;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.o;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final List<byte[]> f7881a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    private a(List<byte[]> list, int i, int i2, int i3, float f) {
        this.f7881a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f;
    }

    public static a a(p pVar) {
        int i;
        int i2;
        float f;
        try {
            pVar.d(4);
            int g = (pVar.g() & 3) + 1;
            if (g == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int g2 = pVar.g() & 31;
            for (int i3 = 0; i3 < g2; i3++) {
                arrayList.add(b(pVar));
            }
            int g3 = pVar.g();
            for (int i4 = 0; i4 < g3; i4++) {
                arrayList.add(b(pVar));
            }
            if (g2 > 0) {
                n.b a2 = n.a((byte[]) arrayList.get(0), g, ((byte[]) arrayList.get(0)).length);
                int i5 = a2.b;
                int i6 = a2.c;
                f = a2.d;
                i = i5;
                i2 = i6;
            } else {
                i = -1;
                i2 = -1;
                f = 1.0f;
            }
            return new a(arrayList, g, i, i2, f);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new o("Error parsing AVC config", e);
        }
    }

    private static byte[] b(p pVar) {
        int h = pVar.h();
        int d = pVar.d();
        pVar.d(h);
        return com.opos.exoplayer.core.i.f.a(pVar.f7840a, d, h);
    }
}
