package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gj {
    private static final Interpolator v = new Interpolator() { // from class: com.amap.api.col.3nsl.gj.1
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private int f2654a;
    private int b;
    private float[] d;
    private float[] e;
    private float[] f;
    private float[] g;
    private int[] h;
    private int[] i;
    private int[] j;
    private int k;
    private VelocityTracker l;
    private float m;
    private float n;
    private int o;
    private int p;
    private fy q;
    private final a r;
    private View s;
    private boolean t;
    private final ViewGroup u;
    private int c = -1;
    private final Runnable w = new Runnable() { // from class: com.amap.api.col.3nsl.gj.2
        @Override // java.lang.Runnable
        public final void run() {
            try {
                gj.this.a(0);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    public static abstract class a {
        public static int b(int i) {
            return i;
        }

        public void a() {
        }

        public abstract boolean a(View view);

        public int c() {
            return 0;
        }

        public void a(int i) {
        }

        public void b() {
        }

        public int c(int i) {
            return 0;
        }

        public void a(View view, float f) {
        }
    }

    private gj(Context context, ViewGroup viewGroup, Interpolator interpolator, a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.u = viewGroup;
        this.r = aVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.b = viewConfiguration.getScaledTouchSlop();
        this.m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.q = fy.a(context, interpolator == null ? v : interpolator);
    }

    public static gj a(ViewGroup viewGroup, Interpolator interpolator, a aVar) {
        gj b = b(viewGroup, interpolator, aVar);
        b.b = (int) (b.b * 2.0f);
        return b;
    }

    private static gj b(ViewGroup viewGroup, Interpolator interpolator, a aVar) {
        return new gj(viewGroup.getContext(), viewGroup, interpolator, aVar);
    }

    private void g() {
        float[] fArr = this.d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.e, 0.0f);
        Arrays.fill(this.f, 0.0f);
        Arrays.fill(this.g, 0.0f);
        Arrays.fill(this.h, 0);
        Arrays.fill(this.i, 0);
        Arrays.fill(this.j, 0);
        this.k = 0;
    }

    private void h() {
        this.l.computeCurrentVelocity(1000, this.m);
        a(gc.a(this.l, this.c), this.n, this.m);
        c(a(gc.b(this.l, this.c), this.n, this.m));
    }

    public final void c() {
        this.c = -1;
        g();
        VelocityTracker velocityTracker = this.l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l = null;
        }
    }

    public final void d() {
        c();
        if (this.f2654a == 2) {
            this.q.b();
            this.q.c();
            this.q.g();
            this.q.b();
            this.r.a(this.q.c());
        }
        a(0);
    }

    public final boolean e() {
        if (this.s == null) {
            return false;
        }
        if (this.f2654a == 2) {
            boolean f = this.q.f();
            int b = this.q.b();
            int c = this.q.c();
            int left = b - this.s.getLeft();
            int top2 = c - this.s.getTop();
            if (!f && top2 != 0) {
                this.s.setTop(0);
                return true;
            }
            if (left != 0) {
                this.s.offsetLeftAndRight(left);
            }
            if (top2 != 0) {
                this.s.offsetTopAndBottom(top2);
            }
            if (left != 0 || top2 != 0) {
                this.r.a(c);
            }
            if (f && b == this.q.d() && c == this.q.e()) {
                this.q.g();
                f = this.q.a();
            }
            if (!f) {
                this.u.post(this.w);
            }
        }
        return this.f2654a == 2;
    }

    public final boolean f() {
        return this.f2654a == 1;
    }

    public final int b() {
        return this.b;
    }

    private int b(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int b = b(i3, (int) this.n, (int) this.m);
        int b2 = b(i4, (int) this.n, (int) this.m);
        int abs = Math.abs(i);
        int abs2 = Math.abs(i2);
        int abs3 = Math.abs(b);
        int abs4 = Math.abs(b2);
        int i5 = abs3 + abs4;
        int i6 = abs + abs2;
        if (b != 0) {
            f = abs3;
            f2 = i5;
        } else {
            f = abs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (b2 != 0) {
            f3 = abs4;
            f4 = i5;
        } else {
            f3 = abs2;
            f4 = i6;
        }
        return (int) ((a(i, b, 0) * f5) + (a(i2, b2, this.r.c()) * (f3 / f4)));
    }

    public final void a(float f) {
        this.n = f;
    }

    public final int a() {
        return this.f2654a;
    }

    private void a(View view, int i) {
        if (view.getParent() == this.u) {
            this.s = view;
            this.c = i;
            this.r.b();
            a(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.u + ")");
    }

    private void c(float f) {
        this.t = true;
        this.r.a(this.s, f);
        this.t = false;
        if (this.f2654a == 1) {
            a(0);
        }
    }

    private int d(int i, int i2) {
        int i3 = i < this.u.getLeft() + this.o ? 1 : 0;
        if (i2 < this.u.getTop() + this.o) {
            i3 |= 4;
        }
        if (i > this.u.getRight() - this.o) {
            i3 |= 2;
        }
        return i2 > this.u.getBottom() - this.o ? i3 | 8 : i3;
    }

    private static int b(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    private void c(int i) {
        float[] fArr = this.d;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.d = fArr2;
            this.e = fArr3;
            this.f = fArr4;
            this.g = fArr5;
            this.h = iArr;
            this.i = iArr2;
            this.j = iArr3;
        }
    }

    public final boolean a(View view, int i, int i2) {
        this.s = view;
        this.c = -1;
        return a(i, i2, 0, 0);
    }

    private static float b(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    private void b(int i) {
        float[] fArr = this.d;
        if (fArr == null || fArr.length <= i) {
            return;
        }
        fArr[i] = 0.0f;
        this.e[i] = 0.0f;
        this.f[i] = 0.0f;
        this.g[i] = 0.0f;
        this.h[i] = 0;
        this.i[i] = 0;
        this.j[i] = 0;
        this.k = (~(1 << i)) & this.k;
    }

    public final boolean a(int i, int i2) {
        if (this.t) {
            return a(i, i2, (int) gc.a(this.l, this.c), (int) gc.b(this.l, this.c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    private boolean a(int i, int i2, int i3, int i4) {
        int left = this.s.getLeft();
        int top2 = this.s.getTop();
        int i5 = i - left;
        int i6 = i2 - top2;
        if (i5 == 0 && i6 == 0) {
            this.q.g();
            a(0);
            return false;
        }
        this.q.a(left, top2, i5, i6, b(i5, i6, i3, i4));
        a(2);
        return true;
    }

    private boolean b(View view, int i) {
        if (view == this.s && this.c == i) {
            return true;
        }
        if (view == null || !this.r.a(view)) {
            return false;
        }
        this.c = i;
        a(view, i);
        return true;
    }

    public final boolean b(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            c();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View c = c((int) x, (int) y);
            a(x, y, pointerId);
            b(c, pointerId);
            int i3 = this.h[pointerId];
            if (this.f2654a == 0 && i3 == 0) {
                return false;
            }
        } else if (actionMasked == 1) {
            if (this.f2654a == 1) {
                h();
            }
            c();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f2654a == 1) {
                    c(0.0f);
                }
                c();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x2 = motionEvent.getX(actionIndex);
                float y2 = motionEvent.getY(actionIndex);
                a(x2, y2, pointerId2);
                if (this.f2654a == 0) {
                    b(c((int) x2, (int) y2), pointerId2);
                } else if (b((int) x2, (int) y2)) {
                    b(this.s, pointerId2);
                }
            } else if (actionMasked == 6) {
                int pointerId3 = motionEvent.getPointerId(actionIndex);
                if (this.f2654a == 1 && pointerId3 == this.c) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (true) {
                        if (i2 >= pointerCount) {
                            i = -1;
                            break;
                        }
                        int pointerId4 = motionEvent.getPointerId(i2);
                        if (pointerId4 != this.c) {
                            View c2 = c((int) motionEvent.getX(i2), (int) motionEvent.getY(i2));
                            View view = this.s;
                            if (c2 == view && b(view, pointerId4)) {
                                i = this.c;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (i == -1) {
                        h();
                    }
                }
                b(pointerId3);
            }
        } else if (this.f2654a == 1) {
            int findPointerIndex = motionEvent.findPointerIndex(this.c);
            float x3 = motionEvent.getX(findPointerIndex);
            float y3 = motionEvent.getY(findPointerIndex);
            float[] fArr = this.f;
            int i4 = this.c;
            int i5 = (int) (x3 - fArr[i4]);
            int i6 = (int) (y3 - this.g[i4]);
            this.s.getLeft();
            c(this.s.getTop() + i6, i5, i6);
            c(motionEvent);
        } else {
            int pointerCount2 = motionEvent.getPointerCount();
            while (i2 < pointerCount2) {
                int pointerId5 = motionEvent.getPointerId(i2);
                float x4 = motionEvent.getX(i2);
                float y4 = motionEvent.getY(i2);
                float f = x4 - this.d[pointerId5];
                float f2 = y4 - this.e[pointerId5];
                b(f, f2, pointerId5);
                if (this.f2654a == 1) {
                    break;
                }
                View c3 = c((int) this.d[pointerId5], (int) this.e[pointerId5]);
                if (a(c3, f2) && b(c3, pointerId5)) {
                    break;
                }
                i2++;
            }
            c(motionEvent);
        }
        return true;
    }

    private int a(int i, int i2, int i3) {
        int abs;
        if (i == 0) {
            return 0;
        }
        int width = this.u.getWidth();
        float f = width / 2;
        float b = f + (b(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs2 = Math.abs(i2);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(b / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(abs, 600);
    }

    private void c(MotionEvent motionEvent) {
        float[] fArr;
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            float x = motionEvent.getX(i);
            float y = motionEvent.getY(i);
            float[] fArr2 = this.f;
            if (fArr2 != null && (fArr = this.g) != null && fArr2.length > pointerId && fArr.length > pointerId) {
                fArr2[pointerId] = x;
                fArr[pointerId] = y;
            }
        }
    }

    private static float a(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    private void a(float f, float f2, int i) {
        c(i);
        float[] fArr = this.d;
        this.f[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.e;
        this.g[i] = f2;
        fArr2[i] = f2;
        this.h[i] = d((int) f, (int) f2);
        this.k |= 1 << i;
    }

    private void c(int i, int i2, int i3) {
        int left = this.s.getLeft();
        int top2 = this.s.getTop();
        if (i2 != 0) {
            this.s.offsetLeftAndRight(0 - left);
        }
        if (i3 != 0) {
            i = this.r.c(i);
            this.s.offsetTopAndBottom(i - top2);
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        this.r.a(i);
    }

    public final void a(int i) {
        if (this.f2654a != i) {
            this.f2654a = i;
            this.r.a();
            if (this.f2654a == 0) {
                this.s = null;
            }
        }
    }

    private View c(int i, int i2) {
        for (int childCount = this.u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.u.getChildAt(a.b(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean a(MotionEvent motionEvent) {
        View c;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            c();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i = 0; i < pointerCount && this.d != null && this.e != null; i++) {
                        int pointerId = motionEvent.getPointerId(i);
                        if (pointerId < this.d.length && pointerId < this.e.length) {
                            float x = motionEvent.getX(i);
                            float y = motionEvent.getY(i);
                            float f = x - this.d[pointerId];
                            float f2 = y - this.e[pointerId];
                            b(f, f2, pointerId);
                            if (this.f2654a == 1) {
                                break;
                            }
                            View c2 = c((int) this.d[pointerId], (int) this.e[pointerId]);
                            if (c2 != null && a(c2, f2) && b(c2, pointerId)) {
                                break;
                            }
                        }
                    }
                    c(motionEvent);
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        int pointerId2 = motionEvent.getPointerId(actionIndex);
                        float x2 = motionEvent.getX(actionIndex);
                        float y2 = motionEvent.getY(actionIndex);
                        a(x2, y2, pointerId2);
                        int i2 = this.f2654a;
                        if (i2 != 0 && i2 == 2 && (c = c((int) x2, (int) y2)) == this.s) {
                            b(c, pointerId2);
                        }
                    } else if (actionMasked == 6) {
                        b(motionEvent.getPointerId(actionIndex));
                    }
                }
            }
            c();
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            int pointerId3 = motionEvent.getPointerId(0);
            a(x3, y3, pointerId3);
            View c3 = c((int) x3, (int) y3);
            if (c3 == this.s && this.f2654a == 2) {
                b(c3, pointerId3);
            }
            int i3 = this.h[pointerId3];
        }
        return this.f2654a == 1;
    }

    private boolean a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.h[i] & i2) == i2 && (this.p & i2) != 0 && (this.j[i] & i2) != i2) {
            int i3 = this.i[i];
            if ((i3 & i2) != i2) {
                int i4 = this.b;
                if ((abs > i4 || abs2 > i4) && (i3 & i2) == 0 && abs > i4) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    private void b(float f, float f2, int i) {
        boolean a2 = a(f, f2, i, 1);
        boolean z = a2;
        if (a(f2, f, i, 4)) {
            z = (a2 ? 1 : 0) | 4;
        }
        boolean z2 = z;
        if (a(f, f2, i, 2)) {
            z2 = (z ? 1 : 0) | 2;
        }
        ?? r0 = z2;
        if (a(f2, f, i, 8)) {
            r0 = (z2 ? 1 : 0) | 8;
        }
        if (r0 != 0) {
            int[] iArr = this.i;
            iArr[i] = iArr[i] | r0;
        }
    }

    private boolean a(View view, float f) {
        return view != null && this.r.c() > 0 && Math.abs(f) > ((float) this.b);
    }

    private boolean b(int i, int i2) {
        return b(this.s, i, i2);
    }

    private static boolean b(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }
}
