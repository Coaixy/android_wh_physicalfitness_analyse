package com.opos.exoplayer.core.c.d;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.d.g;
import com.opos.exoplayer.core.drm.DrmInitData;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.metadata.Metadata;
import com.opos.exoplayer.core.video.ColorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class h {

    /* renamed from: a, reason: collision with root package name */
    private static final int f7636a = y.f("vide");
    private static final int b = y.f("soun");
    private static final int c = y.f("text");
    private static final int d = y.f("sbtl");
    private static final int e = y.f("subt");
    private static final int f = y.f("clcp");
    private static final int g = y.f("meta");

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f7637a;
        public int b;
        public int c;
        public long d;
        private final boolean e;
        private final p f;
        private final p g;
        private int h;
        private int i;

        public a(p pVar, p pVar2, boolean z) {
            this.g = pVar;
            this.f = pVar2;
            this.e = z;
            pVar2.c(12);
            this.f7637a = pVar2.u();
            pVar.c(12);
            this.i = pVar.u();
            com.opos.exoplayer.core.i.a.b(pVar.o() == 1, "first_chunk must be 1");
            this.b = -1;
        }

        public boolean a() {
            int i = this.b + 1;
            this.b = i;
            if (i == this.f7637a) {
                return false;
            }
            this.d = this.e ? this.f.w() : this.f.m();
            if (this.b == this.h) {
                this.c = this.g.u();
                this.g.d(4);
                int i2 = this.i - 1;
                this.i = i2;
                this.h = i2 > 0 ? this.g.u() - 1 : -1;
            }
            return true;
        }
    }

    public interface b {
        int a();

        int b();

        boolean c();
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final com.opos.exoplayer.core.c.d.f[] f7638a;
        public Format b;
        public int c;
        public int d = 0;

        public c(int i) {
            this.f7638a = new com.opos.exoplayer.core.c.d.f[i];
        }
    }

    public static final class d implements b {

        /* renamed from: a, reason: collision with root package name */
        private final int f7639a;
        private final int b;
        private final p c;

        public d(g.b bVar) {
            p pVar = bVar.aP;
            this.c = pVar;
            pVar.c(12);
            this.f7639a = pVar.u();
            this.b = pVar.u();
        }

        @Override // com.opos.exoplayer.core.c.d.h.b
        public int a() {
            return this.b;
        }

        @Override // com.opos.exoplayer.core.c.d.h.b
        public int b() {
            int i = this.f7639a;
            return i == 0 ? this.c.u() : i;
        }

        @Override // com.opos.exoplayer.core.c.d.h.b
        public boolean c() {
            return this.f7639a != 0;
        }
    }

    public static final class e implements b {

        /* renamed from: a, reason: collision with root package name */
        private final p f7640a;
        private final int b;
        private final int c;
        private int d;
        private int e;

        public e(g.b bVar) {
            p pVar = bVar.aP;
            this.f7640a = pVar;
            pVar.c(12);
            this.c = pVar.u() & 255;
            this.b = pVar.u();
        }

        @Override // com.opos.exoplayer.core.c.d.h.b
        public int a() {
            return this.b;
        }

        @Override // com.opos.exoplayer.core.c.d.h.b
        public int b() {
            int i = this.c;
            if (i == 8) {
                return this.f7640a.g();
            }
            if (i == 16) {
                return this.f7640a.h();
            }
            int i2 = this.d;
            this.d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.e & 15;
            }
            int g = this.f7640a.g();
            this.e = g;
            return (g & 240) >> 4;
        }

        @Override // com.opos.exoplayer.core.c.d.h.b
        public boolean c() {
            return false;
        }
    }

    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        private final int f7641a;
        private final long b;
        private final int c;

        public f(int i, long j, int i2) {
            this.f7641a = i;
            this.b = j;
            this.c = i2;
        }
    }

    private static long a(p pVar) {
        pVar.c(8);
        pVar.d(g.a(pVar.o()) != 0 ? 16 : 8);
        return pVar.m();
    }

    private static int b(p pVar, int i, int i2) {
        int d2 = pVar.d();
        while (d2 - i < i2) {
            pVar.c(d2);
            int o = pVar.o();
            com.opos.exoplayer.core.i.a.a(o > 0, "childAtomSize should be positive");
            if (pVar.o() == g.J) {
                return d2;
            }
            d2 += o;
        }
        return -1;
    }

    private static float c(p pVar, int i) {
        pVar.c(i + 8);
        return pVar.u() / pVar.u();
    }

    private static Pair<Long, String> d(p pVar) {
        pVar.c(8);
        int a2 = g.a(pVar.o());
        pVar.d(a2 == 0 ? 8 : 16);
        long m = pVar.m();
        pVar.d(a2 == 0 ? 4 : 8);
        int h = pVar.h();
        return Pair.create(Long.valueOf(m), "" + ((char) (((h >> 10) & 31) + 96)) + ((char) (((h >> 5) & 31) + 96)) + ((char) ((h & 31) + 96)));
    }

    private static int e(p pVar) {
        int g2 = pVar.g();
        int i = g2 & 127;
        while ((g2 & 128) == 128) {
            g2 = pVar.g();
            i = (i << 7) | (g2 & 127);
        }
        return i;
    }

    private static Pair<long[], long[]> a(g.a aVar) {
        g.b d2;
        if (aVar == null || (d2 = aVar.d(g.Q)) == null) {
            return Pair.create(null, null);
        }
        p pVar = d2.aP;
        pVar.c(8);
        int a2 = g.a(pVar.o());
        int u = pVar.u();
        long[] jArr = new long[u];
        long[] jArr2 = new long[u];
        for (int i = 0; i < u; i++) {
            jArr[i] = a2 == 1 ? pVar.w() : pVar.m();
            jArr2[i] = a2 == 1 ? pVar.q() : pVar.o();
            if (pVar.j() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            pVar.d(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static f b(p pVar) {
        long j;
        pVar.c(8);
        int a2 = g.a(pVar.o());
        pVar.d(a2 == 0 ? 8 : 16);
        int o = pVar.o();
        pVar.d(4);
        int d2 = pVar.d();
        int i = a2 == 0 ? 4 : 8;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            j = -9223372036854775807L;
            if (i3 >= i) {
                pVar.d(i);
                break;
            }
            if (pVar.f7840a[d2 + i3] != -1) {
                long m = a2 == 0 ? pVar.m() : pVar.w();
                if (m != 0) {
                    j = m;
                }
            } else {
                i3++;
            }
        }
        pVar.d(16);
        int o2 = pVar.o();
        int o3 = pVar.o();
        pVar.d(4);
        int o4 = pVar.o();
        int o5 = pVar.o();
        if (o2 == 0 && o3 == 65536 && o4 == -65536 && o5 == 0) {
            i2 = 90;
        } else if (o2 == 0 && o3 == -65536 && o4 == 65536 && o5 == 0) {
            i2 = 270;
        } else if (o2 == -65536 && o3 == 0 && o4 == 0 && o5 == -65536) {
            i2 = 180;
        }
        return new f(o, j, i2);
    }

    private static int c(p pVar) {
        pVar.c(16);
        int o = pVar.o();
        if (o == b) {
            return 1;
        }
        if (o == f7636a) {
            return 2;
        }
        if (o == c || o == d || o == e || o == f) {
            return 3;
        }
        return o == g ? 4 : -1;
    }

    private static Pair<String, byte[]> d(p pVar, int i) {
        pVar.c(i + 12);
        pVar.d(1);
        e(pVar);
        pVar.d(2);
        int g2 = pVar.g();
        if ((g2 & 128) != 0) {
            pVar.d(2);
        }
        if ((g2 & 64) != 0) {
            pVar.d(pVar.h());
        }
        if ((g2 & 32) != 0) {
            pVar.d(2);
        }
        pVar.d(1);
        e(pVar);
        String a2 = com.opos.exoplayer.core.i.m.a(pVar.g());
        if ("audio/mpeg".equals(a2) || MimeTypes.AUDIO_DTS.equals(a2) || MimeTypes.AUDIO_DTS_HD.equals(a2)) {
            return Pair.create(a2, null);
        }
        pVar.d(12);
        pVar.d(1);
        int e2 = e(pVar);
        byte[] bArr = new byte[e2];
        pVar.a(bArr, 0, e2);
        return Pair.create(a2, bArr);
    }

    public static Pair<Integer, com.opos.exoplayer.core.c.d.f> a(p pVar, int i, int i2) {
        int i3 = i + 8;
        int i4 = -1;
        int i5 = 0;
        String str = null;
        Integer num = null;
        while (i3 - i < i2) {
            pVar.c(i3);
            int o = pVar.o();
            int o2 = pVar.o();
            if (o2 == g.ab) {
                num = Integer.valueOf(pVar.o());
            } else if (o2 == g.W) {
                pVar.d(4);
                str = pVar.e(4);
            } else if (o2 == g.X) {
                i4 = i3;
                i5 = o;
            }
            i3 += o;
        }
        if (!C.CENC_TYPE_cenc.equals(str) && !C.CENC_TYPE_cbc1.equals(str) && !C.CENC_TYPE_cens.equals(str) && !C.CENC_TYPE_cbcs.equals(str)) {
            return null;
        }
        com.opos.exoplayer.core.i.a.a(num != null, "frma atom is mandatory");
        com.opos.exoplayer.core.i.a.a(i4 != -1, "schi atom is mandatory");
        com.opos.exoplayer.core.c.d.f a2 = a(pVar, i4, i5, str);
        com.opos.exoplayer.core.i.a.a(a2 != null, "tenc atom is mandatory");
        return Pair.create(num, a2);
    }

    private static Metadata b(p pVar, int i) {
        pVar.d(8);
        ArrayList arrayList = new ArrayList();
        while (pVar.d() < i) {
            Metadata.Entry a2 = j.a(pVar);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair<Integer, com.opos.exoplayer.core.c.d.f> c(p pVar, int i, int i2) {
        Pair<Integer, com.opos.exoplayer.core.c.d.f> a2;
        int d2 = pVar.d();
        while (d2 - i < i2) {
            pVar.c(d2);
            int o = pVar.o();
            com.opos.exoplayer.core.i.a.a(o > 0, "childAtomSize should be positive");
            if (pVar.o() == g.V && (a2 = a(pVar, d2, o)) != null) {
                return a2;
            }
            d2 += o;
        }
        return null;
    }

    private static byte[] d(p pVar, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            pVar.c(i3);
            int o = pVar.o();
            if (pVar.o() == g.aI) {
                return Arrays.copyOfRange(pVar.f7840a, i3, o + i3);
            }
            i3 += o;
        }
        return null;
    }

    public static com.opos.exoplayer.core.c.d.e a(g.a aVar, g.b bVar, long j, DrmInitData drmInitData, boolean z, boolean z2) {
        g.b bVar2;
        long j2;
        long[] jArr;
        long[] jArr2;
        g.a e2 = aVar.e(g.E);
        int c2 = c(e2.d(g.S).aP);
        if (c2 == -1) {
            return null;
        }
        f b2 = b(aVar.d(g.O).aP);
        if (j == -9223372036854775807L) {
            bVar2 = bVar;
            j2 = b2.b;
        } else {
            bVar2 = bVar;
            j2 = j;
        }
        long a2 = a(bVar2.aP);
        long d2 = j2 != -9223372036854775807L ? y.d(j2, 1000000L, a2) : -9223372036854775807L;
        g.a e3 = e2.e(g.F).e(g.G);
        Pair<Long, String> d3 = d(e2.d(g.R).aP);
        c a3 = a(e3.d(g.T).aP, b2.f7641a, b2.c, (String) d3.second, drmInitData, z2);
        if (z) {
            jArr = null;
            jArr2 = null;
        } else {
            Pair<long[], long[]> a4 = a(aVar.e(g.P));
            long[] jArr3 = (long[]) a4.first;
            jArr2 = (long[]) a4.second;
            jArr = jArr3;
        }
        if (a3.b == null) {
            return null;
        }
        return new com.opos.exoplayer.core.c.d.e(b2.f7641a, c2, ((Long) d3.first).longValue(), a2, d2, a3.b, a3.d, a3.f7638a, a3.c, jArr, jArr2);
    }

    private static com.opos.exoplayer.core.c.d.f a(p pVar, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            pVar.c(i5);
            int o = pVar.o();
            if (pVar.o() == g.Y) {
                int a2 = g.a(pVar.o());
                pVar.d(1);
                if (a2 == 0) {
                    pVar.d(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int g2 = pVar.g();
                    i3 = g2 & 15;
                    i4 = (g2 & 240) >> 4;
                }
                boolean z = pVar.g() == 1;
                int g3 = pVar.g();
                byte[] bArr2 = new byte[16];
                pVar.a(bArr2, 0, 16);
                if (z && g3 == 0) {
                    int g4 = pVar.g();
                    bArr = new byte[g4];
                    pVar.a(bArr, 0, g4);
                }
                return new com.opos.exoplayer.core.c.d.f(z, str, g3, bArr2, i4, i3, bArr);
            }
            i5 += o;
        }
    }

    private static c a(p pVar, int i, int i2, String str, DrmInitData drmInitData, boolean z) {
        pVar.c(12);
        int o = pVar.o();
        c cVar = new c(o);
        for (int i3 = 0; i3 < o; i3++) {
            int d2 = pVar.d();
            int o2 = pVar.o();
            com.opos.exoplayer.core.i.a.a(o2 > 0, "childAtomSize should be positive");
            int o3 = pVar.o();
            if (o3 == g.b || o3 == g.c || o3 == g.Z || o3 == g.ak || o3 == g.d || o3 == g.e || o3 == g.f || o3 == g.aJ || o3 == g.aK) {
                a(pVar, o3, d2, o2, i, i2, drmInitData, cVar, i3);
            } else if (o3 == g.i || o3 == g.aa || o3 == g.n || o3 == g.p || o3 == g.r || o3 == g.u || o3 == g.s || o3 == g.t || o3 == g.ax || o3 == g.ay || o3 == g.l || o3 == g.m || o3 == g.j || o3 == g.aN) {
                a(pVar, o3, d2, o2, i, str, z, drmInitData, cVar, i3);
            } else if (o3 == g.aj || o3 == g.at || o3 == g.au || o3 == g.av || o3 == g.aw) {
                a(pVar, o3, d2, o2, i, str, cVar);
            } else if (o3 == g.aM) {
                cVar.b = Format.a(Integer.toString(i), MimeTypes.APPLICATION_CAMERA_MOTION, (String) null, -1, (DrmInitData) null);
            }
            pVar.c(d2 + o2);
        }
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.opos.exoplayer.core.c.d.m a(com.opos.exoplayer.core.c.d.e r46, com.opos.exoplayer.core.c.d.g.a r47, com.opos.exoplayer.core.c.i r48) {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.d.h.a(com.opos.exoplayer.core.c.d.e, com.opos.exoplayer.core.c.d.g$a, com.opos.exoplayer.core.c.i):com.opos.exoplayer.core.c.d.m");
    }

    public static Metadata a(g.b bVar, boolean z) {
        if (z) {
            return null;
        }
        p pVar = bVar.aP;
        pVar.c(8);
        while (pVar.b() >= 8) {
            int d2 = pVar.d();
            int o = pVar.o();
            if (pVar.o() == g.aA) {
                pVar.c(d2);
                return a(pVar, d2 + o);
            }
            pVar.d(o - 8);
        }
        return null;
    }

    private static Metadata a(p pVar, int i) {
        pVar.d(12);
        while (pVar.d() < i) {
            int d2 = pVar.d();
            int o = pVar.o();
            if (pVar.o() == g.aB) {
                pVar.c(d2);
                return b(pVar, d2 + o);
            }
            pVar.d(o - 8);
        }
        return null;
    }

    private static void a(p pVar, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, c cVar, int i6) {
        DrmInitData drmInitData2 = drmInitData;
        pVar.c(i2 + 16);
        pVar.d(16);
        int h = pVar.h();
        int h2 = pVar.h();
        pVar.d(50);
        int d2 = pVar.d();
        String str = null;
        int i7 = i;
        if (i7 == g.Z) {
            Pair<Integer, com.opos.exoplayer.core.c.d.f> c2 = c(pVar, i2, i3);
            if (c2 != null) {
                i7 = ((Integer) c2.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.a(((com.opos.exoplayer.core.c.d.f) c2.second).b);
                cVar.f7638a[i6] = (com.opos.exoplayer.core.c.d.f) c2.second;
            }
            pVar.c(d2);
        }
        DrmInitData drmInitData3 = drmInitData2;
        float f2 = 1.0f;
        List<byte[]> list = null;
        byte[] bArr = null;
        int i8 = -1;
        boolean z = false;
        while (d2 - i2 < i3) {
            pVar.c(d2);
            int d3 = pVar.d();
            int o = pVar.o();
            if (o == 0 && pVar.d() - i2 == i3) {
                break;
            }
            int i9 = 1;
            com.opos.exoplayer.core.i.a.a(o > 0, "childAtomSize should be positive");
            int o2 = pVar.o();
            if (o2 == g.H) {
                com.opos.exoplayer.core.i.a.b(str == null);
                pVar.c(d3 + 8);
                com.opos.exoplayer.core.video.a a2 = com.opos.exoplayer.core.video.a.a(pVar);
                list = a2.f7881a;
                cVar.c = a2.b;
                str = MimeTypes.VIDEO_H264;
                if (!z) {
                    f2 = a2.e;
                }
            } else if (o2 == g.I) {
                com.opos.exoplayer.core.i.a.b(str == null);
                pVar.c(d3 + 8);
                com.opos.exoplayer.core.video.b a3 = com.opos.exoplayer.core.video.b.a(pVar);
                list = a3.f7882a;
                cVar.c = a3.b;
                str = MimeTypes.VIDEO_H265;
            } else if (o2 == g.aL) {
                com.opos.exoplayer.core.i.a.b(str == null);
                str = i7 == g.aJ ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
            } else if (o2 == g.g) {
                com.opos.exoplayer.core.i.a.b(str == null);
                str = MimeTypes.VIDEO_H263;
            } else if (o2 == g.J) {
                com.opos.exoplayer.core.i.a.b(str == null);
                Pair<String, byte[]> d4 = d(pVar, d3);
                str = (String) d4.first;
                list = Collections.singletonList(d4.second);
            } else if (o2 == g.ai) {
                f2 = c(pVar, d3);
                z = true;
            } else if (o2 == g.aH) {
                bArr = d(pVar, d3, o);
            } else if (o2 == g.aG) {
                int g2 = pVar.g();
                pVar.d(3);
                if (g2 == 0) {
                    int g3 = pVar.g();
                    if (g3 != 0) {
                        if (g3 != 1) {
                            i9 = 2;
                            if (g3 != 2) {
                                if (g3 == 3) {
                                    i8 = 3;
                                }
                            }
                        }
                        i8 = i9;
                    } else {
                        i8 = 0;
                    }
                }
            }
            d2 += o;
        }
        if (str == null) {
            return;
        }
        cVar.b = Format.a(Integer.toString(i4), str, (String) null, -1, -1, h, h2, -1.0f, list, i5, f2, bArr, i8, (ColorInfo) null, drmInitData3);
    }

    private static void a(p pVar, int i, int i2, int i3, int i4, String str, c cVar) {
        pVar.c(i2 + 16);
        int i5 = g.aj;
        String str2 = MimeTypes.APPLICATION_TTML;
        List list = null;
        long j = Long.MAX_VALUE;
        if (i != i5) {
            if (i == g.at) {
                int i6 = i3 - 16;
                byte[] bArr = new byte[i6];
                pVar.a(bArr, 0, i6);
                list = Collections.singletonList(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i == g.au) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i == g.av) {
                j = 0;
            } else {
                if (i != g.aw) {
                    throw new IllegalStateException();
                }
                cVar.d = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        cVar.b = Format.a(Integer.toString(i4), str2, null, -1, 0, str, -1, null, j, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void a(p pVar, int i, int i2, int i3, int i4, String str, boolean z, DrmInitData drmInitData, c cVar, int i5) {
        int i6;
        int s;
        int i7;
        String str2;
        String str3;
        DrmInitData drmInitData2;
        boolean z2;
        int i8;
        int i9;
        int i10;
        Format b2;
        int i11 = i2;
        DrmInitData drmInitData3 = drmInitData;
        pVar.c(i11 + 16);
        int i12 = 0;
        if (z) {
            i6 = pVar.h();
            pVar.d(6);
        } else {
            pVar.d(8);
            i6 = 0;
        }
        int i13 = 2;
        boolean z3 = true;
        if (i6 == 0 || i6 == 1) {
            int h = pVar.h();
            pVar.d(6);
            s = pVar.s();
            if (i6 == 1) {
                pVar.d(16);
            }
            i7 = h;
        } else {
            if (i6 != 2) {
                return;
            }
            pVar.d(16);
            s = (int) Math.round(pVar.x());
            i7 = pVar.u();
            pVar.d(20);
        }
        int d2 = pVar.d();
        int i14 = i;
        if (i14 == g.aa) {
            Pair<Integer, com.opos.exoplayer.core.c.d.f> c2 = c(pVar, i11, i3);
            if (c2 != null) {
                i14 = ((Integer) c2.first).intValue();
                drmInitData3 = drmInitData3 == null ? null : drmInitData3.a(((com.opos.exoplayer.core.c.d.f) c2.second).b);
                cVar.f7638a[i5] = (com.opos.exoplayer.core.c.d.f) c2.second;
            }
            pVar.c(d2);
        }
        DrmInitData drmInitData4 = drmInitData3;
        int i15 = g.n;
        String str4 = MimeTypes.AUDIO_RAW;
        String str5 = i14 == i15 ? MimeTypes.AUDIO_AC3 : i14 == g.p ? MimeTypes.AUDIO_E_AC3 : i14 == g.r ? MimeTypes.AUDIO_DTS : (i14 == g.s || i14 == g.t) ? MimeTypes.AUDIO_DTS_HD : i14 == g.u ? MimeTypes.AUDIO_DTS_EXPRESS : i14 == g.ax ? MimeTypes.AUDIO_AMR_NB : i14 == g.ay ? MimeTypes.AUDIO_AMR_WB : (i14 == g.l || i14 == g.m) ? MimeTypes.AUDIO_RAW : i14 == g.j ? "audio/mpeg" : i14 == g.aN ? MimeTypes.AUDIO_ALAC : null;
        int i16 = s;
        int i17 = i7;
        int i18 = d2;
        byte[] bArr = null;
        while (i18 - i11 < i3) {
            pVar.c(i18);
            int o = pVar.o();
            com.opos.exoplayer.core.i.a.a(o > 0 ? z3 : i12, "childAtomSize should be positive");
            int o2 = pVar.o();
            int i19 = g.J;
            if (o2 == i19) {
                str2 = str5;
                str3 = str4;
                drmInitData2 = drmInitData4;
                z2 = z3;
                i8 = i13;
                i9 = i12;
            } else if (z && o2 == g.k) {
                str2 = str5;
                str3 = str4;
                drmInitData2 = drmInitData4;
                i8 = i13;
                i9 = i12;
                z2 = true;
            } else {
                if (o2 == g.o) {
                    pVar.c(i18 + 8);
                    b2 = com.opos.exoplayer.core.a.a.a(pVar, Integer.toString(i4), str, drmInitData4);
                } else if (o2 == g.q) {
                    pVar.c(i18 + 8);
                    b2 = com.opos.exoplayer.core.a.a.b(pVar, Integer.toString(i4), str, drmInitData4);
                } else {
                    if (o2 == g.v) {
                        i10 = i18;
                        str2 = str5;
                        str3 = str4;
                        drmInitData2 = drmInitData4;
                        z2 = true;
                        i8 = i13;
                        i9 = i12;
                        cVar.b = Format.a(Integer.toString(i4), str5, null, -1, -1, i17, i16, null, drmInitData2, 0, str);
                        o = o;
                    } else {
                        i10 = i18;
                        str2 = str5;
                        str3 = str4;
                        drmInitData2 = drmInitData4;
                        i8 = i13;
                        i9 = i12;
                        z2 = true;
                        if (o2 == g.aN) {
                            byte[] bArr2 = new byte[o];
                            i18 = i10;
                            pVar.c(i18);
                            pVar.a(bArr2, i9, o);
                            bArr = bArr2;
                            str5 = str2;
                            i18 += o;
                            i12 = i9;
                            z3 = z2;
                            drmInitData4 = drmInitData2;
                            i13 = i8;
                            str4 = str3;
                            i11 = i2;
                        }
                    }
                    i18 = i10;
                    str5 = str2;
                    i18 += o;
                    i12 = i9;
                    z3 = z2;
                    drmInitData4 = drmInitData2;
                    i13 = i8;
                    str4 = str3;
                    i11 = i2;
                }
                cVar.b = b2;
                str2 = str5;
                str3 = str4;
                drmInitData2 = drmInitData4;
                i8 = i13;
                i9 = i12;
                z2 = true;
                str5 = str2;
                i18 += o;
                i12 = i9;
                z3 = z2;
                drmInitData4 = drmInitData2;
                i13 = i8;
                str4 = str3;
                i11 = i2;
            }
            int b3 = o2 == i19 ? i18 : b(pVar, i18, o);
            if (b3 != -1) {
                Pair<String, byte[]> d3 = d(pVar, b3);
                str5 = (String) d3.first;
                bArr = (byte[]) d3.second;
                if (MimeTypes.AUDIO_AAC.equals(str5)) {
                    Pair<Integer, Integer> a2 = com.opos.exoplayer.core.i.f.a(bArr);
                    i16 = ((Integer) a2.first).intValue();
                    i17 = ((Integer) a2.second).intValue();
                }
                i18 += o;
                i12 = i9;
                z3 = z2;
                drmInitData4 = drmInitData2;
                i13 = i8;
                str4 = str3;
                i11 = i2;
            }
            str5 = str2;
            i18 += o;
            i12 = i9;
            z3 = z2;
            drmInitData4 = drmInitData2;
            i13 = i8;
            str4 = str3;
            i11 = i2;
        }
        String str6 = str5;
        String str7 = str4;
        DrmInitData drmInitData5 = drmInitData4;
        int i20 = i13;
        if (cVar.b != null || str6 == null) {
            return;
        }
        cVar.b = Format.a(Integer.toString(i4), str6, (String) null, -1, -1, i17, i16, str7.equals(str6) ? i20 : -1, (List<byte[]>) (bArr != null ? Collections.singletonList(bArr) : null), drmInitData5, 0, str);
    }
}
