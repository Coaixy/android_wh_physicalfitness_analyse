package com.byazt.vq;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.byazt.gnl.k;
import com.byazt.lr.l;

@com.byazt.od.st(st = {0, 1, 722, 1547})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class Swiper extends BaseSwiper<l> {
    public k k;

    public Swiper(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.k;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.k;
        if (kVar != null) {
            kVar.re();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k kVar = this.k;
        if (kVar != null) {
            kVar.k();
        }
        super.onLayout(z, i, i2, i3, i4);
        k kVar2 = this.k;
        if (kVar2 != null) {
            kVar2.st(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        k kVar = this.k;
        if (kVar != null) {
            int[] st = kVar.st(i, i2);
            super.onMeasure(st[0], st[1]);
        } else {
            super.onMeasure(i, i2);
        }
        k kVar2 = this.k;
        if (kVar2 != null) {
            kVar2.l();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        k kVar = this.k;
        if (kVar != null) {
            kVar.ix(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        k kVar = this.k;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    public void st(k kVar) {
        this.k = kVar;
    }

    @Override // com.byazt.vq.BaseSwiper
    public View v(int i) {
        return ((l) this.st.get(i)).lg();
    }
}
