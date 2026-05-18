package com.tianmu.e.r.s.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c implements com.tianmu.e.r.n<Bitmap> {
    public static final com.tianmu.e.r.j<Integer> b = com.tianmu.e.r.j.a("com.tianmu.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final com.tianmu.e.r.j<Bitmap.CompressFormat> c = com.tianmu.e.r.j.a("com.tianmu.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    private final com.tianmu.e.r.q.a0.b f11031a;

    public c(@NonNull com.tianmu.e.r.q.a0.b bVar) {
        this.f11031a = bVar;
    }

    private Bitmap.CompressFormat a(Bitmap bitmap, com.tianmu.e.r.k kVar) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) kVar.a(c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // com.tianmu.e.r.n
    @NonNull
    public com.tianmu.e.r.c a(@NonNull com.tianmu.e.r.k kVar) {
        return com.tianmu.e.r.c.TRANSFORMED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:5:0x002f, B:7:0x0034, B:9:0x0038, B:10:0x0043, B:12:0x004a, B:14:0x0055, B:16:0x005e, B:17:0x009d, B:26:0x0052), top: B:4:0x002f, outer: #1 }] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [long] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // com.tianmu.e.r.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(@androidx.annotation.NonNull com.tianmu.e.r.q.v<android.graphics.Bitmap> r7, @androidx.annotation.NonNull java.io.File r8, @androidx.annotation.NonNull com.tianmu.e.r.k r9) {
        /*
            r6 = this;
            java.lang.Object r7 = r7.a()
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            android.graphics.Bitmap$CompressFormat r0 = r6.a(r7, r9)
            int r1 = r7.getWidth()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r7.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "encode: [%dx%d] %s"
            com.tianmu.e.w.m.b.a(r3, r1, r2, r0)
            long r1 = com.tianmu.e.w.g.a()     // Catch: java.lang.Throwable -> La2
            com.tianmu.e.r.j<java.lang.Integer> r3 = com.tianmu.e.r.s.d.c.b     // Catch: java.lang.Throwable -> La2
            java.lang.Object r3 = r9.a(r3)     // Catch: java.lang.Throwable -> La2
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> La2
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> La2
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4e
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4e
            com.tianmu.e.r.q.a0.b r8 = r6.f11031a     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4f
            if (r8 == 0) goto L43
            com.tianmu.e.r.p.c r8 = new com.tianmu.e.r.p.c     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4f
            com.tianmu.e.r.q.a0.b r5 = r6.f11031a     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4f
            r8.<init>(r4, r5)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4f
            r4 = r8
            goto L43
        L41:
            r7 = move-exception
            goto La1
        L43:
            r7.compress(r0, r3, r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4f
            r4.close()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L4f
            r8 = 1
            r4.close()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L55
            goto L55
        L4e:
            r4 = 0
        L4f:
            r8 = 0
            if (r4 == 0) goto L55
            r4.close()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L55
        L55:
            java.lang.String r3 = "BitmapEncoder"
            r4 = 2
            boolean r3 = android.util.Log.isLoggable(r3, r4)     // Catch: java.lang.Throwable -> L41
            if (r3 == 0) goto L9d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L41
            r3.<init>()     // Catch: java.lang.Throwable -> L41
            java.lang.String r4 = "Compressed with type: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L41
            r3.append(r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = " of size "
            r3.append(r0)     // Catch: java.lang.Throwable -> L41
            int r0 = com.tianmu.e.w.l.a(r7)     // Catch: java.lang.Throwable -> L41
            r3.append(r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = " in "
            r3.append(r0)     // Catch: java.lang.Throwable -> L41
            double r0 = com.tianmu.e.w.g.a(r1)     // Catch: java.lang.Throwable -> L41
            r3.append(r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = ", options format: "
            r3.append(r0)     // Catch: java.lang.Throwable -> L41
            com.tianmu.e.r.j<android.graphics.Bitmap$CompressFormat> r0 = com.tianmu.e.r.s.d.c.c     // Catch: java.lang.Throwable -> L41
            java.lang.Object r9 = r9.a(r0)     // Catch: java.lang.Throwable -> L41
            r3.append(r9)     // Catch: java.lang.Throwable -> L41
            java.lang.String r9 = ", hasAlpha: "
            r3.append(r9)     // Catch: java.lang.Throwable -> L41
            boolean r7 = r7.hasAlpha()     // Catch: java.lang.Throwable -> L41
            r3.append(r7)     // Catch: java.lang.Throwable -> L41
        L9d:
            com.tianmu.e.w.m.b.a()     // Catch: java.lang.Throwable -> L41
            return r8
        La1:
            throw r7     // Catch: java.lang.Throwable -> La2
        La2:
            r7 = move-exception
            com.tianmu.e.w.m.b.a()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.e.r.s.d.c.a(com.tianmu.e.r.q.v, java.io.File, com.tianmu.e.r.k):boolean");
    }
}
