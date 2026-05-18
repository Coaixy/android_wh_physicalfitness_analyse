package com.tianmu.e.r.s.d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

@RequiresApi(api = 28)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class h implements com.tianmu.e.r.m<ByteBuffer, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    private final d f11039a = new d();

    @Override // com.tianmu.e.r.m
    public com.tianmu.e.r.q.v<Bitmap> a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        ImageDecoder.Source createSource;
        createSource = ImageDecoder.createSource(byteBuffer);
        return this.f11039a.a2(createSource, i, i2, kVar);
    }

    @Override // com.tianmu.e.r.m
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull com.tianmu.e.r.k kVar) {
        return true;
    }
}
