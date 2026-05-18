package com.tianmu.e.r.s.d;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class f implements com.tianmu.e.r.o<Bitmap> {
    public abstract Bitmap a(@NonNull com.tianmu.e.r.q.a0.e eVar, @NonNull Bitmap bitmap, int i, int i2);

    @Override // com.tianmu.e.r.o
    @NonNull
    public final com.tianmu.e.r.q.v<Bitmap> a(@NonNull Context context, @NonNull com.tianmu.e.r.q.v<Bitmap> vVar, int i, int i2) {
        if (!com.tianmu.e.w.l.b(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        com.tianmu.e.r.q.a0.e c = com.tianmu.e.c.a(context).c();
        Bitmap a2 = vVar.a();
        if (i == Integer.MIN_VALUE) {
            i = a2.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = a2.getHeight();
        }
        Bitmap a3 = a(c, a2, i, i2);
        return a2.equals(a3) ? vVar : e.a(a3, c);
    }
}
