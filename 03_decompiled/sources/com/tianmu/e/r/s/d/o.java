package com.tianmu.e.r.s.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o implements com.tianmu.e.r.o<Drawable> {
    private final com.tianmu.e.r.o<Bitmap> b;
    private final boolean c;

    public o(com.tianmu.e.r.o<Bitmap> oVar, boolean z) {
        this.b = oVar;
        this.c = z;
    }

    public com.tianmu.e.r.o<BitmapDrawable> a() {
        return this;
    }

    @Override // com.tianmu.e.r.h
    public boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.b.equals(((o) obj).b);
        }
        return false;
    }

    @Override // com.tianmu.e.r.h
    public int hashCode() {
        return this.b.hashCode();
    }

    private com.tianmu.e.r.q.v<Drawable> a(Context context, com.tianmu.e.r.q.v<Bitmap> vVar) {
        return u.a(context.getResources(), vVar);
    }

    @Override // com.tianmu.e.r.o
    @NonNull
    public com.tianmu.e.r.q.v<Drawable> a(@NonNull Context context, @NonNull com.tianmu.e.r.q.v<Drawable> vVar, int i, int i2) {
        com.tianmu.e.r.q.a0.e c = com.tianmu.e.c.a(context).c();
        Drawable a2 = vVar.a();
        com.tianmu.e.r.q.v<Bitmap> a3 = n.a(c, a2, i, i2);
        if (a3 != null) {
            com.tianmu.e.r.q.v<Bitmap> a4 = this.b.a(context, a3, i, i2);
            if (!a4.equals(a3)) {
                return a(context, a4);
            }
            a4.d();
            return vVar;
        }
        if (!this.c) {
            return vVar;
        }
        throw new IllegalArgumentException("Unable to convert " + a2 + " to a Bitmap");
    }

    @Override // com.tianmu.e.r.h
    public void a(@NonNull MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }
}
