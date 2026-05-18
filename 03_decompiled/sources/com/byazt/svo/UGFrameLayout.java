package com.byazt.svo;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.byazt.gnl.k;
import com.byazt.pvb.e;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 243, 1411})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UGFrameLayout extends FrameLayout {
    public Map<Integer, e> ix;
    public k st;

    public UGFrameLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.st;
        if (kVar != null) {
            kVar.re();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Map<Integer, e> map = this.ix;
        if (map == null || !map.containsKey(4)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k kVar = this.st;
        if (kVar != null) {
            kVar.k();
        }
        super.onLayout(z, i, i2, i3, i4);
        k kVar2 = this.st;
        if (kVar2 != null) {
            kVar2.st(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        k kVar = this.st;
        if (kVar != null) {
            int[] st = kVar.st(i, i2);
            super.onMeasure(st[0], st[1]);
        } else {
            super.onMeasure(i, i2);
        }
        k kVar2 = this.st;
        if (kVar2 != null) {
            kVar2.l();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        k kVar = this.st;
        if (kVar != null) {
            kVar.ix(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        k kVar = this.st;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    public void setEventMap(Map<Integer, e> map) {
        this.ix = map;
    }

    public void st(k kVar) {
        this.st = kVar;
    }
}
