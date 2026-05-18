package com.tianmu.e.r.s.d;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class v implements com.tianmu.e.r.m<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    private final m f11054a;

    public v(m mVar) {
        this.f11054a = mVar;
    }

    @Override // com.tianmu.e.r.m
    @Nullable
    public com.tianmu.e.r.q.v<Bitmap> a(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return this.f11054a.a(parcelFileDescriptor, i, i2, kVar);
    }

    private boolean a(@NonNull ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }

    @Override // com.tianmu.e.r.m
    public boolean a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull com.tianmu.e.r.k kVar) {
        return a(parcelFileDescriptor) && this.f11054a.a(parcelFileDescriptor);
    }
}
