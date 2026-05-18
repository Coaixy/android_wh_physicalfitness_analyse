package com.tianmu.e.r.q.a0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class k implements e {
    private static final Bitmap.Config j = Bitmap.Config.ARGB_8888;

    /* renamed from: a, reason: collision with root package name */
    private final l f10909a;
    private final Set<Bitmap.Config> b;
    private final a c;
    private long d;
    private long e;
    private int f;
    private int g;
    private int h;
    private int i;

    public interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    public static final class b implements a {
        @Override // com.tianmu.e.r.q.a0.k.a
        public void a(Bitmap bitmap) {
        }

        @Override // com.tianmu.e.r.q.a0.k.a
        public void b(Bitmap bitmap) {
        }
    }

    public k(long j2) {
        this(j2, g(), f());
    }

    @NonNull
    private static Bitmap c(int i, int i2, @Nullable Bitmap.Config config) {
        if (config == null) {
            config = j;
        }
        return Bitmap.createBitmap(i, i2, config);
    }

    @Nullable
    private Bitmap d(int i, int i2, @Nullable Bitmap.Config config) {
        Bitmap a2;
        synchronized (this) {
            try {
                a(config);
                l lVar = this.f10909a;
                if (config == null) {
                    config = j;
                }
                a2 = lVar.a(i, i2, config);
                if (a2 == null) {
                    this.g++;
                } else {
                    this.f++;
                    this.e -= this.f10909a.b(a2);
                    this.c.b(a2);
                    c(a2);
                }
                c();
            } catch (Throwable th) {
                throw th;
            }
        }
        return a2;
    }

    private void e() {
        a(this.d);
    }

    @TargetApi(26)
    private static Set<Bitmap.Config> f() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        return Collections.unmodifiableSet(hashSet);
    }

    private static l g() {
        return new m();
    }

    @Override // com.tianmu.e.r.q.a0.e
    @NonNull
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        Bitmap d = d(i, i2, config);
        if (d == null) {
            return c(i, i2, config);
        }
        d.eraseColor(0);
        return d;
    }

    public long b() {
        return this.d;
    }

    public k(long j2, l lVar, Set<Bitmap.Config> set) {
        this.d = j2;
        this.f10909a = lVar;
        this.b = set;
        this.c = new b();
    }

    private void c() {
    }

    private void d() {
        StringBuilder sb = new StringBuilder();
        sb.append("Hits=");
        sb.append(this.f);
        sb.append(", misses=");
        sb.append(this.g);
        sb.append(", puts=");
        sb.append(this.h);
        sb.append(", evictions=");
        sb.append(this.i);
        sb.append(", currentSize=");
        sb.append(this.e);
        sb.append(", maxSize=");
        sb.append(this.d);
        sb.append("\nStrategy=");
        sb.append(this.f10909a);
    }

    @Override // com.tianmu.e.r.q.a0.e
    public void a() {
        a(0L);
    }

    @Override // com.tianmu.e.r.q.a0.e
    @NonNull
    public Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap d = d(i, i2, config);
        return d == null ? c(i, i2, config) : d;
    }

    @TargetApi(19)
    private static void b(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void c(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        b(bitmap);
    }

    @Override // com.tianmu.e.r.q.a0.e
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 40 || i >= 20) {
            a();
        } else if (i >= 20 || i == 15) {
            a(b() / 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
    
        d();
        r5.e = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(long r6) {
        /*
            r5 = this;
            monitor-enter(r5)
        L1:
            long r0 = r5.e     // Catch: java.lang.Throwable -> L17
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 <= 0) goto L37
            com.tianmu.e.r.q.a0.l r0 = r5.f10909a     // Catch: java.lang.Throwable -> L17
            android.graphics.Bitmap r0 = r0.a()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            r5.d()     // Catch: java.lang.Throwable -> L17
            r6 = 0
            r5.e = r6     // Catch: java.lang.Throwable -> L17
            goto L37
        L17:
            r6 = move-exception
            goto L39
        L19:
            com.tianmu.e.r.q.a0.k$a r1 = r5.c     // Catch: java.lang.Throwable -> L17
            r1.b(r0)     // Catch: java.lang.Throwable -> L17
            long r1 = r5.e     // Catch: java.lang.Throwable -> L17
            com.tianmu.e.r.q.a0.l r3 = r5.f10909a     // Catch: java.lang.Throwable -> L17
            int r3 = r3.b(r0)     // Catch: java.lang.Throwable -> L17
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L17
            long r1 = r1 - r3
            r5.e = r1     // Catch: java.lang.Throwable -> L17
            int r1 = r5.i     // Catch: java.lang.Throwable -> L17
            int r1 = r1 + 1
            r5.i = r1     // Catch: java.lang.Throwable -> L17
            r5.c()     // Catch: java.lang.Throwable -> L17
            r0.recycle()     // Catch: java.lang.Throwable -> L17
            goto L1
        L37:
            monitor-exit(r5)
            return
        L39:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.e.r.q.a0.k.a(long):void");
    }

    @TargetApi(26)
    private static void a(Bitmap.Config config) {
        if (config != Bitmap.Config.HARDWARE) {
            return;
        }
        throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    @Override // com.tianmu.e.r.q.a0.e
    public void a(Bitmap bitmap) {
        synchronized (this) {
            try {
                if (bitmap == null) {
                    throw new NullPointerException("Bitmap must not be null");
                }
                if (bitmap.isRecycled()) {
                    throw new IllegalStateException("Cannot pool recycled bitmap");
                }
                if (bitmap.isMutable() && this.f10909a.b(bitmap) <= this.d && this.b.contains(bitmap.getConfig())) {
                    int b2 = this.f10909a.b(bitmap);
                    this.f10909a.a(bitmap);
                    this.c.a(bitmap);
                    this.h++;
                    this.e = b2 + this.e;
                    c();
                    e();
                }
                bitmap.recycle();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
