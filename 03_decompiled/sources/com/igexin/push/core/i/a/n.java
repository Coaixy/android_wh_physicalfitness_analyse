package com.igexin.push.core.i.a;

import android.graphics.Bitmap;
import com.igexin.push.core.i.a.d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class n implements d {
    private static final String f = "n";
    private static final int g = 4096;
    private static final int h = -1;
    private static final int i = -1;
    private static final int j = 4;
    private static final int k = 255;
    private static final int l = 0;
    private boolean A;
    private int B;
    private int C;
    private int D;
    private int E;
    private Boolean F;
    private Bitmap.Config G;
    private int[] m;
    private final int[] n;
    private final d.a o;
    private ByteBuffer p;
    private byte[] q;
    private j r;
    private short[] s;
    private byte[] t;
    private byte[] u;
    private byte[] v;
    private int[] w;
    private int x;
    private i y;
    private Bitmap z;

    private n(d.a aVar) {
        this.n = new int[256];
        this.G = Bitmap.Config.ARGB_8888;
        this.o = aVar;
        this.y = new i();
    }

    private j p() {
        if (this.r == null) {
            this.r = new j();
        }
        return this.r;
    }

    private int q() {
        return this.p.get() & 255;
    }

    private int r() {
        int q = q();
        if (q <= 0) {
            return q;
        }
        ByteBuffer byteBuffer = this.p;
        byteBuffer.get(this.q, 0, Math.min(q, byteBuffer.remaining()));
        return q;
    }

    private Bitmap s() {
        Boolean bool = this.F;
        Bitmap a2 = this.o.a(this.E, this.D, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.G, this.x);
        a2.setHasAlpha(true);
        return a2;
    }

    @Override // com.igexin.push.core.i.a.d
    public final int a() {
        return this.y.h;
    }

    @Override // com.igexin.push.core.i.a.d
    public final int b() {
        return this.y.i;
    }

    @Override // com.igexin.push.core.i.a.d
    public final ByteBuffer c() {
        return this.p;
    }

    @Override // com.igexin.push.core.i.a.d
    public final int d() {
        return this.B;
    }

    @Override // com.igexin.push.core.i.a.d
    public final void e() {
        this.x = (this.x + 1) % this.y.e;
    }

    @Override // com.igexin.push.core.i.a.d
    public final int f() {
        int i2;
        i iVar = this.y;
        int i3 = iVar.e;
        if (i3 <= 0 || (i2 = this.x) < 0) {
            return 0;
        }
        if (i2 < 0 || i2 >= i3) {
            return -1;
        }
        return iVar.g.get(i2).m;
    }

    @Override // com.igexin.push.core.i.a.d
    public final int g() {
        return this.y.e;
    }

    @Override // com.igexin.push.core.i.a.d
    public final int h() {
        return this.x;
    }

    @Override // com.igexin.push.core.i.a.d
    public final void i() {
        this.x = -1;
    }

    @Override // com.igexin.push.core.i.a.d
    @Deprecated
    public final int j() {
        int i2 = this.y.o;
        if (i2 == -1) {
            return 1;
        }
        return i2;
    }

    @Override // com.igexin.push.core.i.a.d
    public final int k() {
        return this.y.o;
    }

    @Override // com.igexin.push.core.i.a.d
    public final int l() {
        int i2 = this.y.o;
        if (i2 == -1) {
            return 1;
        }
        if (i2 == 0) {
            return 0;
        }
        return i2 + 1;
    }

    @Override // com.igexin.push.core.i.a.d
    public final int m() {
        return this.p.limit() + this.v.length + (this.w.length * 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x0033, B:13:0x003d, B:15:0x0044, B:16:0x004e, B:18:0x005f, B:19:0x006b, B:22:0x0074, B:24:0x0078, B:28:0x0091, B:30:0x0095, B:32:0x00a7, B:34:0x00ab, B:35:0x00af, B:38:0x0070, B:40:0x00b5, B:43:0x0010), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x0033, B:13:0x003d, B:15:0x0044, B:16:0x004e, B:18:0x005f, B:19:0x006b, B:22:0x0074, B:24:0x0078, B:28:0x0091, B:30:0x0095, B:32:0x00a7, B:34:0x00ab, B:35:0x00af, B:38:0x0070, B:40:0x00b5, B:43:0x0010), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078 A[Catch: all -> 0x000d, TRY_LEAVE, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x0033, B:13:0x003d, B:15:0x0044, B:16:0x004e, B:18:0x005f, B:19:0x006b, B:22:0x0074, B:24:0x0078, B:28:0x0091, B:30:0x0095, B:32:0x00a7, B:34:0x00ab, B:35:0x00af, B:38:0x0070, B:40:0x00b5, B:43:0x0010), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[Catch: all -> 0x000d, TRY_ENTER, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x0033, B:13:0x003d, B:15:0x0044, B:16:0x004e, B:18:0x005f, B:19:0x006b, B:22:0x0074, B:24:0x0078, B:28:0x0091, B:30:0x0095, B:32:0x00a7, B:34:0x00ab, B:35:0x00af, B:38:0x0070, B:40:0x00b5, B:43:0x0010), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x0033, B:13:0x003d, B:15:0x0044, B:16:0x004e, B:18:0x005f, B:19:0x006b, B:22:0x0074, B:24:0x0078, B:28:0x0091, B:30:0x0095, B:32:0x00a7, B:34:0x00ab, B:35:0x00af, B:38:0x0070, B:40:0x00b5, B:43:0x0010), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    @Override // com.igexin.push.core.i.a.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized android.graphics.Bitmap n() {
        /*
            r7 = this;
            monitor-enter(r7)
            com.igexin.push.core.i.a.i r0 = r7.y     // Catch: java.lang.Throwable -> Ld
            int r0 = r0.e     // Catch: java.lang.Throwable -> Ld
            r1 = 1
            if (r0 <= 0) goto L10
            int r0 = r7.x     // Catch: java.lang.Throwable -> Ld
            if (r0 >= 0) goto L33
            goto L10
        Ld:
            r0 = move-exception
            goto Lcc
        L10:
            java.lang.String r0 = com.igexin.push.core.i.a.n.f     // Catch: java.lang.Throwable -> Ld
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld
            java.lang.String r3 = "Unable to decode frame, frameCount="
            r2.<init>(r3)     // Catch: java.lang.Throwable -> Ld
            com.igexin.push.core.i.a.i r3 = r7.y     // Catch: java.lang.Throwable -> Ld
            int r3 = r3.e     // Catch: java.lang.Throwable -> Ld
            r2.append(r3)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r3 = ", framePointer="
            r2.append(r3)     // Catch: java.lang.Throwable -> Ld
            int r3 = r7.x     // Catch: java.lang.Throwable -> Ld
            r2.append(r3)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> Ld
            com.igexin.c.a.c.a.b(r0, r2)     // Catch: java.lang.Throwable -> Ld
            r7.B = r1     // Catch: java.lang.Throwable -> Ld
        L33:
            int r0 = r7.B     // Catch: java.lang.Throwable -> Ld
            r2 = 0
            if (r0 == r1) goto Lb5
            r3 = 2
            if (r0 != r3) goto L3d
            goto Lb5
        L3d:
            r0 = 0
            r7.B = r0     // Catch: java.lang.Throwable -> Ld
            byte[] r4 = r7.q     // Catch: java.lang.Throwable -> Ld
            if (r4 != 0) goto L4e
            com.igexin.push.core.i.a.d$a r4 = r7.o     // Catch: java.lang.Throwable -> Ld
            r5 = 255(0xff, float:3.57E-43)
            byte[] r4 = r4.a(r5)     // Catch: java.lang.Throwable -> Ld
            r7.q = r4     // Catch: java.lang.Throwable -> Ld
        L4e:
            com.igexin.push.core.i.a.i r4 = r7.y     // Catch: java.lang.Throwable -> Ld
            java.util.List<com.igexin.push.core.i.a.g> r4 = r4.g     // Catch: java.lang.Throwable -> Ld
            int r5 = r7.x     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Throwable -> Ld
            com.igexin.push.core.i.a.g r4 = (com.igexin.push.core.i.a.g) r4     // Catch: java.lang.Throwable -> Ld
            int r5 = r7.x     // Catch: java.lang.Throwable -> Ld
            int r5 = r5 - r1
            if (r5 < 0) goto L6a
            com.igexin.push.core.i.a.i r6 = r7.y     // Catch: java.lang.Throwable -> Ld
            java.util.List<com.igexin.push.core.i.a.g> r6 = r6.g     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r5 = r6.get(r5)     // Catch: java.lang.Throwable -> Ld
            com.igexin.push.core.i.a.g r5 = (com.igexin.push.core.i.a.g) r5     // Catch: java.lang.Throwable -> Ld
            goto L6b
        L6a:
            r5 = r2
        L6b:
            int[] r6 = r4.o     // Catch: java.lang.Throwable -> Ld
            if (r6 == 0) goto L70
            goto L74
        L70:
            com.igexin.push.core.i.a.i r6 = r7.y     // Catch: java.lang.Throwable -> Ld
            int[] r6 = r6.c     // Catch: java.lang.Throwable -> Ld
        L74:
            r7.m = r6     // Catch: java.lang.Throwable -> Ld
            if (r6 != 0) goto L91
            java.lang.String r0 = com.igexin.push.core.i.a.n.f     // Catch: java.lang.Throwable -> Ld
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld
            java.lang.String r4 = "No valid color table found for frame #"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> Ld
            int r4 = r7.x     // Catch: java.lang.Throwable -> Ld
            r3.append(r4)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Ld
            com.igexin.c.a.c.a.b(r0, r3)     // Catch: java.lang.Throwable -> Ld
            r7.B = r1     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r7)
            return r2
        L91:
            boolean r1 = r4.j     // Catch: java.lang.Throwable -> Ld
            if (r1 == 0) goto Laf
            int[] r1 = r7.n     // Catch: java.lang.Throwable -> Ld
            int r2 = r6.length     // Catch: java.lang.Throwable -> Ld
            java.lang.System.arraycopy(r6, r0, r1, r0, r2)     // Catch: java.lang.Throwable -> Ld
            int[] r1 = r7.n     // Catch: java.lang.Throwable -> Ld
            r7.m = r1     // Catch: java.lang.Throwable -> Ld
            int r2 = r4.l     // Catch: java.lang.Throwable -> Ld
            r1[r2] = r0     // Catch: java.lang.Throwable -> Ld
            int r0 = r4.k     // Catch: java.lang.Throwable -> Ld
            if (r0 != r3) goto Laf
            int r0 = r7.x     // Catch: java.lang.Throwable -> Ld
            if (r0 != 0) goto Laf
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Ld
            r7.F = r0     // Catch: java.lang.Throwable -> Ld
        Laf:
            android.graphics.Bitmap r0 = r7.a(r4, r5)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r7)
            return r0
        Lb5:
            java.lang.String r0 = com.igexin.push.core.i.a.n.f     // Catch: java.lang.Throwable -> Ld
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld
            java.lang.String r3 = "Unable to decode frame, status="
            r1.<init>(r3)     // Catch: java.lang.Throwable -> Ld
            int r3 = r7.B     // Catch: java.lang.Throwable -> Ld
            r1.append(r3)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Ld
            com.igexin.c.a.c.a.b(r0, r1)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r7)
            return r2
        Lcc:
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.i.a.n.n():android.graphics.Bitmap");
    }

    @Override // com.igexin.push.core.i.a.d
    public final void o() {
        this.y = null;
        Bitmap bitmap = this.z;
        if (bitmap != null) {
            this.o.a(bitmap);
        }
        this.z = null;
        this.p = null;
        this.F = null;
        this.o.a();
    }

    private n(d.a aVar, i iVar, ByteBuffer byteBuffer) {
        this(aVar, iVar, byteBuffer, 1);
    }

    private void b(g gVar) {
        Boolean bool;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        g gVar2 = gVar;
        int[] iArr = this.w;
        int i8 = gVar2.h;
        int i9 = this.C;
        int i10 = i8 / i9;
        int i11 = gVar2.f / i9;
        int i12 = gVar2.g / i9;
        int i13 = gVar2.e / i9;
        boolean z = this.x == 0;
        int i14 = this.E;
        int i15 = this.D;
        byte[] bArr = this.v;
        int[] iArr2 = this.m;
        Boolean bool2 = this.F;
        int i16 = 8;
        int i17 = 0;
        int i18 = 0;
        int i19 = 1;
        while (true) {
            bool = bool2;
            if (i18 >= i10) {
                break;
            }
            if (gVar2.i) {
                if (i17 >= i10) {
                    int i20 = i19 + 1;
                    i2 = i10;
                    if (i20 == 2) {
                        i17 = 4;
                        i19 = i20;
                    } else if (i20 != 3) {
                        i19 = i20;
                        if (i20 == 4) {
                            i17 = 1;
                            i16 = 2;
                        }
                    } else {
                        i16 = 4;
                        i19 = i20;
                        i17 = 2;
                    }
                } else {
                    i2 = i10;
                }
                i3 = i17 + i16;
            } else {
                i2 = i10;
                i3 = i17;
                i17 = i18;
            }
            int i21 = i17 + i11;
            boolean z2 = i9 == 1;
            if (i21 < i15) {
                int i22 = i21 * i14;
                int i23 = i22 + i13;
                int i24 = i23 + i12;
                int i25 = i22 + i14;
                if (i25 < i24) {
                    i24 = i25;
                }
                i4 = i3;
                int i26 = i18 * i9 * gVar2.g;
                if (z2) {
                    int i27 = i23;
                    while (true) {
                        i5 = i11;
                        if (i27 >= i24) {
                            break;
                        }
                        int i28 = iArr2[bArr[i26] & 255];
                        if (i28 != 0) {
                            iArr[i27] = i28;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i26 += i9;
                        i27++;
                        i11 = i5;
                    }
                } else {
                    i5 = i11;
                    int i29 = ((i24 - i23) * i9) + i26;
                    int i30 = i23;
                    while (true) {
                        i6 = i12;
                        if (i30 >= i24) {
                            break;
                        }
                        int i31 = gVar2.g;
                        int i32 = i13;
                        int i33 = i26;
                        int i34 = 0;
                        int i35 = 0;
                        int i36 = 0;
                        int i37 = 0;
                        int i38 = 0;
                        while (true) {
                            if (i33 >= this.C + i26) {
                                i7 = i14;
                                break;
                            }
                            byte[] bArr2 = this.v;
                            i7 = i14;
                            if (i33 >= bArr2.length || i33 >= i29) {
                                break;
                            }
                            int i39 = this.m[bArr2[i33] & 255];
                            if (i39 != 0) {
                                i34 += (i39 >> 24) & 255;
                                i35 += (i39 >> 16) & 255;
                                i36 += (i39 >> 8) & 255;
                                i37 += i39 & 255;
                                i38++;
                            }
                            i33++;
                            i14 = i7;
                        }
                        int i40 = i31 + i26;
                        for (int i41 = i40; i41 < this.C + i40; i41++) {
                            byte[] bArr3 = this.v;
                            if (i41 >= bArr3.length || i41 >= i29) {
                                break;
                            }
                            int i42 = this.m[bArr3[i41] & 255];
                            if (i42 != 0) {
                                i34 += (i42 >> 24) & 255;
                                i35 += (i42 >> 16) & 255;
                                i36 += (i42 >> 8) & 255;
                                i37 += i42 & 255;
                                i38++;
                            }
                        }
                        int i43 = i38 == 0 ? 0 : ((i34 / i38) << 24) | ((i35 / i38) << 16) | ((i36 / i38) << 8) | (i37 / i38);
                        if (i43 != 0) {
                            iArr[i30] = i43;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i26 += i9;
                        i30++;
                        gVar2 = gVar;
                        i12 = i6;
                        i13 = i32;
                        i14 = i7;
                    }
                    bool2 = bool;
                    i18++;
                    gVar2 = gVar;
                    i11 = i5;
                    i10 = i2;
                    i12 = i6;
                    i17 = i4;
                    i13 = i13;
                    i14 = i14;
                }
            } else {
                i4 = i3;
                i5 = i11;
            }
            i6 = i12;
            bool2 = bool;
            i18++;
            gVar2 = gVar;
            i11 = i5;
            i10 = i2;
            i12 = i6;
            i17 = i4;
            i13 = i13;
            i14 = i14;
        }
        if (this.F == null) {
            this.F = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [short] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    private void c(g gVar) {
        int i2;
        int i3;
        byte b;
        int i4;
        int i5;
        int i6;
        short s;
        n nVar = this;
        if (gVar != null) {
            nVar.p.position(gVar.n);
        }
        if (gVar == null) {
            i iVar = nVar.y;
            i2 = iVar.h;
            i3 = iVar.i;
        } else {
            i2 = gVar.g;
            i3 = gVar.h;
        }
        int i7 = i2 * i3;
        byte[] bArr = nVar.v;
        if (bArr == null || bArr.length < i7) {
            nVar.v = nVar.o.a(i7);
        }
        byte[] bArr2 = nVar.v;
        if (nVar.s == null) {
            nVar.s = new short[4096];
        }
        short[] sArr = nVar.s;
        if (nVar.t == null) {
            nVar.t = new byte[4096];
        }
        byte[] bArr3 = nVar.t;
        if (nVar.u == null) {
            nVar.u = new byte[4097];
        }
        byte[] bArr4 = nVar.u;
        int q = q();
        int i8 = 1 << q;
        int i9 = i8 + 1;
        int i10 = i8 + 2;
        int i11 = q + 1;
        int i12 = (1 << i11) - 1;
        byte b2 = 0;
        for (int i13 = 0; i13 < i8; i13++) {
            sArr[i13] = 0;
            bArr3[i13] = (byte) i13;
        }
        byte[] bArr5 = nVar.q;
        int i14 = i11;
        int i15 = i10;
        int i16 = i12;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = -1;
        while (true) {
            if (i17 >= i7) {
                b = b2;
                i4 = i22;
                break;
            }
            if (i18 == 0) {
                int q2 = q();
                if (q2 <= 0) {
                    i5 = i17;
                    i6 = i11;
                } else {
                    ByteBuffer byteBuffer = nVar.p;
                    i5 = i17;
                    i6 = i11;
                    byteBuffer.get(nVar.q, 0, Math.min(q2, byteBuffer.remaining()));
                }
                if (q2 <= 0) {
                    nVar.B = 3;
                    i4 = i22;
                    b = 0;
                    break;
                }
                i18 = q2;
                i19 = 0;
            } else {
                i5 = i17;
                i6 = i11;
            }
            i21 += (bArr5[i19] & 255) << i20;
            i19++;
            i18--;
            int i26 = i20 + 8;
            int i27 = i15;
            int i28 = i14;
            int i29 = i25;
            int i30 = i23;
            while (i26 >= i28) {
                int i31 = i21 & i16;
                i21 >>= i28;
                i26 -= i28;
                if (i31 == i8) {
                    i27 = i10;
                    i16 = i12;
                    i28 = i6;
                    i29 = -1;
                } else if (i31 != i9) {
                    if (i29 == -1) {
                        bArr2[i22] = bArr3[i31];
                        i22++;
                        i5++;
                        i29 = i31;
                        i30 = i29;
                    } else {
                        if (i31 >= i27) {
                            bArr4[i24] = (byte) i30;
                            i24++;
                            s = i29;
                        } else {
                            s = i31;
                        }
                        while (s >= i8) {
                            bArr4[i24] = bArr3[s];
                            i24++;
                            s = sArr[s];
                        }
                        int i32 = bArr3[s] & 255;
                        byte b3 = (byte) i32;
                        bArr2[i22] = b3;
                        while (true) {
                            i22++;
                            i5++;
                            if (i24 <= 0) {
                                break;
                            }
                            i24--;
                            bArr2[i22] = bArr4[i24];
                        }
                        if (i27 < 4096) {
                            sArr[i27] = (short) i29;
                            bArr3[i27] = b3;
                            i27++;
                            if ((i27 & i16) == 0 && i27 < 4096) {
                                i28++;
                                i16 += i27;
                            }
                        }
                        i29 = i31;
                        i30 = i32;
                    }
                }
            }
            nVar = this;
            i25 = i29;
            i20 = i26;
            i15 = i27;
            i14 = i28;
            i17 = i5;
            i11 = i6;
            i23 = i30;
            b2 = 0;
        }
        Arrays.fill(bArr2, i4, i7, b);
    }

    @Override // com.igexin.push.core.i.a.d
    public final int a(int i2) {
        if (i2 >= 0) {
            i iVar = this.y;
            if (i2 < iVar.e) {
                return iVar.g.get(i2).m;
            }
        }
        return -1;
    }

    public n(d.a aVar, i iVar, ByteBuffer byteBuffer, int i2) {
        this(aVar);
        a(iVar, byteBuffer, i2);
    }

    private int a(int i2, int i3, int i4) {
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = i2; i10 < this.C + i2; i10++) {
            byte[] bArr = this.v;
            if (i10 >= bArr.length || i10 >= i3) {
                break;
            }
            int i11 = this.m[bArr[i10] & 255];
            if (i11 != 0) {
                i5 += (i11 >> 24) & 255;
                i6 += (i11 >> 16) & 255;
                i7 += (i11 >> 8) & 255;
                i8 += i11 & 255;
                i9++;
            }
        }
        int i12 = i2 + i4;
        for (int i13 = i12; i13 < this.C + i12; i13++) {
            byte[] bArr2 = this.v;
            if (i13 >= bArr2.length || i13 >= i3) {
                break;
            }
            int i14 = this.m[bArr2[i13] & 255];
            if (i14 != 0) {
                i5 += (i14 >> 24) & 255;
                i6 += (i14 >> 16) & 255;
                i7 += (i14 >> 8) & 255;
                i8 += i14 & 255;
                i9++;
            }
        }
        if (i9 == 0) {
            return 0;
        }
        return ((i5 / i9) << 24) | ((i6 / i9) << 16) | ((i7 / i9) << 8) | (i8 / i9);
    }

    @Override // com.igexin.push.core.i.a.d
    public final int a(InputStream inputStream, int i2) {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2 > 0 ? i2 + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = inputStream.read(bArr, 0, 16384);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byteArrayOutputStream.flush();
                a(byteArrayOutputStream.toByteArray());
            } catch (IOException unused) {
            }
        } else {
            this.B = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused2) {
            }
        }
        return this.B;
    }

    @Override // com.igexin.push.core.i.a.d
    public final synchronized int a(byte[] bArr) {
        try {
            if (this.r == null) {
                this.r = new j();
            }
            j jVar = this.r;
            if (bArr != null) {
                jVar.a(ByteBuffer.wrap(bArr));
            } else {
                jVar.c = null;
                jVar.d.d = 2;
            }
            i b = jVar.b();
            this.y = b;
            if (bArr != null) {
                a(b, bArr);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0041, code lost:
    
        if (r3.l == r34.l) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v32, types: [short] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Bitmap a(com.igexin.push.core.i.a.g r34, com.igexin.push.core.i.a.g r35) {
        /*
            Method dump skipped, instructions count: 1065
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.igexin.push.core.i.a.n.a(com.igexin.push.core.i.a.g, com.igexin.push.core.i.a.g):android.graphics.Bitmap");
    }

    @Override // com.igexin.push.core.i.a.d
    public final void a(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.G = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    private void a(g gVar) {
        g gVar2 = gVar;
        int[] iArr = this.w;
        int i2 = gVar2.h;
        int i3 = gVar2.f;
        int i4 = gVar2.g;
        int i5 = gVar2.e;
        boolean z = this.x == 0;
        int i6 = this.E;
        byte[] bArr = this.v;
        int[] iArr2 = this.m;
        int i7 = 0;
        byte b = -1;
        while (i7 < i2) {
            int i8 = (i7 + i3) * i6;
            int i9 = i8 + i5;
            int i10 = i9 + i4;
            int i11 = i8 + i6;
            if (i11 < i10) {
                i10 = i11;
            }
            int i12 = gVar2.g * i7;
            int i13 = i9;
            while (i13 < i10) {
                byte b2 = bArr[i12];
                int i14 = i2;
                int i15 = b2 & 255;
                if (i15 != b) {
                    int i16 = iArr2[i15];
                    if (i16 != 0) {
                        iArr[i13] = i16;
                    } else {
                        b = b2;
                    }
                }
                i12++;
                i13++;
                i2 = i14;
            }
            i7++;
            gVar2 = gVar;
        }
        Boolean bool = this.F;
        this.F = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.F == null && z && b != -1));
    }

    @Override // com.igexin.push.core.i.a.d
    public final synchronized void a(i iVar, ByteBuffer byteBuffer) {
        a(iVar, byteBuffer, 1);
    }

    @Override // com.igexin.push.core.i.a.d
    public final synchronized void a(i iVar, ByteBuffer byteBuffer, int i2) {
        try {
            if (i2 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: ".concat(String.valueOf(i2)));
            }
            int highestOneBit = Integer.highestOneBit(i2);
            this.B = 0;
            this.y = iVar;
            this.x = -1;
            ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.p = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            this.p.order(ByteOrder.LITTLE_ENDIAN);
            this.A = false;
            Iterator<g> it = iVar.g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().k == 3) {
                    this.A = true;
                    break;
                }
            }
            this.C = highestOneBit;
            int i3 = iVar.h;
            this.E = i3 / highestOneBit;
            int i4 = iVar.i;
            this.D = i4 / highestOneBit;
            this.v = this.o.a(i3 * i4);
            this.w = this.o.b(this.E * this.D);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.igexin.push.core.i.a.d
    public final synchronized void a(i iVar, byte[] bArr) {
        a(iVar, ByteBuffer.wrap(bArr));
    }
}
