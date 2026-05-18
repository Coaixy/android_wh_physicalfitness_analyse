package com.jd.ad.sdk.jad_te;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_cp implements com.jd.ad.sdk.jad_ju.jad_mz<Bitmap> {
    public static final com.jd.ad.sdk.jad_ju.jad_iv<Integer> jad_bo = com.jd.ad.sdk.jad_ju.jad_iv.jad_an("com.jd.ad.sdk.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
    public static final com.jd.ad.sdk.jad_ju.jad_iv<Bitmap.CompressFormat> jad_cp = new com.jd.ad.sdk.jad_ju.jad_iv<>("com.jd.ad.sdk.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, com.jd.ad.sdk.jad_ju.jad_iv.jad_er);

    @Nullable
    public final com.jd.ad.sdk.jad_ny.jad_bo jad_an;

    public jad_cp(@NonNull com.jd.ad.sdk.jad_ny.jad_bo jad_boVar) {
        this.jad_an = jad_boVar;
    }

    @Override // com.jd.ad.sdk.jad_ju.jad_mz
    @NonNull
    public com.jd.ad.sdk.jad_ju.jad_cp jad_an(@NonNull com.jd.ad.sdk.jad_ju.jad_jw jad_jwVar) {
        return com.jd.ad.sdk.jad_ju.jad_cp.TRANSFORMED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v7 */
    @Override // com.jd.ad.sdk.jad_ju.jad_dq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean jad_an(@androidx.annotation.NonNull com.jd.ad.sdk.jad_mx.jad_xk<android.graphics.Bitmap> r9, @androidx.annotation.NonNull java.io.File r10, @androidx.annotation.NonNull com.jd.ad.sdk.jad_ju.jad_jw r11) {
        /*
            r8 = this;
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r9 = r9.get()
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            com.jd.ad.sdk.jad_ju.jad_iv<android.graphics.Bitmap$CompressFormat> r1 = com.jd.ad.sdk.jad_te.jad_cp.jad_cp
            java.lang.Object r1 = r11.jad_an(r1)
            android.graphics.Bitmap$CompressFormat r1 = (android.graphics.Bitmap.CompressFormat) r1
            if (r1 == 0) goto L13
            goto L1e
        L13:
            boolean r1 = r9.hasAlpha()
            if (r1 == 0) goto L1c
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG
            goto L1e
        L1c:
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG
        L1e:
            r9.getWidth()
            r9.getHeight()
            long r2 = com.jd.ad.sdk.jad_ir.jad_jt.jad_an()
            com.jd.ad.sdk.jad_ju.jad_iv<java.lang.Integer> r4 = com.jd.ad.sdk.jad_te.jad_cp.jad_bo
            java.lang.Object r4 = r11.jad_an(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r5 = 0
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            r6.<init>(r10)     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            com.jd.ad.sdk.jad_ny.jad_bo r10 = r8.jad_an     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            if (r10 == 0) goto L4e
            com.jd.ad.sdk.jad_kv.jad_cp r10 = new com.jd.ad.sdk.jad_kv.jad_cp     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            com.jd.ad.sdk.jad_ny.jad_bo r5 = r8.jad_an     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            r7 = 65536(0x10000, float:9.1835E-41)
            r10.<init>(r6, r5, r7)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4c
            r5 = r10
            goto L4f
        L49:
            r9 = move-exception
            goto Lcb
        L4c:
            r10 = move-exception
            goto L61
        L4e:
            r5 = r6
        L4f:
            r9.compress(r1, r4, r5)     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            r5.close()     // Catch: java.lang.Throwable -> L5d java.io.IOException -> L5f
            r10 = 1
            r5.close()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L78
            goto L78
        L5a:
            r9 = move-exception
            goto Ld1
        L5d:
            r9 = move-exception
            goto Lca
        L5f:
            r10 = move-exception
            goto L62
        L61:
            r5 = r6
        L62:
            r4 = 3
            boolean r4 = android.util.Log.isLoggable(r0, r4)     // Catch: java.lang.Throwable -> L5d
            if (r4 == 0) goto L72
            java.lang.String r4 = "Failed to encode Bitmap"
            java.lang.Object[] r10 = new java.lang.Object[]{r4, r10}     // Catch: java.lang.Throwable -> L5d
            com.jd.ad.sdk.logger.Logger.d(r0, r10)     // Catch: java.lang.Throwable -> L5d
        L72:
            r10 = 0
            if (r5 == 0) goto L78
            r5.close()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L78
        L78:
            r4 = 2
            boolean r4 = android.util.Log.isLoggable(r0, r4)
            if (r4 == 0) goto Lc9
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Compressed with type: "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = " of size "
            r4.append(r1)
            int r1 = com.jd.ad.sdk.jad_ir.jad_ly.jad_an(r9)
            r4.append(r1)
            java.lang.String r1 = " in "
            r4.append(r1)
            double r1 = com.jd.ad.sdk.jad_ir.jad_jt.jad_an(r2)
            r4.append(r1)
            java.lang.String r1 = ", options format: "
            r4.append(r1)
            com.jd.ad.sdk.jad_ju.jad_iv<android.graphics.Bitmap$CompressFormat> r1 = com.jd.ad.sdk.jad_te.jad_cp.jad_cp
            java.lang.Object r11 = r11.jad_an(r1)
            r4.append(r11)
            java.lang.String r11 = ", hasAlpha: "
            r4.append(r11)
            boolean r9 = r9.hasAlpha()
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            com.jd.ad.sdk.logger.Logger.v(r0, r9)
        Lc9:
            return r10
        Lca:
            r6 = r5
        Lcb:
            if (r6 == 0) goto Ld2
            r6.close()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> Ld2
            goto Ld2
        Ld1:
            throw r9
        Ld2:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_te.jad_cp.jad_an(com.jd.ad.sdk.jad_mx.jad_xk, java.io.File, com.jd.ad.sdk.jad_ju.jad_jw):boolean");
    }
}
