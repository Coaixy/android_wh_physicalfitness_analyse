package com.opos.exoplayer.core.f.b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Region;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.opos.exoplayer.core.i.o;
import com.opos.exoplayer.core.i.y;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f7754a = {0, 7, 8, 15};
    private static final byte[] b = {0, 119, -120, -1};
    private static final byte[] c = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, ByteSourceJsonBootstrapper.UTF8_BOM_2, -52, -35, -18, -1};
    private final Paint d;
    private final Paint e;
    private final Canvas f;
    private final C0897b g;
    private final a h;
    private final h i;
    private Bitmap j;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f7755a;
        public final int[] b;
        public final int[] c;
        public final int[] d;

        public a(int i, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f7755a = i;
            this.b = iArr;
            this.c = iArr2;
            this.d = iArr3;
        }
    }

    /* renamed from: com.opos.exoplayer.core.f.b.b$b, reason: collision with other inner class name */
    public static final class C0897b {

        /* renamed from: a, reason: collision with root package name */
        public final int f7756a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public C0897b(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f7756a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f7757a;
        public final boolean b;
        public final byte[] c;
        public final byte[] d;

        public c(int i, boolean z, byte[] bArr, byte[] bArr2) {
            this.f7757a = i;
            this.b = z;
            this.c = bArr;
            this.d = bArr2;
        }
    }

    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f7758a;
        public final int b;
        public final SparseArray<e> c;

        public d(int i, int i2, int i3, SparseArray<e> sparseArray) {
            this.f7758a = i2;
            this.b = i3;
            this.c = sparseArray;
        }
    }

    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public final int f7759a;
        public final int b;

        public e(int i, int i2) {
            this.f7759a = i;
            this.b = i2;
        }
    }

    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public final int f7760a;
        public final boolean b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final SparseArray<g> j;

        public f(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, SparseArray<g> sparseArray) {
            this.f7760a = i;
            this.b = z;
            this.c = i2;
            this.d = i3;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = i9;
            this.j = sparseArray;
        }

        public void a(f fVar) {
            if (fVar == null) {
                return;
            }
            SparseArray<g> sparseArray = fVar.j;
            for (int i = 0; i < sparseArray.size(); i++) {
                this.j.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
            }
        }
    }

    public static final class g {

        /* renamed from: a, reason: collision with root package name */
        public final int f7761a;
        public final int b;

        public g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f7761a = i3;
            this.b = i4;
        }
    }

    public static final class h {

        /* renamed from: a, reason: collision with root package name */
        public final int f7762a;
        public final int b;
        public final SparseArray<f> c = new SparseArray<>();
        public final SparseArray<a> d = new SparseArray<>();
        public final SparseArray<c> e = new SparseArray<>();
        public final SparseArray<a> f = new SparseArray<>();
        public final SparseArray<c> g = new SparseArray<>();
        public C0897b h;
        public d i;

        public h(int i, int i2) {
            this.f7762a = i;
            this.b = i2;
        }

        public void a() {
            this.c.clear();
            this.d.clear();
            this.e.clear();
            this.f.clear();
            this.g.clear();
            this.h = null;
            this.i = null;
        }
    }

    public b(int i, int i2) {
        Paint paint = new Paint();
        this.d = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.e = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f = new Canvas();
        this.g = new C0897b(AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 575, 0, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0, 575);
        this.h = new a(0, b(), c(), d());
        this.i = new h(i, i2);
    }

    private static int a(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    private static int b(o oVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        int c2;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int c3 = oVar.c(4);
            if (c3 != 0) {
                z = z2;
                i3 = 1;
            } else if (oVar.e()) {
                if (oVar.e()) {
                    int c4 = oVar.c(2);
                    if (c4 == 0) {
                        z = z2;
                        i3 = 1;
                    } else if (c4 == 1) {
                        z = z2;
                        i3 = 2;
                    } else if (c4 == 2) {
                        c2 = oVar.c(4) + 9;
                    } else if (c4 != 3) {
                        z = z2;
                        c3 = 0;
                        i3 = 0;
                    } else {
                        c2 = oVar.c(8) + 25;
                    }
                    c3 = 0;
                } else {
                    c2 = oVar.c(2) + 4;
                }
                z = z2;
                i3 = c2;
                c3 = oVar.c(4);
            } else {
                int c5 = oVar.c(3);
                if (c5 != 0) {
                    z = z2;
                    i3 = c5 + 2;
                    c3 = 0;
                } else {
                    z = true;
                    c3 = 0;
                    i3 = 0;
                }
            }
            if (i3 != 0 && paint != null) {
                if (bArr != null) {
                    c3 = bArr[c3];
                }
                paint.setColor(iArr[c3]);
                canvas.drawRect(i4, i2, i4 + i3, i2 + 1, paint);
            }
            i4 += i3;
            if (z) {
                return i4;
            }
            z2 = z;
        }
    }

    private static int c(o oVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int c2;
        int i3 = i;
        boolean z2 = false;
        while (true) {
            int c3 = oVar.c(8);
            if (c3 != 0) {
                z = z2;
                c2 = 1;
            } else if (oVar.e()) {
                z = z2;
                c2 = oVar.c(7);
                c3 = oVar.c(8);
            } else {
                int c4 = oVar.c(7);
                if (c4 != 0) {
                    z = z2;
                    c2 = c4;
                    c3 = 0;
                } else {
                    z = true;
                    c3 = 0;
                    c2 = 0;
                }
            }
            if (c2 != 0 && paint != null) {
                if (bArr != null) {
                    c3 = bArr[c3];
                }
                paint.setColor(iArr[c3]);
                canvas.drawRect(i3, i2, i3 + c2, i2 + 1, paint);
            }
            i3 += c2;
            if (z) {
                return i3;
            }
            z2 = z;
        }
    }

    private static int[] d() {
        int i;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (i2 < 8) {
                iArr[i2] = a(63, (i2 & 1) != 0 ? 255 : 0, (i2 & 2) != 0 ? 255 : 0, (i2 & 4) == 0 ? 0 : 255);
            } else {
                int i3 = i2 & MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH;
                int i4 = TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE;
                if (i3 == 0) {
                    int i5 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i6 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i4 = 0;
                    }
                    iArr[i2] = a(255, i5, i6, i + i4);
                } else if (i3 == 8) {
                    int i7 = ((i2 & 1) != 0 ? 85 : 0) + ((i2 & 16) != 0 ? 170 : 0);
                    int i8 = ((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0);
                    i = (i2 & 4) == 0 ? 0 : 85;
                    if ((i2 & 64) == 0) {
                        i4 = 0;
                    }
                    iArr[i2] = a(127, i7, i8, i + i4);
                } else if (i3 == 128) {
                    iArr[i2] = a(255, ((i2 & 1) != 0 ? 43 : 0) + 127 + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + 127 + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + 127 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i3 == 136) {
                    iArr[i2] = a(255, ((i2 & 1) != 0 ? 43 : 0) + ((i2 & 16) != 0 ? 85 : 0), ((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0), ((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    private static int a(o oVar, int[] iArr, byte[] bArr, int i, int i2, Paint paint, Canvas canvas) {
        boolean z;
        int i3;
        int c2;
        int i4 = i;
        boolean z2 = false;
        while (true) {
            int c3 = oVar.c(2);
            if (c3 != 0) {
                z = z2;
                i3 = 1;
            } else {
                if (oVar.e()) {
                    c2 = oVar.c(3) + 3;
                } else {
                    if (oVar.e()) {
                        z = z2;
                        i3 = 1;
                    } else {
                        int c4 = oVar.c(2);
                        if (c4 == 0) {
                            z = true;
                        } else if (c4 == 1) {
                            z = z2;
                            i3 = 2;
                        } else if (c4 == 2) {
                            c2 = oVar.c(4) + 12;
                        } else if (c4 != 3) {
                            z = z2;
                        } else {
                            c2 = oVar.c(8) + 29;
                        }
                        c3 = 0;
                        i3 = 0;
                    }
                    c3 = 0;
                }
                z = z2;
                i3 = c2;
                c3 = oVar.c(2);
            }
            if (i3 != 0 && paint != null) {
                if (bArr != null) {
                    c3 = bArr[c3];
                }
                paint.setColor(iArr[c3]);
                canvas.drawRect(i4, i2, i4 + i3, i2 + 1, paint);
            }
            i4 += i3;
            if (z) {
                return i4;
            }
            z2 = z;
        }
    }

    private static c b(o oVar) {
        byte[] bArr;
        int c2 = oVar.c(16);
        oVar.b(4);
        int c3 = oVar.c(2);
        boolean e2 = oVar.e();
        oVar.b(1);
        byte[] bArr2 = null;
        if (c3 == 1) {
            oVar.b(oVar.c(8) * 16);
        } else if (c3 == 0) {
            int c4 = oVar.c(16);
            int c5 = oVar.c(16);
            if (c4 > 0) {
                bArr2 = new byte[c4];
                oVar.b(bArr2, 0, c4);
            }
            if (c5 > 0) {
                bArr = new byte[c5];
                oVar.b(bArr, 0, c5);
                return new c(c2, e2, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new c(c2, e2, bArr2, bArr);
    }

    private static a c(o oVar, int i) {
        int c2;
        int i2;
        int c3;
        int i3;
        int i4;
        int i5 = 8;
        int c4 = oVar.c(8);
        oVar.b(8);
        int i6 = 2;
        int i7 = i - 2;
        int[] b2 = b();
        int[] c5 = c();
        int[] d2 = d();
        while (i7 > 0) {
            int c6 = oVar.c(i5);
            int c7 = oVar.c(i5);
            int[] iArr = (c7 & 128) != 0 ? b2 : (c7 & 64) != 0 ? c5 : d2;
            if ((c7 & 1) != 0) {
                i3 = oVar.c(i5);
                i4 = oVar.c(i5);
                c2 = oVar.c(i5);
                c3 = oVar.c(i5);
                i2 = i7 - 6;
            } else {
                int c8 = oVar.c(6) << i6;
                int c9 = oVar.c(4) << 4;
                c2 = oVar.c(4) << 4;
                i2 = i7 - 4;
                c3 = oVar.c(i6) << 6;
                i3 = c8;
                i4 = c9;
            }
            if (i3 == 0) {
                c3 = 255;
                i4 = 0;
                c2 = 0;
            }
            double d3 = i3;
            double d4 = i4 - 128;
            double d5 = c2 - 128;
            iArr[c6] = a((byte) (255 - (c3 & 255)), y.a((int) (d3 + (1.402d * d4)), 0, 255), y.a((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 0, 255), y.a((int) (d3 + (d5 * 1.772d)), 0, 255));
            i7 = i2;
            c4 = c4;
            i5 = 8;
            i6 = 2;
        }
        return new a(c4, b2, c5, d2);
    }

    private static C0897b a(o oVar) {
        int i;
        int i2;
        int i3;
        int i4;
        oVar.b(4);
        boolean e2 = oVar.e();
        oVar.b(3);
        int c2 = oVar.c(16);
        int c3 = oVar.c(16);
        if (e2) {
            int c4 = oVar.c(16);
            int c5 = oVar.c(16);
            int c6 = oVar.c(16);
            i4 = oVar.c(16);
            i3 = c5;
            i2 = c6;
            i = c4;
        } else {
            i = 0;
            i2 = 0;
            i3 = c2;
            i4 = c3;
        }
        return new C0897b(c2, c3, i, i3, i2, i4);
    }

    private static f b(o oVar, int i) {
        int i2;
        int i3;
        int i4;
        int c2 = oVar.c(8);
        oVar.b(4);
        boolean e2 = oVar.e();
        oVar.b(3);
        int i5 = 16;
        int c3 = oVar.c(16);
        int c4 = oVar.c(16);
        int c5 = oVar.c(3);
        int c6 = oVar.c(3);
        int i6 = 2;
        oVar.b(2);
        int c7 = oVar.c(8);
        int c8 = oVar.c(8);
        int c9 = oVar.c(4);
        int c10 = oVar.c(2);
        oVar.b(2);
        int i7 = i - 10;
        SparseArray sparseArray = new SparseArray();
        while (i7 > 0) {
            int c11 = oVar.c(i5);
            int c12 = oVar.c(i6);
            int c13 = oVar.c(i6);
            int c14 = oVar.c(12);
            int i8 = c10;
            oVar.b(4);
            int c15 = oVar.c(12);
            int i9 = i7 - 6;
            if (c12 != 1) {
                i2 = 2;
                if (c12 != 2) {
                    i4 = 0;
                    i3 = 0;
                    i7 = i9;
                    sparseArray.put(c11, new g(c12, c13, c14, c15, i4, i3));
                    i6 = i2;
                    c10 = i8;
                    i5 = 16;
                }
            } else {
                i2 = 2;
            }
            i7 -= 8;
            i4 = oVar.c(8);
            i3 = oVar.c(8);
            sparseArray.put(c11, new g(c12, c13, c14, c15, i4, i3));
            i6 = i2;
            c10 = i8;
            i5 = 16;
        }
        return new f(c2, e2, c3, c4, c5, c6, c7, c8, c9, c10, sparseArray);
    }

    private static int[] c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = a(255, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = a(255, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static d a(o oVar, int i) {
        int c2 = oVar.c(8);
        int c3 = oVar.c(4);
        int c4 = oVar.c(2);
        oVar.b(2);
        int i2 = i - 2;
        SparseArray sparseArray = new SparseArray();
        while (i2 > 0) {
            int c5 = oVar.c(8);
            oVar.b(8);
            i2 -= 6;
            sparseArray.put(c5, new e(oVar.c(16), oVar.c(16)));
        }
        return new d(c2, c3, c4, sparseArray);
    }

    private static int[] b() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    public List<com.opos.exoplayer.core.f.b> a(byte[] bArr, int i) {
        int i2;
        SparseArray<g> sparseArray;
        o oVar = new o(bArr, i);
        while (oVar.a() >= 48 && oVar.c(8) == 15) {
            a(oVar, this.i);
        }
        h hVar = this.i;
        if (hVar.i == null) {
            return Collections.emptyList();
        }
        C0897b c0897b = hVar.h;
        if (c0897b == null) {
            c0897b = this.g;
        }
        Bitmap bitmap = this.j;
        if (bitmap == null || c0897b.f7756a + 1 != bitmap.getWidth() || c0897b.b + 1 != this.j.getHeight()) {
            Bitmap createBitmap = Bitmap.createBitmap(c0897b.f7756a + 1, c0897b.b + 1, Bitmap.Config.ARGB_8888);
            this.j = createBitmap;
            this.f.setBitmap(createBitmap);
        }
        ArrayList arrayList = new ArrayList();
        SparseArray<e> sparseArray2 = this.i.i.c;
        for (int i3 = 0; i3 < sparseArray2.size(); i3++) {
            e valueAt = sparseArray2.valueAt(i3);
            f fVar = this.i.c.get(sparseArray2.keyAt(i3));
            int i4 = valueAt.f7759a + c0897b.c;
            int i5 = valueAt.b + c0897b.e;
            float f2 = i4;
            float f3 = i5;
            this.f.clipRect(f2, f3, Math.min(fVar.c + i4, c0897b.d), Math.min(fVar.d + i5, c0897b.f), Region.Op.REPLACE);
            a aVar = this.i.d.get(fVar.f);
            if (aVar == null && (aVar = this.i.f.get(fVar.f)) == null) {
                aVar = this.h;
            }
            SparseArray<g> sparseArray3 = fVar.j;
            int i6 = 0;
            while (i6 < sparseArray3.size()) {
                int keyAt = sparseArray3.keyAt(i6);
                g valueAt2 = sparseArray3.valueAt(i6);
                c cVar = this.i.e.get(keyAt);
                c cVar2 = cVar == null ? this.i.g.get(keyAt) : cVar;
                if (cVar2 != null) {
                    i2 = i6;
                    sparseArray = sparseArray3;
                    a(cVar2, aVar, fVar.e, valueAt2.f7761a + i4, i5 + valueAt2.b, cVar2.b ? null : this.d, this.f);
                } else {
                    i2 = i6;
                    sparseArray = sparseArray3;
                }
                i6 = i2 + 1;
                sparseArray3 = sparseArray;
            }
            if (fVar.b) {
                int i7 = fVar.e;
                this.e.setColor(i7 == 3 ? aVar.d[fVar.g] : i7 == 2 ? aVar.c[fVar.h] : aVar.b[fVar.i]);
                this.f.drawRect(f2, f3, fVar.c + i4, fVar.d + i5, this.e);
            }
            Bitmap createBitmap2 = Bitmap.createBitmap(this.j, i4, i5, fVar.c, fVar.d);
            float f4 = c0897b.f7756a;
            float f5 = c0897b.b;
            arrayList.add(new com.opos.exoplayer.core.f.b(createBitmap2, f2 / f4, 0, f3 / f5, 0, fVar.c / f4, fVar.d / f5));
            this.f.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        return arrayList;
    }

    public void a() {
        this.i.a();
    }

    private static void a(c cVar, a aVar, int i, int i2, int i3, Paint paint, Canvas canvas) {
        int[] iArr = i == 3 ? aVar.d : i == 2 ? aVar.c : aVar.b;
        a(cVar.c, iArr, i, i2, i3, paint, canvas);
        a(cVar.d, iArr, i, i2, i3 + 1, paint, canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void a(o oVar, h hVar) {
        SparseArray sparseArray;
        a aVar;
        int i;
        a aVar2;
        c cVar;
        int c2 = oVar.c(8);
        int c3 = oVar.c(16);
        int c4 = oVar.c(16);
        int c5 = oVar.c() + c4;
        if (c4 * 8 > oVar.a()) {
            com.opos.cmn.an.f.a.c("DvbParser", "Data field length exceeds limit");
            oVar.b(oVar.a());
            return;
        }
        switch (c2) {
            case 16:
                if (c3 == hVar.f7762a) {
                    d dVar = hVar.i;
                    d a2 = a(oVar, c4);
                    if (a2.b == 0) {
                        if (dVar != null && dVar.f7758a != a2.f7758a) {
                            hVar.i = a2;
                            break;
                        }
                    } else {
                        hVar.i = a2;
                        hVar.c.clear();
                        hVar.d.clear();
                        hVar.e.clear();
                        break;
                    }
                }
                break;
            case 17:
                d dVar2 = hVar.i;
                if (c3 == hVar.f7762a && dVar2 != null) {
                    f b2 = b(oVar, c4);
                    if (dVar2.b == 0) {
                        b2.a(hVar.c.get(b2.f7760a));
                    }
                    hVar.c.put(b2.f7760a, b2);
                    break;
                }
                break;
            case 18:
                if (c3 == hVar.f7762a) {
                    a c6 = c(oVar, c4);
                    sparseArray = hVar.d;
                    aVar = c6;
                } else if (c3 == hVar.b) {
                    a c7 = c(oVar, c4);
                    sparseArray = hVar.f;
                    aVar = c7;
                }
                i = aVar.f7755a;
                aVar2 = aVar;
                sparseArray.put(i, aVar2);
                break;
            case 19:
                if (c3 == hVar.f7762a) {
                    c b3 = b(oVar);
                    sparseArray = hVar.e;
                    cVar = b3;
                } else if (c3 == hVar.b) {
                    c b4 = b(oVar);
                    sparseArray = hVar.g;
                    cVar = b4;
                }
                i = cVar.f7757a;
                aVar2 = cVar;
                sparseArray.put(i, aVar2);
                break;
            case 20:
                if (c3 == hVar.f7762a) {
                    hVar.h = a(oVar);
                    break;
                }
                break;
        }
        oVar.d(c5 - oVar.c());
    }

    private static void a(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        o oVar = new o(bArr);
        int i4 = i2;
        int i5 = i3;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (oVar.a() != 0) {
            int c2 = oVar.c(8);
            if (c2 != 240) {
                switch (c2) {
                    case 16:
                        if (i != 3) {
                            if (i != 2) {
                                bArr2 = null;
                            } else if (bArr5 == null) {
                                bArr3 = f7754a;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArr5;
                            }
                            i4 = a(oVar, iArr, bArr2, i4, i5, paint, canvas);
                        } else if (bArr4 == null) {
                            bArr3 = b;
                            bArr2 = bArr3;
                            i4 = a(oVar, iArr, bArr2, i4, i5, paint, canvas);
                            break;
                        } else {
                            bArr2 = bArr4;
                            i4 = a(oVar, iArr, bArr2, i4, i5, paint, canvas);
                        }
                    case 17:
                        i4 = b(oVar, iArr, i == 3 ? c : null, i4, i5, paint, canvas);
                        break;
                    case 18:
                        i4 = c(oVar, iArr, null, i4, i5, paint, canvas);
                        continue;
                    default:
                        switch (c2) {
                            case 32:
                                bArr5 = a(4, 4, oVar);
                                break;
                            case 33:
                                bArr4 = a(4, 8, oVar);
                                break;
                            case 34:
                                bArr4 = a(16, 8, oVar);
                                break;
                            default:
                                continue;
                        }
                }
                oVar.f();
            } else {
                i5 += 2;
                i4 = i2;
            }
        }
    }

    private static byte[] a(int i, int i2, o oVar) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) oVar.c(i2);
        }
        return bArr;
    }
}
