package com.miui.zeus.mimo.sdk;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class q2 extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f6844a;
    public final /* synthetic */ RecyclerView b;

    public q2(r2 r2Var, MotionEvent motionEvent, RecyclerView recyclerView) {
        this.f6844a = motionEvent;
        this.b = recyclerView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f6844a.setAction(1);
        this.b.dispatchTouchEvent(this.f6844a);
        this.f6844a.recycle();
    }
}
