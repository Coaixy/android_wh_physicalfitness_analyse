package com.byazt.jw;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import com.byazt.ft.dm;
import com.bytedance.component.sdk.annotation.ColorInt;

@com.byazt.od.st(st = {0, 1, 54, 2122})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class DynamicRoot extends DynamicBaseWidgetImp {
    public ix st;

    public DynamicRoot(Context context, DynamicRootView dynamicRootView, dm dmVar) {
        super(context, dynamicRootView, dmVar);
    }

    @Override // com.byazt.jw.DynamicBaseWidgetImp, com.byazt.jw.k
    public boolean dm() {
        return super.dm();
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public GradientDrawable getDrawable() {
        ix ixVar = new ix();
        this.st = ixVar;
        return ixVar;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public ix st(Bitmap bitmap) {
        st stVar = new st(bitmap, this.st);
        this.st = stVar;
        return stVar;
    }

    @Override // com.byazt.jw.DynamicBaseWidget
    public GradientDrawable st(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        ix ixVar = new ix(orientation, iArr);
        this.st = ixVar;
        return ixVar;
    }
}
