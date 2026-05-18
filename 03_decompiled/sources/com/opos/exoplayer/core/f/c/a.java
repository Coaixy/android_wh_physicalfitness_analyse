package com.opos.exoplayer.core.f.c;

import android.graphics.Bitmap;
import com.opos.exoplayer.core.f.c;
import com.opos.exoplayer.core.f.d;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    private final p f7765a;
    private final C0898a b;

    /* renamed from: com.opos.exoplayer.core.f.c.a$a, reason: collision with other inner class name */
    public static final class C0898a {

        /* renamed from: a, reason: collision with root package name */
        private final p f7766a = new p();
        private final int[] b = new int[256];
        private boolean c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;

        public com.opos.exoplayer.core.f.b a() {
            int i;
            if (this.d == 0 || this.e == 0 || this.h == 0 || this.i == 0 || this.f7766a.c() == 0 || this.f7766a.d() != this.f7766a.c() || !this.c) {
                return null;
            }
            this.f7766a.c(0);
            int i2 = this.h * this.i;
            int[] iArr = new int[i2];
            int i3 = 0;
            while (i3 < i2) {
                int g = this.f7766a.g();
                if (g != 0) {
                    i = i3 + 1;
                    iArr[i3] = this.b[g];
                } else {
                    int g2 = this.f7766a.g();
                    if (g2 != 0) {
                        i = ((g2 & 64) == 0 ? g2 & 63 : ((g2 & 63) << 8) | this.f7766a.g()) + i3;
                        Arrays.fill(iArr, i3, i, (g2 & 128) == 0 ? 0 : this.b[this.f7766a.g()]);
                    }
                }
                i3 = i;
            }
            Bitmap createBitmap = Bitmap.createBitmap(iArr, this.h, this.i, Bitmap.Config.ARGB_8888);
            float f = this.f;
            float f2 = this.d;
            float f3 = f / f2;
            float f4 = this.g;
            float f5 = this.e;
            return new com.opos.exoplayer.core.f.b(createBitmap, f3, 0, f4 / f5, 0, this.h / f2, this.i / f5);
        }

        public void b() {
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.f7766a.a(0);
            this.c = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(p pVar, int i) {
            if (i < 19) {
                return;
            }
            this.d = pVar.h();
            this.e = pVar.h();
            pVar.d(11);
            this.f = pVar.h();
            this.g = pVar.h();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(p pVar, int i) {
            if (i % 5 != 2) {
                return;
            }
            pVar.d(2);
            Arrays.fill(this.b, 0);
            int i2 = i / 5;
            for (int i3 = 0; i3 < i2; i3++) {
                int g = pVar.g();
                int g2 = pVar.g();
                int g3 = pVar.g();
                int g4 = pVar.g();
                double d = g2;
                double d2 = g3 - 128;
                double d3 = g4 - 128;
                this.b[g] = (y.a((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255) << 8) | (pVar.g() << 24) | (y.a((int) ((1.402d * d2) + d), 0, 255) << 16) | y.a((int) (d + (d3 * 1.772d)), 0, 255);
            }
            this.c = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(p pVar, int i) {
            int k;
            if (i < 4) {
                return;
            }
            pVar.d(3);
            int i2 = i - 4;
            if ((pVar.g() & 128) != 0) {
                if (i2 < 7 || (k = pVar.k()) < 4) {
                    return;
                }
                this.h = pVar.h();
                this.i = pVar.h();
                this.f7766a.a(k - 4);
                i2 = i - 11;
            }
            int d = this.f7766a.d();
            int c = this.f7766a.c();
            if (d >= c || i2 <= 0) {
                return;
            }
            int min = Math.min(i2, c - d);
            pVar.a(this.f7766a.f7840a, d, min);
            this.f7766a.c(d + min);
        }
    }

    public a() {
        super("PgsDecoder");
        this.f7765a = new p();
        this.b = new C0898a();
    }

    private static com.opos.exoplayer.core.f.b a(p pVar, C0898a c0898a) {
        int c = pVar.c();
        int g = pVar.g();
        int h = pVar.h();
        int d = pVar.d() + h;
        com.opos.exoplayer.core.f.b bVar = null;
        if (d > c) {
            pVar.c(c);
            return null;
        }
        if (g != 128) {
            switch (g) {
                case 20:
                    c0898a.a(pVar, h);
                    break;
                case 21:
                    c0898a.b(pVar, h);
                    break;
                case 22:
                    c0898a.c(pVar, h);
                    break;
            }
        } else {
            bVar = c0898a.a();
            c0898a.b();
        }
        pVar.c(d);
        return bVar;
    }

    @Override // com.opos.exoplayer.core.f.c
    public d a(byte[] bArr, int i, boolean z) {
        this.f7765a.a(bArr, i);
        this.b.b();
        ArrayList arrayList = new ArrayList();
        while (this.f7765a.b() >= 3) {
            com.opos.exoplayer.core.f.b a2 = a(this.f7765a, this.b);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new b(Collections.unmodifiableList(arrayList));
    }
}
