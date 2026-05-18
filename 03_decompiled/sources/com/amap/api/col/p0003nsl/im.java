package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.amap.api.navi.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class im<T extends View> {

    /* renamed from: a, reason: collision with root package name */
    protected T f2772a;
    protected Drawable b;
    protected Drawable c;
    private boolean d = false;

    public im(Context context, AttributeSet attributeSet, int i, T t) {
        this.f2772a = t;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.NightMode, i, 0);
            a(obtainStyledAttributes);
            obtainStyledAttributes.recycle();
            a(this.d);
        }
    }

    public final Drawable a() {
        return this.b;
    }

    public final Drawable b() {
        return this.c;
    }

    public final boolean c() {
        return this.d;
    }

    public final void d() {
        a(this.d);
    }

    public void a(TypedArray typedArray) {
        this.b = typedArray.getDrawable(1);
        this.c = typedArray.getDrawable(0);
    }

    public void a(boolean z) {
        this.d = z;
        if (z) {
            Drawable drawable = this.c;
            if (drawable != null) {
                this.f2772a.setBackgroundDrawable(drawable);
                return;
            }
            return;
        }
        Drawable drawable2 = this.b;
        if (drawable2 != null) {
            this.f2772a.setBackgroundDrawable(drawable2);
        }
    }
}
