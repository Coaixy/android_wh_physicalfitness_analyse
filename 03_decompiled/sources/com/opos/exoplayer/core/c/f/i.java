package com.opos.exoplayer.core.c.f;

import android.util.Pair;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.f.u;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    private static final double[] f7671a = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String b;
    private com.opos.exoplayer.core.c.n c;
    private boolean d;
    private long e;
    private final boolean[] f = new boolean[4];
    private final a g = new a(128);
    private long h;
    private boolean i;
    private long j;
    private long k;
    private long l;
    private boolean m;
    private boolean n;

    public static final class a {
        private static final byte[] d = {0, 0, 1};

        /* renamed from: a, reason: collision with root package name */
        public int f7672a;
        public int b;
        public byte[] c;
        private boolean e;

        public a(int i) {
            this.c = new byte[i];
        }

        public void a() {
            this.e = false;
            this.f7672a = 0;
            this.b = 0;
        }

        public void a(byte[] bArr, int i, int i2) {
            if (this.e) {
                int i3 = i2 - i;
                byte[] bArr2 = this.c;
                int length = bArr2.length;
                int i4 = this.f7672a + i3;
                if (length < i4) {
                    this.c = Arrays.copyOf(bArr2, i4 * 2);
                }
                System.arraycopy(bArr, i, this.c, this.f7672a, i3);
                this.f7672a += i3;
            }
        }

        public boolean a(int i, int i2) {
            if (this.e) {
                int i3 = this.f7672a - i2;
                this.f7672a = i3;
                if (this.b != 0 || i != 181) {
                    this.e = false;
                    return true;
                }
                this.b = i3;
            } else if (i == 179) {
                this.e = true;
            }
            byte[] bArr = d;
            a(bArr, 0, bArr.length);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.util.Pair<com.opos.exoplayer.core.Format, java.lang.Long> a(com.opos.exoplayer.core.c.f.i.a r20, java.lang.String r21) {
        /*
            r0 = r20
            byte[] r1 = r0.c
            int r2 = r0.f7672a
            byte[] r1 = java.util.Arrays.copyOf(r1, r2)
            r2 = 4
            r3 = r1[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r4 = 5
            r5 = r1[r4]
            r6 = r5 & 255(0xff, float:3.57E-43)
            r7 = 6
            r7 = r1[r7]
            r7 = r7 & 255(0xff, float:3.57E-43)
            int r3 = r3 << r2
            int r6 = r6 >> r2
            r13 = r3 | r6
            r3 = r5 & 15
            int r3 = r3 << 8
            r14 = r3 | r7
            r3 = 7
            r5 = r1[r3]
            r5 = r5 & 240(0xf0, float:3.36E-43)
            int r5 = r5 >> r2
            r6 = 2
            if (r5 == r6) goto L44
            r6 = 3
            if (r5 == r6) goto L3e
            if (r5 == r2) goto L36
            r2 = 1065353216(0x3f800000, float:1.0)
        L33:
            r18 = r2
            goto L4a
        L36:
            int r2 = r14 * 121
            float r2 = (float) r2
            int r5 = r13 * 100
        L3b:
            float r5 = (float) r5
            float r2 = r2 / r5
            goto L33
        L3e:
            int r2 = r14 * 16
            float r2 = (float) r2
            int r5 = r13 * 9
            goto L3b
        L44:
            int r2 = r14 * 4
            float r2 = (float) r2
            int r5 = r13 * 3
            goto L3b
        L4a:
            java.util.List r16 = java.util.Collections.singletonList(r1)
            r17 = -1
            r19 = 0
            java.lang.String r9 = "video/mpeg2"
            r10 = 0
            r11 = -1
            r12 = -1
            r15 = -1082130432(0xffffffffbf800000, float:-1.0)
            r8 = r21
            com.opos.exoplayer.core.Format r2 = com.opos.exoplayer.core.Format.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r3 = r1[r3]
            r3 = r3 & 15
            int r3 = r3 + (-1)
            if (r3 < 0) goto L8c
            double[] r5 = com.opos.exoplayer.core.c.f.i.f7671a
            int r6 = r5.length
            if (r3 >= r6) goto L8c
            r6 = r5[r3]
            int r0 = r0.b
            int r0 = r0 + 9
            r0 = r1[r0]
            r1 = r0 & 96
            int r1 = r1 >> r4
            r0 = r0 & 31
            if (r1 == r0) goto L84
            double r3 = (double) r1
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r8
            int r0 = r0 + 1
            double r0 = (double) r0
            double r3 = r3 / r0
            double r6 = r6 * r3
        L84:
            r0 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r0 = r0 / r6
            long r0 = (long) r0
            goto L8e
        L8c:
            r0 = 0
        L8e:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            android.util.Pair r0 = android.util.Pair.create(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.f.i.a(com.opos.exoplayer.core.c.f.i$a, java.lang.String):android.util.Pair");
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void b() {
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a() {
        com.opos.exoplayer.core.i.n.a(this.f);
        this.g.a();
        this.h = 0L;
        this.i = false;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(long j, boolean z) {
        this.j = j;
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        dVar.a();
        this.b = dVar.c();
        this.c = gVar.a(dVar.b(), 2);
    }

    @Override // com.opos.exoplayer.core.c.f.h
    public void a(com.opos.exoplayer.core.i.p pVar) {
        boolean z;
        boolean z2;
        int d = pVar.d();
        int c = pVar.c();
        byte[] bArr = pVar.f7840a;
        this.h += pVar.b();
        this.c.a(pVar, pVar.b());
        while (true) {
            int a2 = com.opos.exoplayer.core.i.n.a(bArr, d, c, this.f);
            if (a2 == c) {
                break;
            }
            int i = a2 + 3;
            int i2 = pVar.f7840a[i] & 255;
            if (!this.d) {
                int i3 = a2 - d;
                if (i3 > 0) {
                    this.g.a(bArr, d, a2);
                }
                if (this.g.a(i2, i3 < 0 ? -i3 : 0)) {
                    Pair<Format, Long> a3 = a(this.g, this.b);
                    this.c.a((Format) a3.first);
                    this.e = ((Long) a3.second).longValue();
                    this.d = true;
                }
            }
            if (i2 == 0 || i2 == 179) {
                int i4 = c - a2;
                if (this.i && this.n && this.d) {
                    this.c.a(this.l, this.m ? 1 : 0, ((int) (this.h - this.k)) - i4, i4, null);
                }
                boolean z3 = this.i;
                if (!z3 || this.n) {
                    this.k = this.h - i4;
                    long j = this.j;
                    if (j == -9223372036854775807L) {
                        j = z3 ? this.l + this.e : 0L;
                    }
                    this.l = j;
                    z = false;
                    this.m = false;
                    this.j = -9223372036854775807L;
                    z2 = true;
                    this.i = true;
                } else {
                    z = false;
                    z2 = true;
                }
                this.n = i2 == 0 ? z2 : z;
            } else if (i2 == 184) {
                this.m = true;
            }
            d = i;
        }
        if (this.d) {
            return;
        }
        this.g.a(bArr, d, c);
    }
}
