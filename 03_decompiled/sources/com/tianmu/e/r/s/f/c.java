package com.tianmu.e.r.s.f;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.tianmu.e.r.q.r;
import com.tianmu.e.r.q.v;
import com.tianmu.e.w.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class c<T extends Drawable> implements v<T>, r {

    /* renamed from: a, reason: collision with root package name */
    protected final T f11066a;

    public c(T t) {
        this.f11066a = (T) k.a(t);
    }

    @Override // com.tianmu.e.r.q.v
    @NonNull
    public final T a() {
        Drawable.ConstantState constantState = this.f11066a.getConstantState();
        return constantState == null ? this.f11066a : (T) constantState.newDrawable();
    }

    @Override // com.tianmu.e.r.q.r
    public void e() {
        Bitmap c;
        T t = this.f11066a;
        if (t instanceof BitmapDrawable) {
            c = ((BitmapDrawable) t).getBitmap();
        } else if (!(t instanceof com.tianmu.e.r.s.h.c)) {
            return;
        } else {
            c = ((com.tianmu.e.r.s.h.c) t).c();
        }
        c.prepareToDraw();
    }
}
