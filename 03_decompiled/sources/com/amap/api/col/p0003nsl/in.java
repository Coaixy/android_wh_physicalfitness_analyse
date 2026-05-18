package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class in<T extends ImageView> extends im<T> {
    private Drawable d;
    private Drawable e;

    public in(Context context, AttributeSet attributeSet, int i, T t) {
        super(context, attributeSet, i, t);
    }

    public final void a(Drawable drawable) {
        this.d = drawable;
    }

    public final void b(Drawable drawable) {
        this.e = drawable;
    }

    @Override // com.amap.api.col.p0003nsl.im
    public final void a(TypedArray typedArray) {
        super.a(typedArray);
        this.d = typedArray.getDrawable(5);
        this.e = typedArray.getDrawable(4);
    }

    @Override // com.amap.api.col.p0003nsl.im
    public final void a(boolean z) {
        super.a(z);
        if (z) {
            Drawable drawable = this.e;
            if (drawable != null) {
                ((ImageView) this.f2772a).setImageDrawable(drawable);
                return;
            }
            return;
        }
        Drawable drawable2 = this.d;
        if (drawable2 != null) {
            ((ImageView) this.f2772a).setImageDrawable(drawable2);
        }
    }
}
