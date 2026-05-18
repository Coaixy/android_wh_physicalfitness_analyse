package com.tianmu.e.r.s.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g implements com.tianmu.e.r.m<ByteBuffer, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    private final m f11038a;

    public g(m mVar) {
        this.f11038a = mVar;
    }

    @Override // com.tianmu.e.r.m
    public com.tianmu.e.r.q.v<Bitmap> a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return this.f11038a.a(byteBuffer, i, i2, kVar);
    }

    @Override // com.tianmu.e.r.m
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull com.tianmu.e.r.k kVar) {
        return this.f11038a.a(byteBuffer);
    }
}
