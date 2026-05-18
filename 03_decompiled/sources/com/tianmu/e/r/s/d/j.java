package com.tianmu.e.r.s.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j extends f {
    private static final byte[] b = "com.tianmu.glide.load.resource.bitmap.CenterInside".getBytes(com.tianmu.e.r.h.f10880a);

    @Override // com.tianmu.e.r.s.d.f
    public Bitmap a(@NonNull com.tianmu.e.r.q.a0.e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return a0.b(eVar, bitmap, i, i2);
    }

    @Override // com.tianmu.e.r.h
    public boolean equals(Object obj) {
        return obj instanceof j;
    }

    @Override // com.tianmu.e.r.h
    public int hashCode() {
        return 164767224;
    }

    @Override // com.tianmu.e.r.h
    public void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }
}
