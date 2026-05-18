package com.miui.zeus.mimo.sdk;

import android.animation.ValueAnimator;
import android.graphics.Point;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class p2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6830a;
    public final /* synthetic */ MotionEvent b;
    public final /* synthetic */ Point c;
    public final /* synthetic */ RecyclerView d;

    public p2(r2 r2Var, int i, MotionEvent motionEvent, Point point, RecyclerView recyclerView) {
        this.f6830a = i;
        this.b = motionEvent;
        this.c = point;
        this.d = recyclerView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (this.f6830a == 0) {
            this.b.setLocation(this.c.x, intValue);
        } else {
            this.b.setLocation(intValue, this.c.y);
        }
        this.b.setAction(2);
        this.d.dispatchTouchEvent(this.b);
    }
}
