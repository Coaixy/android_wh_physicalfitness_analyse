package com.opos.exoplayer.core.video;

import com.opos.exoplayer.core.i.n;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.o;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final List<byte[]> f7882a;
    public final int b;

    private b(List<byte[]> list, int i) {
        this.f7882a = list;
        this.b = i;
    }

    public static b a(p pVar) {
        try {
            pVar.d(21);
            int g = pVar.g() & 3;
            int g2 = pVar.g();
            int d = pVar.d();
            int i = 0;
            for (int i2 = 0; i2 < g2; i2++) {
                pVar.d(1);
                int h = pVar.h();
                for (int i3 = 0; i3 < h; i3++) {
                    int h2 = pVar.h();
                    i += h2 + 4;
                    pVar.d(h2);
                }
            }
            pVar.c(d);
            byte[] bArr = new byte[i];
            int i4 = 0;
            for (int i5 = 0; i5 < g2; i5++) {
                pVar.d(1);
                int h3 = pVar.h();
                for (int i6 = 0; i6 < h3; i6++) {
                    int h4 = pVar.h();
                    byte[] bArr2 = n.f7836a;
                    System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                    int length = i4 + bArr2.length;
                    System.arraycopy(pVar.f7840a, pVar.d(), bArr, length, h4);
                    i4 = length + h4;
                    pVar.d(h4);
                }
            }
            return new b(i == 0 ? null : Collections.singletonList(bArr), g + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new o("Error parsing HEVC config", e);
        }
    }
}
