package com.tianmu.e.r.s.d;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.tianmu.e.r.f;
import com.tianmu.e.r.s.d.l;
import com.tianmu.e.r.s.d.s;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class m {
    public static final com.tianmu.e.r.j<com.tianmu.e.r.b> f = com.tianmu.e.r.j.a("com.tianmu.glide.load.resource.bitmap.Downsampler.DecodeFormat", com.tianmu.e.r.b.c);
    public static final com.tianmu.e.r.j<com.tianmu.e.r.l> g = com.tianmu.e.r.j.a("com.tianmu.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");
    public static final com.tianmu.e.r.j<Boolean> h;
    public static final com.tianmu.e.r.j<Boolean> i;
    private static final Set<String> j;
    private static final b k;
    private static final Set<f.b> l;
    private static final Queue<BitmapFactory.Options> m;

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.r.q.a0.e f11046a;
    private final DisplayMetrics b;
    private final com.tianmu.e.r.q.a0.b c;
    private final List<com.tianmu.e.r.f> d;
    private final r e = r.c();

    public class a implements b {
        @Override // com.tianmu.e.r.s.d.m.b
        public void a() {
        }

        @Override // com.tianmu.e.r.s.d.m.b
        public void a(com.tianmu.e.r.q.a0.e eVar, Bitmap bitmap) {
        }
    }

    public interface b {
        void a();

        void a(com.tianmu.e.r.q.a0.e eVar, Bitmap bitmap);
    }

    static {
        com.tianmu.e.r.j<l> jVar = l.f;
        Boolean bool = Boolean.FALSE;
        h = com.tianmu.e.r.j.a("com.tianmu.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        i = com.tianmu.e.r.j.a("com.tianmu.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        k = new a();
        l = Collections.unmodifiableSet(EnumSet.of(f.b.JPEG, f.b.PNG_A, f.b.PNG));
        m = com.tianmu.e.w.l.a(0);
    }

    public m(List<com.tianmu.e.r.f> list, DisplayMetrics displayMetrics, com.tianmu.e.r.q.a0.e eVar, com.tianmu.e.r.q.a0.b bVar) {
        this.d = list;
        this.b = (DisplayMetrics) com.tianmu.e.w.k.a(displayMetrics);
        this.f11046a = (com.tianmu.e.r.q.a0.e) com.tianmu.e.w.k.a(eVar);
        this.c = (com.tianmu.e.r.q.a0.b) com.tianmu.e.w.k.a(bVar);
    }

    private static int a(double d) {
        return c(c(b(d) * d) * (d / (r1 / r0)));
    }

    private static int b(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    private static int c(double d) {
        return (int) (d + 0.5d);
    }

    private static void d(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private Bitmap a(s sVar, BitmapFactory.Options options, l lVar, com.tianmu.e.r.b bVar, com.tianmu.e.r.l lVar2, boolean z, int i2, int i3, boolean z2, b bVar2) {
        int i4;
        int i5;
        String str;
        int i6;
        ColorSpace colorSpace;
        int round;
        int i7;
        int i8;
        long a2 = com.tianmu.e.w.g.a();
        int[] b2 = b(sVar, options, bVar2, this.f11046a);
        int i9 = b2[0];
        int i10 = b2[1];
        String str2 = options.outMimeType;
        boolean z3 = (i9 == -1 || i10 == -1) ? false : z;
        int c = sVar.c();
        int a3 = a0.a(c);
        boolean b3 = a0.b(c);
        if (i2 == Integer.MIN_VALUE) {
            i4 = i3;
            i5 = a(a3) ? i10 : i9;
        } else {
            i4 = i3;
            i5 = i2;
        }
        int i11 = i4 == Integer.MIN_VALUE ? a(a3) ? i9 : i10 : i4;
        f.b a4 = sVar.a();
        a(a4, sVar, bVar2, this.f11046a, lVar, a3, i9, i10, i5, i11, options);
        a(sVar, bVar, z3, b3, options, i5, i11);
        int i12 = Build.VERSION.SDK_INT;
        if (a(a4)) {
            if (i9 < 0 || i10 < 0 || !z2) {
                float f2 = b(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i13 = options.inSampleSize;
                float f3 = i13;
                int ceil = (int) Math.ceil(i9 / f3);
                int ceil2 = (int) Math.ceil(i10 / f3);
                int round2 = Math.round(ceil * f2);
                round = Math.round(ceil2 * f2);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Calculated target [");
                    sb.append(round2);
                    sb.append("x");
                    sb.append(round);
                    i7 = round2;
                    sb.append("] for source [");
                    sb.append(i9);
                    sb.append("x");
                    sb.append(i10);
                    sb.append("], sampleSize: ");
                    sb.append(i13);
                    sb.append(", targetDensity: ");
                    sb.append(options.inTargetDensity);
                    sb.append(", density: ");
                    sb.append(options.inDensity);
                    sb.append(", density multiplier: ");
                    sb.append(f2);
                } else {
                    i7 = round2;
                }
                i8 = i7;
            } else {
                str = "Downsampler";
                i8 = i5;
                round = i11;
            }
            if (i8 > 0 && round > 0) {
                a(options, this.f11046a, i8, round);
            }
        } else {
            str = "Downsampler";
        }
        if (lVar2 != null) {
            options.inPreferredColorSpace = ColorSpace.get((i12 < 28 || lVar2 != com.tianmu.e.r.l.DISPLAY_P3 || (colorSpace = options.outColorSpace) == null || !colorSpace.isWideGamut()) ? ColorSpace.Named.SRGB : ColorSpace.Named.DISPLAY_P3);
        }
        Bitmap a5 = a(sVar, options, bVar2, this.f11046a);
        bVar2.a(this.f11046a, a5);
        if (Log.isLoggable(str, 2)) {
            i6 = c;
            a(i9, i10, str2, options, a5, i2, i3, a2);
        } else {
            i6 = c;
        }
        if (a5 == null) {
            return null;
        }
        a5.setDensity(this.b.densityDpi);
        Bitmap a6 = a0.a(this.f11046a, a5, i6);
        if (a5.equals(a6)) {
            return a6;
        }
        this.f11046a.a(a5);
        return a6;
    }

    private static boolean b(BitmapFactory.Options options) {
        int i2;
        int i3 = options.inTargetDensity;
        return i3 > 0 && (i2 = options.inDensity) > 0 && i3 != i2;
    }

    private static void c(BitmapFactory.Options options) {
        d(options);
        Queue<BitmapFactory.Options> queue = m;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Bitmap a(com.tianmu.e.r.s.d.s r5, android.graphics.BitmapFactory.Options r6, com.tianmu.e.r.s.d.m.b r7, com.tianmu.e.r.q.a0.e r8) {
        /*
            boolean r0 = r6.inJustDecodeBounds
            if (r0 != 0) goto La
            r7.a()
            r5.b()
        La:
            int r0 = r6.outWidth
            int r1 = r6.outHeight
            java.lang.String r2 = r6.outMimeType
            java.util.concurrent.locks.Lock r3 = com.tianmu.e.r.s.d.a0.a()
            r3.lock()
            android.graphics.Bitmap r3 = r5.a(r6)     // Catch: java.lang.Throwable -> L23 java.lang.IllegalArgumentException -> L25
            java.util.concurrent.locks.Lock r4 = com.tianmu.e.r.s.d.a0.a()     // Catch: java.lang.Throwable -> L23 java.lang.IllegalArgumentException -> L25
            r4.unlock()     // Catch: java.lang.Throwable -> L23 java.lang.IllegalArgumentException -> L25
            goto L3f
        L23:
            r5 = move-exception
            goto L42
        L25:
            r3 = move-exception
            java.io.IOException r0 = a(r3, r0, r1, r2, r6)     // Catch: java.lang.Throwable -> L23
            android.graphics.Bitmap r1 = r6.inBitmap     // Catch: java.lang.Throwable -> L23
            if (r1 == 0) goto L41
            r8.a(r1)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L40
            r1 = 0
            r6.inBitmap = r1     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L40
            android.graphics.Bitmap r3 = a(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L40
            java.util.concurrent.locks.Lock r5 = com.tianmu.e.r.s.d.a0.a()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L40
            r5.unlock()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L40
        L3f:
            return r3
        L40:
            throw r0     // Catch: java.lang.Throwable -> L23
        L41:
            throw r0     // Catch: java.lang.Throwable -> L23
        L42:
            java.util.concurrent.locks.Lock r6 = com.tianmu.e.r.s.d.a0.a()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.e.r.s.d.m.a(com.tianmu.e.r.s.d.s, android.graphics.BitmapFactory$Options, com.tianmu.e.r.s.d.m$b, com.tianmu.e.r.q.a0.e):android.graphics.Bitmap");
    }

    private static int[] b(s sVar, BitmapFactory.Options options, b bVar, com.tianmu.e.r.q.a0.e eVar) {
        options.inJustDecodeBounds = true;
        a(sVar, options, bVar, eVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static BitmapFactory.Options a() {
        BitmapFactory.Options poll;
        synchronized (m.class) {
            try {
                Queue<BitmapFactory.Options> queue = m;
                synchronized (queue) {
                    poll = queue.poll();
                }
                if (poll == null) {
                    poll = new BitmapFactory.Options();
                    d(poll);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return poll;
    }

    @RequiresApi(21)
    public com.tianmu.e.r.q.v<Bitmap> a(ParcelFileDescriptor parcelFileDescriptor, int i2, int i3, com.tianmu.e.r.k kVar) {
        return a(new s.c(parcelFileDescriptor, this.d, this.c), i2, i3, kVar, k);
    }

    private com.tianmu.e.r.q.v<Bitmap> a(s sVar, int i2, int i3, com.tianmu.e.r.k kVar, b bVar) {
        byte[] bArr = (byte[]) this.c.a(65536, byte[].class);
        BitmapFactory.Options a2 = a();
        a2.inTempStorage = bArr;
        com.tianmu.e.r.b bVar2 = (com.tianmu.e.r.b) kVar.a(f);
        com.tianmu.e.r.l lVar = (com.tianmu.e.r.l) kVar.a(g);
        l lVar2 = (l) kVar.a(l.f);
        boolean booleanValue = ((Boolean) kVar.a(h)).booleanValue();
        com.tianmu.e.r.j<Boolean> jVar = i;
        boolean z = kVar.a(jVar) != null && ((Boolean) kVar.a(jVar)).booleanValue();
        try {
            return e.a(a(sVar, a2, lVar2, bVar2, lVar, z, i2, i3, booleanValue, bVar), this.f11046a);
        } finally {
            c(a2);
            this.c.a((com.tianmu.e.r.q.a0.b) bArr);
        }
    }

    public com.tianmu.e.r.q.v<Bitmap> a(InputStream inputStream, int i2, int i3, com.tianmu.e.r.k kVar, b bVar) {
        return a(new s.b(inputStream, this.d, this.c), i2, i3, kVar, bVar);
    }

    public com.tianmu.e.r.q.v<Bitmap> a(ByteBuffer byteBuffer, int i2, int i3, com.tianmu.e.r.k kVar) {
        return a(new s.a(byteBuffer, this.d, this.c), i2, i3, kVar, k);
    }

    private static IOException a(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + a(options), illegalArgumentException);
    }

    @Nullable
    @TargetApi(19)
    private static String a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static String a(BitmapFactory.Options options) {
        return a(options.inBitmap);
    }

    private static void a(int i2, int i3, String str, BitmapFactory.Options options, Bitmap bitmap, int i4, int i5, long j2) {
        StringBuilder sb = new StringBuilder();
        sb.append("Decoded ");
        sb.append(a(bitmap));
        sb.append(" from [");
        sb.append(i2);
        sb.append("x");
        sb.append(i3);
        sb.append("] ");
        sb.append(str);
        sb.append(" with inBitmap ");
        sb.append(a(options));
        sb.append(" for [");
        sb.append(i4);
        sb.append("x");
        sb.append(i5);
        sb.append("], sample size: ");
        sb.append(options.inSampleSize);
        sb.append(", density: ");
        sb.append(options.inDensity);
        sb.append(", target density: ");
        sb.append(options.inTargetDensity);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        sb.append(", duration: ");
        sb.append(com.tianmu.e.w.g.a(j2));
    }

    @TargetApi(26)
    private static void a(BitmapFactory.Options options, com.tianmu.e.r.q.a0.e eVar, int i2, int i3) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config == Bitmap.Config.HARDWARE) {
            return;
        }
        Bitmap.Config config2 = options.outConfig;
        if (config2 != null) {
            config = config2;
        }
        options.inBitmap = eVar.b(i2, i3, config);
    }

    private static void a(f.b bVar, s sVar, b bVar2, com.tianmu.e.r.q.a0.e eVar, l lVar, int i2, int i3, int i4, int i5, int i6, BitmapFactory.Options options) {
        int i7;
        int i8;
        int floor;
        int floor2;
        if (i3 <= 0 || i4 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Unable to determine dimensions for: ");
                sb.append(bVar);
                sb.append(" with target [");
                sb.append(i5);
                sb.append("x");
                sb.append(i6);
                sb.append("]");
                return;
            }
            return;
        }
        if (a(i2)) {
            i8 = i3;
            i7 = i4;
        } else {
            i7 = i3;
            i8 = i4;
        }
        float b2 = lVar.b(i7, i8, i5, i6);
        if (b2 <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + b2 + " from: " + lVar + ", source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i6 + "]");
        }
        l.g a2 = lVar.a(i7, i8, i5, i6);
        if (a2 == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f2 = i7;
        float f3 = i8;
        int c = i7 / c(b2 * f2);
        int c2 = i8 / c(b2 * f3);
        l.g gVar = l.g.MEMORY;
        int max = Math.max(1, Integer.highestOneBit(a2 == gVar ? Math.max(c, c2) : Math.min(c, c2)));
        if (a2 == gVar && max < 1.0f / b2) {
            max <<= 1;
        }
        options.inSampleSize = max;
        if (bVar == f.b.JPEG) {
            float min = Math.min(max, 8);
            floor = (int) Math.ceil(f2 / min);
            floor2 = (int) Math.ceil(f3 / min);
            int i9 = max / 8;
            if (i9 > 0) {
                floor /= i9;
                floor2 /= i9;
            }
        } else if (bVar == f.b.PNG || bVar == f.b.PNG_A) {
            float f4 = max;
            floor = (int) Math.floor(f2 / f4);
            floor2 = (int) Math.floor(f3 / f4);
        } else if (bVar.b()) {
            float f5 = max;
            floor = Math.round(f2 / f5);
            floor2 = Math.round(f3 / f5);
        } else if (i7 % max == 0 && i8 % max == 0) {
            floor = i7 / max;
            floor2 = i8 / max;
        } else {
            int[] b3 = b(sVar, options, bVar2, eVar);
            floor = b3[0];
            floor2 = b3[1];
        }
        double b4 = lVar.b(floor, floor2, i5, i6);
        options.inTargetDensity = a(b4);
        options.inDensity = b(b4);
        if (b(options)) {
            options.inScaled = true;
        } else {
            options.inTargetDensity = 0;
            options.inDensity = 0;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculate scaling, source: [");
            sb2.append(i3);
            sb2.append("x");
            sb2.append(i4);
            sb2.append("], degreesToRotate: ");
            sb2.append(i2);
            sb2.append(", target: [");
            sb2.append(i5);
            sb2.append("x");
            sb2.append(i6);
            sb2.append("], power of two scaled: [");
            sb2.append(floor);
            sb2.append("x");
            sb2.append(floor2);
            sb2.append("], exact scale factor: ");
            sb2.append(b2);
            sb2.append(", power of 2 sample size: ");
            sb2.append(max);
            sb2.append(", adjusted scale factor: ");
            sb2.append(b4);
            sb2.append(", target density: ");
            sb2.append(options.inTargetDensity);
            sb2.append(", density: ");
            sb2.append(options.inDensity);
        }
    }

    private void a(s sVar, com.tianmu.e.r.b bVar, boolean z, boolean z2, BitmapFactory.Options options, int i2, int i3) {
        boolean z3;
        if (this.e.a(i2, i3, options, z, z2)) {
            return;
        }
        if (bVar == com.tianmu.e.r.b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            z3 = sVar.a().a();
        } catch (IOException unused) {
            if (Log.isLoggable("Downsampler", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Cannot determine whether the image has alpha or not from header, format ");
                sb.append(bVar);
            }
            z3 = false;
        }
        Bitmap.Config config = z3 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    private static boolean a(int i2) {
        return i2 == 90 || i2 == 270;
    }

    public boolean a(ParcelFileDescriptor parcelFileDescriptor) {
        return com.tianmu.e.r.p.m.c();
    }

    private boolean a(f.b bVar) {
        return true;
    }

    public boolean a(InputStream inputStream) {
        return true;
    }

    public boolean a(ByteBuffer byteBuffer) {
        return true;
    }
}
