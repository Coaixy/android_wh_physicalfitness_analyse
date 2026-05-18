package com.tianmu.e.q;

import android.graphics.Bitmap;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.e.q.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements a {
    private static final String u = "e";

    /* renamed from: a, reason: collision with root package name */
    @ColorInt
    private int[] f10868a;

    @ColorInt
    private final int[] b;
    private final a.InterfaceC1106a c;
    private ByteBuffer d;
    private byte[] e;
    private short[] f;
    private byte[] g;
    private byte[] h;
    private byte[] i;

    @ColorInt
    private int[] j;
    private int k;
    private c l;
    private Bitmap m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private int r;

    @Nullable
    private Boolean s;

    @NonNull
    private Bitmap.Config t;

    public e(@NonNull a.InterfaceC1106a interfaceC1106a) {
        this.b = new int[256];
        this.t = Bitmap.Config.ARGB_8888;
        this.c = interfaceC1106a;
        this.l = new c();
    }

    private Bitmap i() {
        Boolean bool = this.s;
        Bitmap a2 = this.c.a(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        a2.setHasAlpha(true);
        return a2;
    }

    private int j() {
        int k = k();
        if (k > 0) {
            ByteBuffer byteBuffer = this.d;
            byteBuffer.get(this.e, 0, Math.min(k, byteBuffer.remaining()));
        }
        return k;
    }

    private int k() {
        return this.d.get() & 255;
    }

    public int a(int i) {
        if (i >= 0) {
            c cVar = this.l;
            if (i < cVar.c) {
                return cVar.e.get(i).i;
            }
        }
        return -1;
    }

    @Override // com.tianmu.e.q.a
    public int b() {
        return this.k;
    }

    @Override // com.tianmu.e.q.a
    public int c() {
        return this.l.c;
    }

    @Override // com.tianmu.e.q.a
    public void clear() {
        this.l = null;
        byte[] bArr = this.i;
        if (bArr != null) {
            this.c.a(bArr);
        }
        int[] iArr = this.j;
        if (iArr != null) {
            this.c.a(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.c.a(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] bArr2 = this.e;
        if (bArr2 != null) {
            this.c.a(bArr2);
        }
    }

    @Override // com.tianmu.e.q.a
    public int d() {
        return this.d.limit() + this.i.length + (this.j.length * 4);
    }

    @Override // com.tianmu.e.q.a
    public int e() {
        int i;
        if (this.l.c <= 0 || (i = this.k) < 0) {
            return 0;
        }
        return a(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0036, B:13:0x0040, B:15:0x0047, B:16:0x0051, B:18:0x0062, B:19:0x006e, B:22:0x0077, B:24:0x007b, B:26:0x0083, B:27:0x0092, B:31:0x0095, B:33:0x0099, B:35:0x00ab, B:37:0x00af, B:38:0x00b3, B:39:0x0073, B:41:0x00b8, B:43:0x00c0, B:44:0x0011, B:46:0x0019, B:47:0x0034), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0036, B:13:0x0040, B:15:0x0047, B:16:0x0051, B:18:0x0062, B:19:0x006e, B:22:0x0077, B:24:0x007b, B:26:0x0083, B:27:0x0092, B:31:0x0095, B:33:0x0099, B:35:0x00ab, B:37:0x00af, B:38:0x00b3, B:39:0x0073, B:41:0x00b8, B:43:0x00c0, B:44:0x0011, B:46:0x0019, B:47:0x0034), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0036, B:13:0x0040, B:15:0x0047, B:16:0x0051, B:18:0x0062, B:19:0x006e, B:22:0x0077, B:24:0x007b, B:26:0x0083, B:27:0x0092, B:31:0x0095, B:33:0x0099, B:35:0x00ab, B:37:0x00af, B:38:0x00b3, B:39:0x0073, B:41:0x00b8, B:43:0x00c0, B:44:0x0011, B:46:0x0019, B:47:0x0034), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0036, B:13:0x0040, B:15:0x0047, B:16:0x0051, B:18:0x0062, B:19:0x006e, B:22:0x0077, B:24:0x007b, B:26:0x0083, B:27:0x0092, B:31:0x0095, B:33:0x0099, B:35:0x00ab, B:37:0x00af, B:38:0x00b3, B:39:0x0073, B:41:0x00b8, B:43:0x00c0, B:44:0x0011, B:46:0x0019, B:47:0x0034), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0036, B:13:0x0040, B:15:0x0047, B:16:0x0051, B:18:0x0062, B:19:0x006e, B:22:0x0077, B:24:0x007b, B:26:0x0083, B:27:0x0092, B:31:0x0095, B:33:0x0099, B:35:0x00ab, B:37:0x00af, B:38:0x00b3, B:39:0x0073, B:41:0x00b8, B:43:0x00c0, B:44:0x0011, B:46:0x0019, B:47:0x0034), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0 A[Catch: all -> 0x000e, TRY_LEAVE, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0036, B:13:0x0040, B:15:0x0047, B:16:0x0051, B:18:0x0062, B:19:0x006e, B:22:0x0077, B:24:0x007b, B:26:0x0083, B:27:0x0092, B:31:0x0095, B:33:0x0099, B:35:0x00ab, B:37:0x00af, B:38:0x00b3, B:39:0x0073, B:41:0x00b8, B:43:0x00c0, B:44:0x0011, B:46:0x0019, B:47:0x0034), top: B:2:0x0001 }] */
    @Override // com.tianmu.e.q.a
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Bitmap f() {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.e.q.e.f():android.graphics.Bitmap");
    }

    @Override // com.tianmu.e.q.a
    public void g() {
        this.k = (this.k + 1) % this.l.c;
    }

    @Override // com.tianmu.e.q.a
    public void h() {
        this.k = -1;
    }

    public e(@NonNull a.InterfaceC1106a interfaceC1106a, c cVar, ByteBuffer byteBuffer, int i) {
        this(interfaceC1106a);
        a(cVar, byteBuffer, i);
    }

    @ColorInt
    private int a(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.p + i; i9++) {
            byte[] bArr = this.i;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f10868a[bArr[i9] & 255];
            if (i10 != 0) {
                i8 += (i10 >> 24) & 255;
                i7 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i5 += i10 & 255;
                i4++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.p + i11; i12++) {
            byte[] bArr2 = this.i;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f10868a[bArr2[i12] & 255];
            if (i13 != 0) {
                i8 += (i13 >> 24) & 255;
                i7 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i5 += i13 & 255;
                i4++;
            }
        }
        if (i4 == 0) {
            return 0;
        }
        return ((i8 / i4) << 24) | ((i7 / i4) << 16) | ((i6 / i4) << 8) | (i5 / i4);
    }

    private void b(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.j;
        int i = bVar2.d;
        int i2 = bVar2.b;
        int i3 = bVar2.c;
        int i4 = bVar2.f10865a;
        boolean z = this.k == 0;
        int i5 = this.r;
        byte[] bArr = this.i;
        int[] iArr2 = this.f10868a;
        int i6 = 0;
        byte b = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = bVar2.c * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b2 = bArr[i11];
                int i13 = i;
                int i14 = b2 & 255;
                if (i14 != b) {
                    int i15 = iArr2[i14];
                    if (i15 != 0) {
                        iArr[i12] = i15;
                    } else {
                        b = b2;
                    }
                }
                i12++;
                i11++;
                i = i13;
            }
            i6++;
            bVar2 = bVar;
        }
        Boolean bool = this.s;
        this.s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.s == null && z && b != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24, types: [short] */
    /* JADX WARN: Type inference failed for: r12v25 */
    private void c(b bVar) {
        int i;
        byte b;
        int i2;
        int i3;
        short s;
        int i4;
        int i5;
        int i6;
        e eVar = this;
        if (bVar != null) {
            eVar.d.position(bVar.j);
        }
        if (bVar == null) {
            c cVar = eVar.l;
            i = cVar.g * cVar.f;
        } else {
            i = bVar.d * bVar.c;
        }
        byte[] bArr = eVar.i;
        if (bArr == null || bArr.length < i) {
            eVar.i = eVar.c.a(i);
        }
        byte[] bArr2 = eVar.i;
        if (eVar.f == null) {
            eVar.f = new short[4096];
        }
        short[] sArr = eVar.f;
        if (eVar.g == null) {
            eVar.g = new byte[4096];
        }
        byte[] bArr3 = eVar.g;
        if (eVar.h == null) {
            eVar.h = new byte[4097];
        }
        byte[] bArr4 = eVar.h;
        int k = k();
        int i7 = 1 << k;
        int i8 = i7 + 2;
        int i9 = k + 1;
        int i10 = (1 << i9) - 1;
        byte b2 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            sArr[i11] = 0;
            bArr3[i11] = (byte) i11;
        }
        byte[] bArr5 = eVar.e;
        int i12 = i9;
        int i13 = i8;
        int i14 = i10;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = -1;
        while (true) {
            if (i15 >= i) {
                b = b2;
                i2 = i22;
                break;
            }
            if (i17 == 0) {
                try {
                    i17 = j();
                    if (i17 <= 0) {
                        eVar.o = 3;
                        i2 = i22;
                        b = 0;
                        break;
                    }
                    i16 = 0;
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
            i18 += (bArr5[i16] & 255) << i19;
            i16++;
            i17--;
            int i24 = i19 + 8;
            int i25 = i23;
            int i26 = i12;
            int i27 = i21;
            int i28 = i22;
            int i29 = i13;
            while (i24 >= i26) {
                int i30 = i18 & i14;
                i18 >>= i26;
                i24 -= i26;
                if (i30 == i7) {
                    i26 = i9;
                    i29 = i8;
                    i14 = i10;
                    i25 = -1;
                } else {
                    if (i30 == i7 + 1) {
                        eVar = this;
                        i12 = i26;
                        i23 = i25;
                        i19 = i24;
                        i21 = i27;
                        i22 = i28;
                        i13 = i29;
                        b2 = 0;
                        break;
                    }
                    if (i25 == -1) {
                        int i31 = i28;
                        bArr2[i31] = bArr3[i30];
                        i28 = i31 + 1;
                        i15++;
                        i25 = i30;
                        i27 = i25;
                    } else {
                        int i32 = i9;
                        int i33 = i28;
                        int i34 = i29;
                        int i35 = i8;
                        int i36 = i27;
                        int i37 = i10;
                        if (i30 >= i34) {
                            bArr4[i20] = (byte) i36;
                            i3 = i24;
                            i4 = i20 + 1;
                            s = i25;
                        } else {
                            i3 = i24;
                            s = i30;
                            i4 = i20;
                        }
                        while (s >= i7 && s >= 0) {
                            i5 = i7;
                            try {
                                if (s >= sArr.length || s >= bArr3.length) {
                                    break;
                                }
                                if (i4 >= bArr4.length) {
                                    bArr4[i4 % bArr4.length] = (byte) i36;
                                    i4++;
                                    i7 = i5;
                                    s = 0;
                                } else {
                                    bArr4[i4] = bArr3[s];
                                    i4++;
                                    s = sArr[s];
                                    i7 = i5;
                                }
                            } catch (ArrayIndexOutOfBoundsException unused2) {
                                i6 = i36;
                                i12 = i26;
                                i23 = i25;
                                i20 = i4;
                                i19 = i3;
                                i8 = i35;
                                i10 = i37;
                                b2 = 0;
                                i22 = i33;
                                i13 = i34;
                                i9 = i32;
                                eVar = this;
                                i21 = i6;
                                i7 = i5;
                            }
                        }
                        i5 = i7;
                        i6 = bArr3[s] & 255;
                        try {
                            if (i33 < bArr2.length) {
                                bArr2[i33] = (byte) i6;
                            }
                            int i38 = i33 + 1;
                            i15++;
                            i20 = i4;
                            while (i20 > 0) {
                                i20--;
                                bArr2[i38] = bArr4[i20];
                                i38++;
                                i15++;
                            }
                            if (i34 < 4096) {
                                sArr[i34] = (short) i25;
                                bArr3[i34] = (byte) i6;
                                i34++;
                                if ((i34 & i14) == 0 && i34 < 4096) {
                                    i26++;
                                    i14 += i34;
                                }
                            }
                            i29 = i34;
                            i25 = i30;
                            i9 = i32;
                            i24 = i3;
                            i8 = i35;
                            i10 = i37;
                            i27 = i6;
                            i7 = i5;
                            i28 = i38;
                        } catch (ArrayIndexOutOfBoundsException unused3) {
                            i12 = i26;
                            i23 = i25;
                            i20 = i4;
                            i19 = i3;
                            i8 = i35;
                            i10 = i37;
                            b2 = 0;
                            i22 = i33;
                            i13 = i34;
                            i9 = i32;
                            eVar = this;
                            i21 = i6;
                            i7 = i5;
                        }
                    }
                }
            }
            i22 = i28;
            i12 = i26;
            i23 = i25;
            i19 = i24;
            b2 = 0;
            eVar = this;
            i13 = i29;
            i9 = i9;
            i21 = i27;
            i8 = i8;
        }
        Arrays.fill(bArr2, i2, i, b);
    }

    private Bitmap a(b bVar, b bVar2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.j;
        int i3 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                this.c.a(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.g == 3 && this.m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i2 = bVar2.g) > 0) {
            if (i2 == 2) {
                if (!bVar.f) {
                    c cVar = this.l;
                    int i4 = cVar.l;
                    if (bVar.k == null || cVar.j != bVar.h) {
                        i3 = i4;
                    }
                }
                int i5 = bVar2.d;
                int i6 = this.p;
                int i7 = i5 / i6;
                int i8 = bVar2.b / i6;
                int i9 = bVar2.c / i6;
                int i10 = bVar2.f10865a / i6;
                int i11 = this.r;
                int i12 = i10 + (i8 * i11);
                int i13 = i12;
                while (i13 < (i7 * i11) + i12) {
                    for (int i14 = i13; i14 < i13 + i9; i14++) {
                        iArr[i14] = i3;
                    }
                    i13 += this.r;
                }
            } else if (i2 == 3 && (bitmap = this.m) != null) {
                int i15 = this.r;
                bitmap.getPixels(iArr, 0, i15, 0, 0, i15, this.q);
            }
        }
        c(bVar);
        if (bVar.e || this.p != 1) {
            a(bVar);
        } else {
            b(bVar);
        }
        if (this.n && ((i = bVar.g) == 0 || i == 1)) {
            if (this.m == null) {
                this.m = i();
            }
            Bitmap bitmap3 = this.m;
            int i16 = this.r;
            bitmap3.setPixels(iArr, 0, i16, 0, 0, i16, this.q);
        }
        Bitmap i17 = i();
        int i18 = this.r;
        i17.setPixels(iArr, 0, i18, 0, 0, i18, this.q);
        return i17;
    }

    @Override // com.tianmu.e.q.a
    @NonNull
    public ByteBuffer a() {
        return this.d;
    }

    @Override // com.tianmu.e.q.a
    public void a(@NonNull Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    private void a(b bVar) {
        Boolean bool;
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr = this.j;
        int i5 = bVar.d;
        int i6 = this.p;
        int i7 = i5 / i6;
        int i8 = bVar.b / i6;
        int i9 = bVar.c / i6;
        int i10 = bVar.f10865a / i6;
        boolean z = this.k == 0;
        int i11 = this.r;
        int i12 = this.q;
        byte[] bArr = this.i;
        int[] iArr2 = this.f10868a;
        Boolean bool2 = this.s;
        int i13 = 8;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1;
        while (true) {
            bool = bool2;
            if (i15 >= i7) {
                break;
            }
            if (bVar.e) {
                if (i14 >= i7) {
                    int i17 = i16 + 1;
                    i = i7;
                    if (i17 == 2) {
                        i14 = 4;
                        i16 = i17;
                    } else if (i17 != 3) {
                        i16 = i17;
                        if (i17 == 4) {
                            i14 = 1;
                            i13 = 2;
                        }
                    } else {
                        i13 = 4;
                        i16 = i17;
                        i14 = 2;
                    }
                } else {
                    i = i7;
                }
                i2 = i14 + i13;
            } else {
                i = i7;
                i2 = i14;
                i14 = i15;
            }
            int i18 = i14 + i8;
            boolean z2 = i6 == 1;
            if (i18 < i12) {
                int i19 = i18 * i11;
                int i20 = i19 + i10;
                int i21 = i20 + i9;
                int i22 = i19 + i11;
                if (i22 < i21) {
                    i21 = i22;
                }
                i3 = i2;
                int i23 = i15 * i6 * bVar.c;
                if (z2) {
                    int i24 = i20;
                    while (true) {
                        i4 = i8;
                        if (i24 >= i21) {
                            break;
                        }
                        int i25 = iArr2[bArr[i23] & 255];
                        if (i25 != 0) {
                            iArr[i24] = i25;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i23 += i6;
                        i24++;
                        i8 = i4;
                    }
                } else {
                    i4 = i8;
                    int i26 = i23;
                    int i27 = i20;
                    while (i27 < i21) {
                        int i28 = i9;
                        int i29 = i10;
                        int a2 = a(i26, ((i21 - i20) * i6) + i23, bVar.c);
                        if (a2 != 0) {
                            iArr[i27] = a2;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i26 += i6;
                        i27++;
                        i10 = i29;
                        i9 = i28;
                    }
                }
            } else {
                i3 = i2;
                i4 = i8;
            }
            bool2 = bool;
            i15++;
            i8 = i4;
            i7 = i;
            i14 = i3;
            i10 = i10;
            i9 = i9;
        }
        if (this.s == null) {
            this.s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    public void a(@NonNull c cVar, @NonNull ByteBuffer byteBuffer, int i) {
        synchronized (this) {
            try {
                if (i <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
                }
                int highestOneBit = Integer.highestOneBit(i);
                this.o = 0;
                this.l = cVar;
                this.k = -1;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                Iterator<b> it = cVar.e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (it.next().g == 3) {
                        this.n = true;
                        break;
                    }
                }
                this.p = highestOneBit;
                int i2 = cVar.f;
                this.r = i2 / highestOneBit;
                int i3 = cVar.g;
                this.q = i3 / highestOneBit;
                this.i = this.c.a(i2 * i3);
                this.j = this.c.b(this.r * this.q);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
