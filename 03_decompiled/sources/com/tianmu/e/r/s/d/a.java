package com.tianmu.e.r.s.d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a<DataType> implements com.tianmu.e.r.m<DataType, BitmapDrawable> {

    /* renamed from: a, reason: collision with root package name */
    private final com.tianmu.e.r.m<DataType, Bitmap> f11026a;
    private final Resources b;

    public a(@NonNull Resources resources, @NonNull com.tianmu.e.r.m<DataType, Bitmap> mVar) {
        this.b = (Resources) com.tianmu.e.w.k.a(resources);
        this.f11026a = (com.tianmu.e.r.m) com.tianmu.e.w.k.a(mVar);
    }

    @Override // com.tianmu.e.r.m
    public com.tianmu.e.r.q.v<BitmapDrawable> a(@NonNull DataType datatype, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        return u.a(this.b, this.f11026a.a(datatype, i, i2, kVar));
    }

    @Override // com.tianmu.e.r.m
    public boolean a(@NonNull DataType datatype, @NonNull com.tianmu.e.r.k kVar) {
        return this.f11026a.a(datatype, kVar);
    }
}
