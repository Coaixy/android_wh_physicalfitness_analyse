package com.kwad.components.core.page.widget.a;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ScrollerCompat;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i {
    private static final Interpolator ahe = new Interpolator() { // from class: com.kwad.components.core.page.widget.a.i.1
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private final a ahf;
    private final ViewGroup ahg;
    private int ahh;
    private float[] ahi;
    private float[] ahj;
    private float[] ahk;
    private float[] ahl;
    private int[] ahm;
    private int[] ahn;
    private int[] aho;
    private int ahp;
    private float ahq;
    private float ahr;
    private int ahs;
    private int aht;
    private ScrollerCompat ahu;
    private View ahv;
    private boolean ahx;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private int duration = 0;
    private int mActivePointerId = -1;
    private final Runnable ahw = new Runnable() { // from class: com.kwad.components.core.page.widget.a.i.2
        @Override // java.lang.Runnable
        public final void run() {
            i.this.bD(0);
        }
    };

    public static abstract class a {
        public static int getOrderedChildIndex(int i) {
            return i;
        }

        public int F(View view) {
            return 0;
        }

        public void bx(int i) {
        }

        public int by(int i) {
            return 0;
        }

        public void onViewDragStateChanged(int i) {
        }

        public void onViewReleased(View view, float f, float f2) {
        }

        public abstract boolean tryCaptureView(View view, int i);

        public int vl() {
            return 0;
        }
    }

    private i(Context context, ViewGroup viewGroup, a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.ahg = viewGroup;
        this.ahf = aVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.ahs = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.ahq = viewConfiguration.getScaledMaximumFlingVelocity();
        this.ahr = viewConfiguration.getScaledMinimumFlingVelocity();
        this.ahu = ScrollerCompat.create(context, ahe);
    }

    public static i a(ViewGroup viewGroup, a aVar) {
        return new i(viewGroup.getContext(), viewGroup, aVar);
    }

    private int b(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int c = c(i3, (int) this.ahr, (int) this.ahq);
        int c2 = c(i4, (int) this.ahr, (int) this.ahq);
        int abs = Math.abs(i);
        int abs2 = Math.abs(i2);
        int abs3 = Math.abs(c);
        int abs4 = Math.abs(c2);
        int i5 = abs3 + abs4;
        int i6 = abs + abs2;
        if (c != 0) {
            f = abs3;
            f2 = i5;
        } else {
            f = abs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (c2 != 0) {
            f3 = abs4;
            f4 = i5;
        } else {
            f3 = abs2;
            f4 = i6;
        }
        return (int) ((b(i, c, 0) * f5) + (b(i2, c2, this.ahf.vl()) * (f3 / f4)));
    }

    private void bB(int i) {
        float[] fArr = this.ahi;
        if (fArr == null) {
            return;
        }
        fArr[i] = 0.0f;
        this.ahj[i] = 0.0f;
        this.ahk[i] = 0.0f;
        this.ahl[i] = 0.0f;
        this.ahm[i] = 0;
        this.ahn[i] = 0;
        this.aho[i] = 0;
        this.ahp = (~(1 << i)) & this.ahp;
    }

    private void bC(int i) {
        float[] fArr = this.ahi;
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
                float[] fArr6 = this.ahj;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.ahk;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.ahl;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.ahm;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.ahn;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.aho;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.ahi = fArr2;
            this.ahj = fArr3;
            this.ahk = fArr4;
            this.ahl = fArr5;
            this.ahm = iArr;
            this.ahn = iArr2;
            this.aho = iArr3;
        }
    }

    private boolean bE(int i) {
        if (isPointerDown(i)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    private static int c(int i, int i2, int i3) {
        int abs = Math.abs(i);
        if (abs < i2) {
            return 0;
        }
        return abs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    private void cancel() {
        this.mActivePointerId = -1;
        vo();
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private View findTopChildUnder(int i, int i2) {
        for (int childCount = this.ahg.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.ahg.getChildAt(a.getOrderedChildIndex(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    private void g(float f, float f2) {
        this.ahx = true;
        this.ahf.onViewReleased(this.ahv, f, f2);
        this.ahx = false;
        if (this.ahh == 1) {
            bD(0);
        }
    }

    private boolean isCapturedViewUnder(int i, int i2) {
        return isViewUnder(this.ahv, i, i2);
    }

    private boolean isPointerDown(int i) {
        return ((1 << i) & this.ahp) != 0;
    }

    private static boolean isViewUnder(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    private static float l(float f) {
        return (float) Math.sin((float) ((f - 0.5f) * 0.4712389167638204d));
    }

    private boolean m(View view, int i) {
        if (view == this.ahv && this.mActivePointerId == i) {
            return true;
        }
        if (view == null || !this.ahf.tryCaptureView(view, i)) {
            return false;
        }
        this.mActivePointerId = i;
        captureChildView(view, i);
        return true;
    }

    private int p(int i, int i2) {
        int i3 = i < this.ahg.getLeft() + this.ahs ? 1 : 0;
        if (i2 < this.ahg.getTop() + this.ahs) {
            i3 |= 4;
        }
        if (i > this.ahg.getRight() - this.ahs) {
            i3 |= 2;
        }
        return i2 > this.ahg.getBottom() - this.ahs ? i3 | 8 : i3;
    }

    private void vo() {
        float[] fArr = this.ahi;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.ahj, 0.0f);
        Arrays.fill(this.ahk, 0.0f);
        Arrays.fill(this.ahl, 0.0f);
        Arrays.fill(this.ahm, 0);
        Arrays.fill(this.ahn, 0);
        Arrays.fill(this.aho, 0);
        this.ahp = 0;
    }

    private void vp() {
        this.mVelocityTracker.computeCurrentVelocity(1000, this.ahq);
        g(a(VelocityTrackerCompat.getXVelocity(this.mVelocityTracker, this.mActivePointerId), this.ahr, this.ahq), a(VelocityTrackerCompat.getYVelocity(this.mVelocityTracker, this.mActivePointerId), this.ahr, this.ahq));
    }

    public final void bD(int i) {
        this.ahg.removeCallbacks(this.ahw);
        if (this.ahh != i) {
            this.ahh = i;
            this.ahf.onViewDragStateChanged(i);
            if (this.ahh == 0) {
                this.ahv = null;
            }
        }
    }

    public final void captureChildView(View view, int i) {
        if (view.getParent() == this.ahg) {
            this.ahv = view;
            this.mActivePointerId = i;
            bD(1);
        } else {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.ahg + ")");
        }
    }

    public final boolean continueSettling(boolean z) {
        if (this.ahh == 2) {
            boolean computeScrollOffset = this.ahu.computeScrollOffset();
            int currX = this.ahu.getCurrX();
            int currY = this.ahu.getCurrY();
            int left = currX - this.ahv.getLeft();
            int top2 = currY - this.ahv.getTop();
            if (left != 0) {
                ViewCompat.offsetLeftAndRight(this.ahv, left);
            }
            if (top2 != 0) {
                ViewCompat.offsetTopAndBottom(this.ahv, top2);
            }
            if (left != 0 || top2 != 0) {
                this.ahf.bx(currY);
            }
            if (computeScrollOffset && currX == this.ahu.getFinalX() && currY == this.ahu.getFinalY()) {
                this.ahu.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.ahg.post(this.ahw);
            }
        }
        return this.ahh == 2;
    }

    public final int getTouchSlop() {
        return this.mTouchSlop;
    }

    public final void processTouchEvent(MotionEvent motionEvent) {
        float f;
        int i;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int i2 = 0;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = MotionEventCompat.getPointerId(motionEvent, 0);
            View findTopChildUnder = findTopChildUnder((int) x, (int) y);
            a(x, y, pointerId);
            m(findTopChildUnder, pointerId);
            int i3 = this.ahm[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.ahh == 1) {
                vp();
            }
            cancel();
            return;
        }
        float f2 = 0.0f;
        if (actionMasked == 2) {
            if (this.ahh == 1) {
                if (bE(this.mActivePointerId)) {
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.mActivePointerId);
                    try {
                        f = MotionEventCompat.getX(motionEvent, findPointerIndex);
                        try {
                            f2 = MotionEventCompat.getY(motionEvent, findPointerIndex);
                        } catch (IllegalArgumentException unused) {
                        }
                    } catch (IllegalArgumentException unused2) {
                        f = 0.0f;
                    }
                    float[] fArr = this.ahk;
                    int i4 = this.mActivePointerId;
                    int i5 = (int) (f - fArr[i4]);
                    int i6 = (int) (f2 - this.ahl[i4]);
                    b(this.ahv.getLeft() + i5, this.ahv.getTop() + i6, i5, i6);
                    g(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
            while (i2 < pointerCount) {
                int pointerId2 = MotionEventCompat.getPointerId(motionEvent, i2);
                if (bE(pointerId2)) {
                    float x2 = MotionEventCompat.getX(motionEvent, i2);
                    float y2 = MotionEventCompat.getY(motionEvent, i2);
                    float f3 = x2 - this.ahi[pointerId2];
                    float f4 = y2 - this.ahj[pointerId2];
                    b(f3, f4, pointerId2);
                    if (this.ahh == 1) {
                        break;
                    }
                    View findTopChildUnder2 = findTopChildUnder((int) x2, (int) y2);
                    if (a(findTopChildUnder2, f3, f4) && m(findTopChildUnder2, pointerId2)) {
                        break;
                    }
                }
                i2++;
            }
            g(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.ahh == 1) {
                g(0.0f, 0.0f);
            }
            cancel();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            float x3 = MotionEventCompat.getX(motionEvent, actionIndex);
            float y3 = MotionEventCompat.getY(motionEvent, actionIndex);
            a(x3, y3, pointerId3);
            if (this.ahh == 0) {
                m(findTopChildUnder((int) x3, (int) y3), pointerId3);
                return;
            } else {
                if (isCapturedViewUnder((int) x3, (int) y3)) {
                    m(this.ahv, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
        if (this.ahh == 1 && pointerId4 == this.mActivePointerId) {
            int pointerCount2 = MotionEventCompat.getPointerCount(motionEvent);
            while (true) {
                if (i2 >= pointerCount2) {
                    i = -1;
                    break;
                }
                int pointerId5 = MotionEventCompat.getPointerId(motionEvent, i2);
                if (pointerId5 != this.mActivePointerId) {
                    View findTopChildUnder3 = findTopChildUnder((int) MotionEventCompat.getX(motionEvent, i2), (int) MotionEventCompat.getY(motionEvent, i2));
                    View view = this.ahv;
                    if (findTopChildUnder3 == view && m(view, pointerId5)) {
                        i = this.mActivePointerId;
                        break;
                    }
                }
                i2++;
            }
            if (i == -1) {
                vp();
            }
        }
        bB(pointerId4);
    }

    public final boolean settleCapturedViewAt(int i, int i2) {
        if (this.ahx) {
            return a(i, i2, (int) VelocityTrackerCompat.getXVelocity(this.mVelocityTracker, this.mActivePointerId), (int) VelocityTrackerCompat.getYVelocity(this.mVelocityTracker, this.mActivePointerId));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public final boolean shouldInterceptTouchEvent(MotionEvent motionEvent) {
        View findTopChildUnder;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            int pointerId = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                            float x = MotionEventCompat.getX(motionEvent, actionIndex);
                            float y = MotionEventCompat.getY(motionEvent, actionIndex);
                            a(x, y, pointerId);
                            int i = this.ahh;
                            if (i != 0 && i == 2 && (findTopChildUnder = findTopChildUnder((int) x, (int) y)) == this.ahv) {
                                m(findTopChildUnder, pointerId);
                            }
                        } else if (actionMasked == 6) {
                            bB(MotionEventCompat.getPointerId(motionEvent, actionIndex));
                        }
                    }
                } else if (this.ahi != null && this.ahj != null) {
                    int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
                    for (int i2 = 0; i2 < pointerCount; i2++) {
                        int pointerId2 = MotionEventCompat.getPointerId(motionEvent, i2);
                        if (bE(pointerId2)) {
                            float x2 = MotionEventCompat.getX(motionEvent, i2);
                            float y2 = MotionEventCompat.getY(motionEvent, i2);
                            float f = x2 - this.ahi[pointerId2];
                            float f2 = y2 - this.ahj[pointerId2];
                            View findTopChildUnder2 = findTopChildUnder((int) x2, (int) y2);
                            boolean z = findTopChildUnder2 != null && a(findTopChildUnder2, f, f2);
                            if (z) {
                                findTopChildUnder2.getLeft();
                                this.ahf.F(findTopChildUnder2);
                                int top2 = findTopChildUnder2.getTop();
                                int by = this.ahf.by(((int) f2) + top2);
                                int vl = this.ahf.vl();
                                if (vl == 0) {
                                    break;
                                }
                                if (vl > 0 && by == top2) {
                                    break;
                                }
                            }
                            b(f, f2, pointerId2);
                            if (this.ahh == 1) {
                                break;
                            }
                            if (z && m(findTopChildUnder2, pointerId2)) {
                                break;
                            }
                        }
                    }
                    g(motionEvent);
                }
            }
            cancel();
        } else {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            int pointerId3 = MotionEventCompat.getPointerId(motionEvent, 0);
            a(x3, y3, pointerId3);
            View findTopChildUnder3 = findTopChildUnder((int) x3, (int) y3);
            if (findTopChildUnder3 == this.ahv && this.ahh == 2) {
                m(findTopChildUnder3, pointerId3);
            }
            int i3 = this.ahm[pointerId3];
        }
        return this.ahh == 1;
    }

    public final boolean smoothSlideViewTo(View view, int i, int i2) {
        this.ahv = view;
        this.mActivePointerId = -1;
        boolean a2 = a(i, i2, 0, 0);
        if (!a2 && this.ahh == 0 && this.ahv != null) {
            this.ahv = null;
        }
        return a2;
    }

    private boolean a(int i, int i2, int i3, int i4) {
        int left = this.ahv.getLeft();
        int top2 = this.ahv.getTop();
        int i5 = i - left;
        int i6 = i2 - top2;
        if (i5 == 0 && i6 == 0) {
            this.ahu.abortAnimation();
            bD(0);
            return false;
        }
        int i7 = this.duration;
        this.ahu.startScroll(left, top2, i5, i6, i7 == 0 ? b(this.ahv, i5, i6, i3, i4) : i7);
        bD(2);
        return true;
    }

    private void g(MotionEvent motionEvent) {
        int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = MotionEventCompat.getPointerId(motionEvent, i);
            float x = MotionEventCompat.getX(motionEvent, i);
            float y = MotionEventCompat.getY(motionEvent, i);
            this.ahk[pointerId] = x;
            this.ahl[pointerId] = y;
        }
    }

    private static float a(float f, float f2, float f3) {
        float abs = Math.abs(f);
        if (abs < f2) {
            return 0.0f;
        }
        return abs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    private int b(int i, int i2, int i3) {
        int abs;
        if (i == 0) {
            return 0;
        }
        int width = this.ahg.getWidth();
        float f = width / 2;
        float l = f + (l(Math.min(1.0f, Math.abs(i) / width)) * f);
        int abs2 = Math.abs(i2);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(l / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(abs, 600);
    }

    private void a(float f, float f2, int i) {
        bC(i);
        float[] fArr = this.ahi;
        this.ahk[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.ahj;
        this.ahl[i] = f2;
        fArr2[i] = f2;
        this.ahm[i] = p((int) f, (int) f2);
        this.ahp |= 1 << i;
    }

    private boolean a(float f, float f2, int i, int i2) {
        float abs = Math.abs(f);
        float abs2 = Math.abs(f2);
        if ((this.ahm[i] & i2) == i2 && (this.aht & i2) != 0 && (this.aho[i] & i2) != i2) {
            int i3 = this.ahn[i];
            if ((i3 & i2) != i2) {
                int i4 = this.mTouchSlop;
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
            int[] iArr = this.ahn;
            iArr[i] = iArr[i] | r0;
        }
    }

    private boolean a(View view, float f, float f2) {
        return view != null && this.ahf.vl() > 0 && Math.abs(f2) > ((float) this.mTouchSlop);
    }

    private void b(int i, int i2, int i3, int i4) {
        int left = this.ahv.getLeft();
        int top2 = this.ahv.getTop();
        if (i3 != 0) {
            ViewCompat.offsetLeftAndRight(this.ahv, this.ahf.F(this.ahv) - left);
        }
        if (i4 != 0) {
            i2 = this.ahf.by(i2);
            ViewCompat.offsetTopAndBottom(this.ahv, i2 - top2);
        }
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.ahf.bx(i2);
    }
}
