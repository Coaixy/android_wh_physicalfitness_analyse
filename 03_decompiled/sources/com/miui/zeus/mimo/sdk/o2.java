package com.miui.zeus.mimo.sdk;

import android.animation.ValueAnimator;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.AccelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.miui.zeus.mimo.sdk.view.card.CardLayoutManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class o2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f6819a;
    public final /* synthetic */ r2 b;

    public o2(r2 r2Var, RecyclerView recyclerView) {
        this.b = r2Var;
        this.f6819a = recyclerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        Point point;
        ValueAnimator ofInt;
        r2 r2Var = this.b;
        RecyclerView recyclerView = this.f6819a;
        if (r2Var.x == null) {
            return;
        }
        int i = recyclerView.getLayoutManager() instanceof CardLayoutManager ? ((CardLayoutManager) recyclerView.getLayoutManager()).c.c : 0;
        int width = r2Var.x.getWidth();
        int height = r2Var.x.getHeight();
        if (i == 0) {
            point = new Point(width / 2, height / 2);
            ofInt = ValueAnimator.ofInt(point.y, -height);
        } else {
            point = new Point(width / 2, height / 2);
            ofInt = ValueAnimator.ofInt(point.x, -width);
        }
        r2Var.w = ofInt;
        MotionEvent obtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, point.x, point.y, 0);
        recyclerView.dispatchTouchEvent(obtain);
        r2Var.w.addUpdateListener(new p2(r2Var, i, obtain, point, recyclerView));
        r2Var.w.addListener(new q2(r2Var, obtain, recyclerView));
        r2Var.w.setDuration(1500L);
        r2Var.w.setInterpolator(new AccelerateInterpolator());
        r2Var.w.start();
    }
}
