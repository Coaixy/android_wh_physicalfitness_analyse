package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class io<T extends TextView> extends im<T> {
    private ColorStateList d;
    private ColorStateList e;

    public io(Context context, AttributeSet attributeSet, int i, T t) {
        super(context, attributeSet, i, t);
    }

    public final void a(int i) {
        this.d = ColorStateList.valueOf(i);
    }

    public final void b(int i) {
        this.e = ColorStateList.valueOf(i);
    }

    @Override // com.amap.api.col.p0003nsl.im
    public final void a(TypedArray typedArray) {
        super.a(typedArray);
        this.e = typedArray.getColorStateList(2);
        this.d = typedArray.getColorStateList(3);
    }

    @Override // com.amap.api.col.p0003nsl.im
    public final void a(boolean z) {
        super.a(z);
        if (z) {
            ColorStateList colorStateList = this.e;
            if (colorStateList != null) {
                ((TextView) this.f2772a).setTextColor(colorStateList);
                return;
            }
            return;
        }
        ColorStateList colorStateList2 = this.d;
        if (colorStateList2 != null) {
            ((TextView) this.f2772a).setTextColor(colorStateList2);
        }
    }
}
