package com.huawei.hms.ads;

import android.graphics.Bitmap;
import java.io.Closeable;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class dx {
    private static final int B = 1;
    private static final int C = 2;
    private static final int D = 33;
    private static final int F = 44;
    private static final int I = 4096;
    private static final int L = 249;
    private static final int S = 3;
    private static final int Z = 0;

    /* renamed from: a, reason: collision with root package name */
    private static final long f5338a = 62914560;
    private static final String b = "dx";
    public int Code;
    private int[] E;
    private int G;
    private Bitmap J;
    private int[] K;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int T;
    private int U;
    public int V;
    private int W;
    private final int c;
    private InputStream d;
    private boolean j;
    private boolean k;
    private boolean l;
    private short[] m;
    private byte[] n;
    private byte[] p;
    private byte[] q;
    private int r;
    private int v;
    private int w;
    private int x;
    private int y;
    private final Object e = new Object();
    private final Object f = new Object();
    private boolean g = false;
    private boolean h = false;
    private boolean i = false;
    private byte[] o = new byte[512];
    private int s = 100;
    private int t = 0;
    private int u = 0;
    private int[] z = null;
    private int[] A = null;
    private int H = 0;
    private int M = 0;
    private int X = 0;
    private int[] Y = null;

    public dx(InputStream inputStream, int i) {
        this.d = inputStream;
        this.c = i;
        Z();
    }

    private void B() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < 6; i++) {
            stringBuffer.append((char) C());
        }
        if (!stringBuffer.toString().startsWith("GIF")) {
            this.u = 1;
            return;
        }
        S();
        if (!this.j || D()) {
            return;
        }
        int[] Code = Code(this.v);
        this.z = Code;
        this.y = Code[this.x];
    }

    private int C() {
        try {
            return this.d.read();
        } catch (Exception unused) {
            this.u = 1;
            return 0;
        }
    }

    private Bitmap Code(int[] iArr, int i, int i2, Bitmap bitmap) {
        if (bitmap == null) {
            Bitmap.Config config = com.huawei.openalliance.ad.utils.z.V() > f5338a ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
            if (fh.Code()) {
                fh.Code(b, "create image with config %s", config);
            }
            bitmap = Bitmap.createBitmap(i, i2, config);
        }
        bitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
        return bitmap;
    }

    private boolean D() {
        return this.u != 0;
    }

    private int F() {
        return C() | (C() << 8);
    }

    private dz L() {
        int a2;
        dz dzVar = null;
        try {
            a2 = a();
        } catch (Exception | StackOverflowError unused) {
            this.u = 1;
            fh.I(b, "read image error");
        } catch (OutOfMemoryError unused2) {
            this.u = 1;
            fh.I(b, "run out of memory");
            f();
        }
        if (D()) {
            return null;
        }
        b();
        d();
        if (D()) {
            return null;
        }
        e();
        if (D()) {
            return null;
        }
        Bitmap bitmap = this.J;
        if (bitmap != null) {
            int i = this.M + 1;
            this.M = i;
            dzVar = new dz(i, bitmap, this.s);
        }
        if (this.i) {
            this.E[this.G] = a2;
        }
        g();
        return dzVar;
    }

    private void S() {
        this.Code = F();
        this.V = F();
        this.j = (C() & 128) != 0;
        this.v = (int) Math.pow(2.0d, (r0 & 7) + 1);
        this.x = C();
        C();
    }

    private void Z() {
        if (this.d == null) {
            Code(true);
            return;
        }
        B();
        if (D()) {
            Code(true);
            V();
        }
    }

    private int a() {
        int[] iArr;
        this.N = F();
        this.O = F();
        this.P = F();
        this.Q = F();
        int C2 = C();
        int i = 0;
        this.k = (C2 & 128) != 0;
        this.l = (C2 & 64) != 0;
        int pow = (int) Math.pow(2.0d, (C2 & 7) + 1);
        this.w = pow;
        if (this.k) {
            int[] Code = Code(pow);
            this.A = Code;
            this.E = Code;
        } else {
            this.E = this.z;
            if (this.x == this.G) {
                this.y = 0;
            }
        }
        if (this.i && (iArr = this.E) != null && iArr.length > 0) {
            int length = iArr.length;
            int i2 = this.G;
            if (length > i2) {
                int i3 = iArr[i2];
                iArr[i2] = 0;
                i = i3;
            }
        }
        if (this.E == null) {
            this.u = 1;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [short] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    private void b() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        short s;
        int i7 = this.P * this.Q;
        V(i7);
        int C2 = C();
        int i8 = 1 << C2;
        int i9 = i8 + 1;
        int i10 = i8 + 2;
        int i11 = C2 + 1;
        int i12 = (1 << i11) - 1;
        for (int i13 = 0; i13 < i8; i13++) {
            this.m[i13] = 0;
            this.n[i13] = (byte) i13;
        }
        int i14 = i11;
        int i15 = i12;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = -1;
        int i25 = i10;
        while (i16 < i7) {
            if (i17 != 0) {
                i = i9;
                i2 = i22;
                i3 = i8;
                int i26 = i24;
                i4 = i11;
                i5 = i26;
            } else if (i18 >= i14) {
                int i27 = i19 & i15;
                i19 >>= i14;
                i18 -= i14;
                if (i27 > i25 || i27 == i9) {
                    break;
                }
                if (i27 == i8) {
                    i14 = i11;
                    i25 = i10;
                    i15 = i12;
                    i24 = -1;
                } else {
                    int i28 = i24;
                    i4 = i11;
                    if (i28 == -1) {
                        this.p[i17] = this.n[i27 == true ? 1 : 0];
                        i22 = i27 == true ? 1 : 0;
                        i17++;
                        i11 = i4;
                        i9 = i9;
                        i24 = i22;
                    } else {
                        i = i9;
                        if (i27 == i25) {
                            byte[] bArr = this.p;
                            i6 = i27 == true ? 1 : 0;
                            bArr[i17] = (byte) i22;
                            s = i28;
                            i17++;
                        } else {
                            i6 = i27 == true ? 1 : 0;
                            s = i27;
                        }
                        while (s > i8) {
                            this.p[i17] = this.n[s];
                            s = this.m[s];
                            i17++;
                            i8 = i8;
                        }
                        i3 = i8;
                        byte[] bArr2 = this.n;
                        i2 = bArr2[s] & 255;
                        if (i25 >= 4096) {
                            break;
                        }
                        int i29 = i17 + 1;
                        byte b2 = (byte) i2;
                        this.p[i17] = b2;
                        this.m[i25] = (short) i28;
                        bArr2[i25] = b2;
                        i25++;
                        if ((i25 & i15) == 0 && i25 < 4096) {
                            i14++;
                            i15 += i25;
                        }
                        i5 = i6;
                        i17 = i29;
                    }
                }
            } else {
                if (i20 == 0) {
                    i20 = h();
                    if (i20 <= 0) {
                        break;
                    } else {
                        i21 = 0;
                    }
                }
                i19 += (this.o[i21] & 255) << i18;
                i18 += 8;
                i21++;
                i20--;
            }
            i17--;
            this.q[i23] = this.p[i17];
            i16++;
            i23++;
            i8 = i3;
            i9 = i;
            i22 = i2;
            int i30 = i4;
            i24 = i5;
            i11 = i30;
        }
        for (int i31 = i23; i31 < i7; i31++) {
            this.q[i31] = 0;
        }
    }

    private void c() {
        C();
        int C2 = C();
        int i = (C2 & 28) >> 2;
        this.t = i;
        if (i == 0) {
            this.t = 1;
        }
        this.i = (C2 & 1) != 0;
        int F2 = F() * 10;
        this.s = F2;
        int i2 = this.c;
        if (i2 > F2) {
            this.s = i2;
        }
        this.G = C();
        C();
    }

    private void d() {
        do {
            h();
            if (this.X <= 0) {
                return;
            }
        } while (!D());
    }

    private void e() {
        int i;
        try {
            i();
            int i2 = 0;
            int i3 = 1;
            int i4 = 8;
            int i5 = 0;
            while (true) {
                int i6 = this.Q;
                if (i2 >= i6) {
                    this.J = Code(this.Y, this.Code, this.V, this.J);
                    return;
                }
                if (this.l) {
                    if (i5 >= i6) {
                        i3++;
                        if (i3 == 2) {
                            i5 = 4;
                        } else if (i3 == 3) {
                            i4 = 4;
                            i5 = 2;
                        } else if (i3 == 4) {
                            i5 = 1;
                            i4 = 2;
                        }
                    }
                    i = i5 + i4;
                } else {
                    i = i5;
                    i5 = i2;
                }
                int i7 = i5 + this.O;
                if (i7 < this.V) {
                    int i8 = this.Code;
                    int i9 = i7 * i8;
                    int i10 = this.N + i9;
                    int i11 = this.P;
                    int i12 = i10 + i11;
                    if (i9 + i8 < i12) {
                        i12 = i9 + i8;
                    }
                    int i13 = i11 * i2;
                    while (i10 < i12) {
                        int i14 = i13 + 1;
                        int i15 = this.E[this.q[i13] & 255];
                        if (i15 != 0) {
                            this.Y[i10] = i15;
                        }
                        i10++;
                        i13 = i14;
                    }
                }
                i2++;
                i5 = i;
            }
        } catch (Exception | StackOverflowError unused) {
            this.u = 1;
            fh.I(b, "set pixel error");
        }
    }

    private void f() {
        this.u = 3;
    }

    private void g() {
        this.H = this.t;
        this.R = this.N;
        this.T = this.O;
        this.U = this.P;
        this.W = this.Q;
        this.r = this.y;
        this.K = this.Y;
        this.i = false;
        this.t = 0;
        this.A = null;
        this.s = this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int h() {
        /*
            r4 = this;
            int r0 = r4.C()
            r4.X = r0
            r1 = 0
            if (r0 <= 0) goto L30
        L9:
            int r0 = r4.X     // Catch: java.lang.Exception -> L1c java.io.IOException -> L24
            if (r1 >= r0) goto L29
            java.io.InputStream r2 = r4.d     // Catch: java.lang.Exception -> L1c java.io.IOException -> L24
            byte[] r3 = r4.o     // Catch: java.lang.Exception -> L1c java.io.IOException -> L24
            int r0 = r0 - r1
            int r0 = r2.read(r3, r1, r0)     // Catch: java.lang.Exception -> L1c java.io.IOException -> L24
            r2 = -1
            if (r0 != r2) goto L1a
            goto L29
        L1a:
            int r1 = r1 + r0
            goto L9
        L1c:
            java.lang.String r0 = com.huawei.hms.ads.dx.b
            java.lang.String r2 = "read block fail"
        L20:
            com.huawei.hms.ads.fh.I(r0, r2)
            goto L29
        L24:
            java.lang.String r0 = com.huawei.hms.ads.dx.b
            java.lang.String r2 = "read block IOException"
            goto L20
        L29:
            int r0 = r4.X
            if (r1 >= r0) goto L30
            r0 = 1
            r4.u = r0
        L30:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.dx.h():int");
    }

    private void i() {
        if (this.Y == null) {
            this.Y = new int[this.Code * this.V];
        }
        int i = this.H;
        if (i > 0) {
            if (3 == i) {
                this.K = null;
            }
            int[] iArr = this.K;
            if (iArr != null) {
                this.Y = iArr;
                if (2 == i) {
                    int i2 = !this.i ? this.r : 0;
                    for (int i3 = 0; i3 < this.W; i3++) {
                        int i4 = ((this.T + i3) * this.Code) + this.R;
                        int i5 = this.U + i4;
                        while (i4 < i5) {
                            this.Y[i4] = i2;
                            i4++;
                        }
                    }
                }
            }
        }
    }

    private boolean j() {
        boolean z;
        synchronized (this.f) {
            z = this.h;
        }
        return z;
    }

    public boolean I() {
        boolean z;
        synchronized (this.e) {
            z = this.g;
        }
        return z;
    }

    public void V() {
        synchronized (this.e) {
            try {
                if (!this.g) {
                    this.g = true;
                    com.huawei.openalliance.ad.utils.bb.Code((Closeable) this.d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void V(int i) {
        byte[] bArr = this.q;
        if (bArr == null || bArr.length < i) {
            this.q = new byte[i];
        }
        if (this.m == null) {
            this.m = new short[4096];
        }
        if (this.n == null) {
            this.n = new byte[4096];
        }
        if (this.p == null) {
            this.p = new byte[4097];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0050, code lost:
    
        if (j() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0052, code lost:
    
        V();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0055, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.huawei.hms.ads.dz Code() {
        /*
            r4 = this;
            boolean r0 = r4.I()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lc
            r4.Code(r2)
            return r1
        Lc:
            boolean r0 = r4.j()
            if (r0 != 0) goto L4c
            boolean r0 = r4.D()
            if (r0 == 0) goto L1c
            r4.Code(r2)
            goto L4c
        L1c:
            int r0 = r4.C()
            if (r0 == 0) goto Lc
            r3 = 33
            if (r0 == r3) goto L3c
            r3 = 44
            if (r0 == r3) goto L35
            r3 = 59
            if (r0 == r3) goto L31
            r4.u = r2
            goto Lc
        L31:
            r4.Code(r2)
            goto Lc
        L35:
            com.huawei.hms.ads.dz r0 = r4.L()
            if (r0 == 0) goto Lc
            return r0
        L3c:
            int r0 = r4.C()
            r3 = 249(0xf9, float:3.49E-43)
            if (r3 != r0) goto L48
            r4.c()
            goto Lc
        L48:
            r4.d()
            goto Lc
        L4c:
            boolean r0 = r4.j()
            if (r0 == 0) goto L55
            r4.V()
        L55:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.ads.dx.Code():com.huawei.hms.ads.dz");
    }

    private void Code(boolean z) {
        synchronized (this.f) {
            this.h = z;
        }
    }

    private int[] Code(int i) {
        int i2;
        int[] iArr = new int[256];
        int i3 = i * 3;
        byte[] bArr = new byte[i3];
        try {
            i2 = this.d.read(bArr);
        } catch (Exception unused) {
            fh.I(b, "read color table fail");
            i2 = 0;
        }
        if (i2 < i3) {
            this.u = 1;
        } else {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = bArr[i4] & 255;
                int i7 = i4 + 2;
                int i8 = bArr[i4 + 1] & 255;
                i4 += 3;
                iArr[i5] = (i8 << 8) | (i6 << 16) | (-16777216) | (bArr[i7] & 255);
            }
        }
        return iArr;
    }
}
