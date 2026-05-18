package com.yfanads.android.adx.interact;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.yfanads.android.utils.ScreenUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class c implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public float f12495a;
    public float b;
    public float c;
    public float d;
    public final String[] e = new String[8];
    public final String[] f = new String[8];
    public a g;

    public interface a {
        void a(String[] strArr, String[] strArr2);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Context context = view.getContext();
            com.yfanads.android.adx.utils.a.a("SlideOnTouchListener ACTION_DOWN ");
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.e[0] = String.valueOf(System.currentTimeMillis());
            this.e[1] = String.valueOf(System.currentTimeMillis());
            this.e[2] = String.valueOf((int) (view.getTop() + x));
            this.e[3] = String.valueOf((int) (view.getLeft() + y));
            this.e[4] = String.valueOf((int) x);
            this.e[5] = String.valueOf((int) y);
            this.e[6] = String.valueOf(ScreenUtil.px2dip(context, x));
            this.e[7] = String.valueOf(ScreenUtil.px2dip(context, y));
            this.f12495a = (int) motionEvent.getRawX();
            this.b = (int) motionEvent.getRawY();
            this.c = 0.0f;
            this.d = 0.0f;
        } else if (motionEvent.getAction() == 2) {
            com.yfanads.android.adx.utils.a.a("SlideOnTouchListener ACTION_MOVE ");
            float rawX = (int) motionEvent.getRawX();
            float rawY = (int) motionEvent.getRawY();
            float f = rawX - this.f12495a;
            float f2 = rawY - this.b;
            this.f12495a = rawX;
            this.b = rawY;
            this.c += f;
            this.d += f2;
        } else if (motionEvent.getAction() == 1) {
            float f3 = this.c;
            float f4 = this.d;
            double sqrt = Math.sqrt((f4 * f4) + (f3 * f3));
            Context context2 = view.getContext();
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            this.f[0] = String.valueOf(System.currentTimeMillis());
            this.f[1] = String.valueOf(System.currentTimeMillis());
            this.f[2] = String.valueOf((int) (view.getTop() + x2));
            this.f[3] = String.valueOf((int) (view.getLeft() + y2));
            this.f[4] = String.valueOf((int) x2);
            this.f[5] = String.valueOf((int) y2);
            this.f[6] = String.valueOf(ScreenUtil.px2dip(context2, x2));
            this.f[7] = String.valueOf(ScreenUtil.px2dip(context2, y2));
            com.yfanads.android.adx.utils.a.a("SlideOnTouchListener Slide ACTION_UP " + sqrt);
            if (sqrt > 50.0d && sqrt <= 100.0d) {
                this.g.a(this.e, this.f);
            } else if (sqrt > 100.0d && sqrt <= 150.0d) {
                this.g.a(this.e, this.f);
            } else if (sqrt > 150.0d) {
                this.g.a(this.e, this.f);
            } else {
                view.performClick();
            }
        }
        return true;
    }
}
