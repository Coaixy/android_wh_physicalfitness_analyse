package com.tianmu.e.r.s.d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import defpackage.h3;

@RequiresApi(api = 28)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class d implements com.tianmu.e.r.m<ImageDecoder.Source, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.r.q.a0.e f11036a = new com.tianmu.e.r.q.a0.f();

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public com.tianmu.e.r.q.v<Bitmap> a2(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        Bitmap decodeBitmap;
        decodeBitmap = ImageDecoder.decodeBitmap(source, new com.tianmu.e.r.s.a(i, i2, kVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Decoded [");
            sb.append(decodeBitmap.getWidth());
            sb.append("x");
            sb.append(decodeBitmap.getHeight());
            sb.append("] for [");
            sb.append(i);
            sb.append("x");
            sb.append(i2);
            sb.append("]");
        }
        return new e(decodeBitmap, this.f11036a);
    }

    @Override // com.tianmu.e.r.m
    public /* bridge */ /* synthetic */ com.tianmu.e.r.q.v<Bitmap> a(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return a2(h3.OooO00o(source), i, i2, kVar);
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public boolean a2(@NonNull ImageDecoder.Source source, @NonNull com.tianmu.e.r.k kVar) {
        return true;
    }

    @Override // com.tianmu.e.r.m
    public /* bridge */ /* synthetic */ boolean a(@NonNull ImageDecoder.Source source, @NonNull com.tianmu.e.r.k kVar) {
        return a2(h3.OooO00o(source), kVar);
    }
}
