package com.opos.exoplayer.core.c.e;

import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.e.i;
import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.c.m;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class d extends i {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.exoplayer.core.i.i f7654a;
    private a b;

    public class a implements g, l {
        private long[] b;
        private long[] c;
        private long d = -1;
        private long e = -1;

        public a() {
        }

        @Override // com.opos.exoplayer.core.c.e.g
        public long a(long j) {
            long b = d.this.b(j);
            this.e = this.b[y.a(this.b, b, true, true)];
            return b;
        }

        @Override // com.opos.exoplayer.core.c.l
        public long b() {
            return d.this.f7654a.b();
        }

        @Override // com.opos.exoplayer.core.c.e.g
        public l c() {
            return this;
        }

        @Override // com.opos.exoplayer.core.c.e.g
        public long a(com.opos.exoplayer.core.c.f fVar) {
            long j = this.e;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.e = -1L;
            return j2;
        }

        @Override // com.opos.exoplayer.core.c.l
        public l.a b(long j) {
            int a2 = y.a(this.b, d.this.b(j), true, true);
            long a3 = d.this.a(this.b[a2]);
            m mVar = new m(a3, this.d + this.c[a2]);
            if (a3 < j) {
                long[] jArr = this.b;
                if (a2 != jArr.length - 1) {
                    int i = a2 + 1;
                    return new l.a(mVar, new m(d.this.a(jArr[i]), this.d + this.c[i]));
                }
            }
            return new l.a(mVar);
        }

        public void c(long j) {
            this.d = j;
        }

        public void a(p pVar) {
            pVar.d(1);
            int k = pVar.k() / 18;
            this.b = new long[k];
            this.c = new long[k];
            for (int i = 0; i < k; i++) {
                this.b[i] = pVar.q();
                this.c[i] = pVar.q();
                pVar.d(2);
            }
        }

        @Override // com.opos.exoplayer.core.c.l
        public boolean a() {
            return true;
        }
    }

    private int c(p pVar) {
        int i;
        int i2;
        int i3 = (pVar.f7840a[2] & 255) >> 4;
        switch (i3) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                i = i3 - 2;
                i2 = 576;
                break;
            case 6:
            case 7:
                pVar.d(4);
                pVar.A();
                int g = i3 == 6 ? pVar.g() : pVar.h();
                pVar.c(0);
                return g + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i = i3 - 8;
                i2 = 256;
                break;
            default:
                return -1;
        }
        return i2 << i;
    }

    @Override // com.opos.exoplayer.core.c.e.i
    public long b(p pVar) {
        if (a(pVar.f7840a)) {
            return c(pVar);
        }
        return -1L;
    }

    @Override // com.opos.exoplayer.core.c.e.i
    public void a(boolean z) {
        super.a(z);
        if (z) {
            this.f7654a = null;
            this.b = null;
        }
    }

    public static boolean a(p pVar) {
        return pVar.b() >= 5 && pVar.g() == 127 && pVar.m() == 1179402563;
    }

    @Override // com.opos.exoplayer.core.c.e.i
    public boolean a(p pVar, long j, i.b bVar) {
        byte[] bArr = pVar.f7840a;
        if (this.f7654a == null) {
            this.f7654a = new com.opos.exoplayer.core.i.i(bArr, 17);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 9, pVar.c());
            copyOfRange[4] = Byte.MIN_VALUE;
            List singletonList = Collections.singletonList(copyOfRange);
            int a2 = this.f7654a.a();
            com.opos.exoplayer.core.i.i iVar = this.f7654a;
            bVar.f7660a = Format.a(null, MimeTypes.AUDIO_FLAC, null, -1, a2, iVar.f, iVar.e, singletonList, null, 0, null);
            return true;
        }
        if ((bArr[0] & Byte.MAX_VALUE) == 3) {
            a aVar = new a();
            this.b = aVar;
            aVar.a(pVar);
            return true;
        }
        if (!a(bArr)) {
            return true;
        }
        a aVar2 = this.b;
        if (aVar2 != null) {
            aVar2.c(j);
            bVar.b = this.b;
        }
        return false;
    }

    private static boolean a(byte[] bArr) {
        return bArr[0] == -1;
    }
}
