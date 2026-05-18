package com.byazt.ew;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.alipay.sdk.util.f;
import com.byazt.hd.ax;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 839, 1773})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3787a;
    public int ab;
    public int an;
    public eb au;
    public boolean ax;
    public boolean b;
    public float by;
    public boolean c;
    public int d;
    public final ix dm;
    public int ds;
    public boolean dw;
    public int e;
    public re ek;
    public int f;
    public float g;
    public int gi;
    public int gu;
    public int i;
    public Drawable iy;
    public int j;
    public boolean ja;
    public float jf;
    public EdgeEffect jz;
    public int k;
    public com.byazt.ew.ix l;
    public final Rect lg;
    public int m;
    public final ArrayList<ix> mi;
    public int mp;
    public final Runnable n;
    public List<k> nh;
    public ArrayList<View> o;
    public EdgeEffect oj;
    public int p;
    public List<Object> px;
    public int q;
    public boolean qj;
    public boolean rt;
    public k s;
    public ClassLoader sl;
    public k sp;
    public int st;
    public Scroller t;
    public int tf;
    public int tp;
    public int uh;
    public float ut;
    public Parcelable v;
    public float vr;
    public int wy;
    public boolean x;
    public float y;
    public VelocityTracker yq;
    public boolean z;
    public int zw;
    public static final int[] ix = {R.attr.layout_gravity};
    public static final Comparator<ix> eb = new Comparator<ix>() { // from class: com.byazt.ew.ViewPager.1
        @Override // java.util.Comparator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compare(ix ixVar, ix ixVar2) {
            return ixVar.ix - ixVar2.ix;
        }
    };
    public static final Interpolator re = new Interpolator() { // from class: com.byazt.ew.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public static final dm aa = new dm();

    @com.byazt.od.st(st = {0, 1, 839, 1529})
    public static class dm implements Comparator<View> {
        @Override // java.util.Comparator
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            l lVar = (l) view.getLayoutParams();
            l lVar2 = (l) view2.getLayoutParams();
            boolean z = lVar.st;
            return z != lVar2.st ? z ? 1 : -1 : lVar.eb - lVar2.eb;
        }
    }

    public interface eb {
        void st(View view, float f);
    }

    @com.byazt.od.st(st = {0, 1, 839, 1487})
    public static class ix {
        public float eb;
        public int ix;
        public float k;
        public boolean l;
        public Object st;
    }

    public interface k {
        void sl(int i);

        void st(int i, float f, int i2);

        void t(int i);
    }

    @com.byazt.od.st(st = {0, 1, 839, 1406})
    public static class mi extends com.byazt.ew.st {
        public static final Parcelable.Creator<mi> CREATOR = new Parcelable.ClassLoaderCreator<mi>() { // from class: com.byazt.ew.ViewPager.mi.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public mi createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new mi(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public mi createFromParcel(Parcel parcel) {
                return new mi(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public mi[] newArray(int i) {
                return new mi[i];
            }
        };
        public int ix;
        public ClassLoader k;
        public Parcelable l;

        public mi(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.ix + f.d;
        }

        @Override // com.byazt.ew.st, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.ix);
            parcel.writeParcelable(this.l, i);
        }

        public mi(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.ix = parcel.readInt();
            this.l = parcel.readParcelable(classLoader);
            this.k = classLoader;
        }
    }

    @com.byazt.od.st(st = {0, 1, 839, 1380})
    public class re extends DataSetObserver {
        public re() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.ix();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.ix();
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface st {
    }

    public ViewPager(Context context) {
        super(context);
        this.mi = new ArrayList<>();
        this.dm = new ix();
        this.lg = new Rect();
        this.m = -1;
        this.v = null;
        this.sl = null;
        this.g = -3.4028235E38f;
        this.jf = Float.MAX_VALUE;
        this.gi = 1;
        this.j = -1;
        this.b = true;
        this.f3787a = false;
        this.n = new Runnable() { // from class: com.byazt.ew.ViewPager.3
            @Override // java.lang.Runnable
            public void run() {
                ViewPager.this.setScrollState(0);
                ViewPager.this.l();
            }
        };
        this.tf = 0;
        st();
    }

    private boolean dm() {
        this.j = -1;
        m();
        this.oj.onRelease();
        this.jz.onRelease();
        return this.oj.isFinished() || this.jz.isFinished();
    }

    private void eb(int i) {
        k kVar = this.s;
        if (kVar != null) {
            kVar.sl(i);
        }
        List<k> list = this.nh;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                k kVar2 = this.nh.get(i2);
                if (kVar2 != null) {
                    kVar2.sl(i);
                }
            }
        }
        k kVar3 = this.sp;
        if (kVar3 != null) {
            kVar3.sl(i);
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private boolean k(int i) {
        if (this.mi.size() == 0) {
            if (this.b) {
                return false;
            }
            this.ja = false;
            st(0, 0.0f, 0);
            if (this.ja) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ix lg = lg();
        int clientWidth = getClientWidth();
        int i2 = this.e;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = lg.ix;
        float f2 = ((i / f) - lg.eb) / (lg.k + (i2 / f));
        this.ja = false;
        st(i4, f2, (int) (i3 * f2));
        if (this.ja) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private ix lg() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.e / clientWidth : 0.0f;
        int i2 = 0;
        boolean z = true;
        ix ixVar = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.mi.size()) {
            ix ixVar2 = this.mi.get(i2);
            if (!z && ixVar2.ix != (i = i3 + 1)) {
                ixVar2 = this.dm;
                ixVar2.eb = f + f3 + f2;
                ixVar2.ix = i;
                ixVar2.k = this.l.st(i);
                i2--;
            }
            ix ixVar3 = ixVar2;
            f = ixVar3.eb;
            float f4 = ixVar3.k + f + f2;
            if (!z && scrollX < f) {
                return ixVar;
            }
            if (scrollX < f4 || i2 == this.mi.size() - 1) {
                return ixVar3;
            }
            int i4 = ixVar3.ix;
            float f5 = ixVar3.k;
            i2++;
            z = false;
            i3 = i4;
            f3 = f5;
            ixVar = ixVar3;
        }
        return ixVar;
    }

    private void m() {
        this.qj = false;
        this.z = false;
        VelocityTracker velocityTracker = this.yq;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.yq = null;
        }
    }

    private void mi() {
        if (this.d != 0) {
            ArrayList<View> arrayList = this.o;
            if (arrayList == null) {
                this.o = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.o.add(getChildAt(i));
            }
            Collections.sort(this.o, aa);
        }
    }

    private void re() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((l) getChildAt(i).getLayoutParams()).st) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.c != z) {
            this.c = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        ix st2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (st2 = st(childAt)) != null && st2.ix == this.k) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        ix st2;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (st2 = st(childAt)) != null && st2.ix == this.k) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        l lVar = (l) layoutParams;
        boolean l2 = lVar.st | l(view);
        lVar.st = l2;
        if (!this.x) {
            super.addView(view, i, layoutParams);
        } else {
            if (l2) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            lVar.k = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.l == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.g)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.jf));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof l) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.ax = true;
        if (this.t.isFinished() || !this.t.computeScrollOffset()) {
            st(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.t.getCurrX();
        int currY = this.t.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!k(currX)) {
                this.t.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || st(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ix st2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (st2 = st(childAt)) != null && st2.ix == this.k && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        com.byazt.ew.ix ixVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (ixVar = this.l) != null && ixVar.st() > 1)) {
            if (!this.oj.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.g * width);
                this.oj.setSize(height, width);
                z = this.oj.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.jz.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.jf + 1.0f)) * width2);
                this.jz.setSize(height2, width2);
                z |= this.jz.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.oj.finish();
            this.jz.finish();
        }
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.iy;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new l();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public com.byazt.ew.ix getAdapter() {
        return this.l;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.d == 2) {
            i2 = (i - 1) - i2;
        }
        return ((l) this.o.get(i2).getLayoutParams()).re;
    }

    public int getCurrentItem() {
        return this.k;
    }

    public int getOffscreenPageLimit() {
        return this.gi;
    }

    public int getPageMargin() {
        return this.e;
    }

    public void ix() {
        int st2 = this.l.st();
        this.st = st2;
        boolean z = this.mi.size() < (this.gi * 2) + 1 && this.mi.size() < st2;
        int i = this.k;
        int i2 = 0;
        while (i2 < this.mi.size()) {
            ix ixVar = this.mi.get(i2);
            int st3 = this.l.st(ixVar.st);
            if (st3 != -1) {
                if (st3 == -2) {
                    this.mi.remove(i2);
                    i2--;
                    this.l.st((ViewGroup) this, ixVar.ix, ixVar.st);
                    int i3 = this.k;
                    if (i3 == ixVar.ix) {
                        i = Math.max(0, Math.min(i3, st2 - 1));
                    }
                } else {
                    int i4 = ixVar.ix;
                    if (i4 != st3) {
                        if (i4 == this.k) {
                            i = st3;
                        }
                        ixVar.ix = st3;
                    }
                }
                z = true;
            }
            i2++;
        }
        Collections.sort(this.mi, eb);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                l lVar = (l) getChildAt(i5).getLayoutParams();
                if (!lVar.st) {
                    lVar.l = 0.0f;
                }
            }
            st(i, false, true);
            requestLayout();
        }
    }

    public void l() {
        st(this.k);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.n);
        Scroller scroller = this.t;
        if (scroller != null && !scroller.isFinished()) {
            this.t.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.e <= 0 || this.iy == null || this.mi.size() <= 0 || this.l == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f3 = this.e / width;
        int i2 = 0;
        ix ixVar = this.mi.get(0);
        float f4 = ixVar.eb;
        int size = this.mi.size();
        int i3 = ixVar.ix;
        int i4 = this.mi.get(size - 1).ix;
        while (i3 < i4) {
            while (true) {
                i = ixVar.ix;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                ixVar = this.mi.get(i2);
            }
            if (i3 == i) {
                float f5 = ixVar.eb;
                float f6 = ixVar.k;
                f = (f5 + f6) * width;
                f4 = f5 + f6 + f3;
            } else {
                float st2 = this.l.st(i3);
                f = (f4 + st2) * width;
                f4 += st2 + f3;
            }
            if (this.e + f > scrollX) {
                f2 = f3;
                this.iy.setBounds(Math.round(f), this.f, Math.round(this.e + f), this.q);
                this.iy.draw(canvas);
            } else {
                f2 = f3;
            }
            if (f > scrollX + r2) {
                return;
            }
            i3++;
            f3 = f2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int findPointerIndex;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            dm();
            return false;
        }
        if (action != 0) {
            if (this.qj) {
                return true;
            }
            if (this.z) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.ut = x;
            this.y = x;
            float y = motionEvent.getY();
            this.by = y;
            this.vr = y;
            this.j = motionEvent.getPointerId(0);
            this.z = false;
            this.ax = true;
            this.t.computeScrollOffset();
            if (this.tf != 2 || Math.abs(this.t.getFinalX() - this.t.getCurrX()) <= this.gu) {
                st(false);
                this.qj = false;
            } else {
                this.t.abortAnimation();
                this.dw = false;
                l();
                this.qj = true;
                l(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.j;
            if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.y;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.by);
                if (f != 0.0f && !st(this.y, f) && st(this, false, (int) f, (int) x2, (int) y2)) {
                    this.y = x2;
                    this.vr = y2;
                    this.z = true;
                    return false;
                }
                int i2 = this.mp;
                if (abs > i2 && abs * 0.5f > abs2) {
                    this.qj = true;
                    l(true);
                    setScrollState(1);
                    this.y = f > 0.0f ? this.ut + this.mp : this.ut - this.mp;
                    this.vr = y2;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > i2) {
                    this.z = true;
                }
                if (this.qj && ix(x2)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            st(motionEvent);
        }
        if (this.yq == null) {
            this.yq = VelocityTracker.obtain();
        }
        this.yq.addMovement(motionEvent);
        return this.qj;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ew.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        l lVar;
        l lVar2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.wy = Math.min(measuredWidth / 10, this.ab);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (lVar2 = (l) childAt.getLayoutParams()) != null && lVar2.st) {
                int i6 = lVar2.ix;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) lVar2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) lVar2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.i = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.p = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.x = true;
        l();
        this.x = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((lVar = (l) childAt2.getLayoutParams()) == null || !lVar.st)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * lVar.l), 1073741824), this.p);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        ix st2;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (st2 = st(childAt)) != null && st2.ix == this.k && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof mi)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        mi miVar = (mi) parcelable;
        super.onRestoreInstanceState(miVar.st());
        if (this.l != null) {
            st(miVar.ix, false, true);
            return;
        }
        this.m = miVar.ix;
        this.v = miVar.l;
        this.sl = miVar.k;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        mi miVar = new mi(super.onSaveInstanceState());
        miVar.ix = this.k;
        com.byazt.ew.ix ixVar = this.l;
        if (ixVar != null) {
            miVar.l = ixVar.ix();
        }
        return miVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.e;
            st(i, i3, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.byazt.ew.ix ixVar;
        int findPointerIndex;
        if (this.rt) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (ixVar = this.l) == null || ixVar.st() == 0) {
            return false;
        }
        if (this.yq == null) {
            this.yq = VelocityTracker.obtain();
        }
        this.yq.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.t.abortAnimation();
            this.dw = false;
            l();
            float x = motionEvent.getX();
            this.ut = x;
            this.y = x;
            float y = motionEvent.getY();
            this.by = y;
            this.vr = y;
            this.j = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.qj) {
                    int findPointerIndex2 = motionEvent.findPointerIndex(this.j);
                    if (findPointerIndex2 == -1) {
                        z = dm();
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex2);
                        float abs = Math.abs(x2 - this.y);
                        float y2 = motionEvent.getY(findPointerIndex2);
                        float abs2 = Math.abs(y2 - this.vr);
                        if (abs > this.mp && abs > abs2) {
                            this.qj = true;
                            l(true);
                            float f = this.ut;
                            this.y = x2 - f > 0.0f ? f + this.mp : f - this.mp;
                            this.vr = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.qj && (findPointerIndex = motionEvent.findPointerIndex(this.j)) != -1) {
                    z = ix(motionEvent.getX(findPointerIndex));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex != -1) {
                        this.y = motionEvent.getX(actionIndex);
                        this.j = motionEvent.getPointerId(actionIndex);
                    }
                } else if (action == 6) {
                    st(motionEvent);
                    int findPointerIndex3 = motionEvent.findPointerIndex(this.j);
                    if (findPointerIndex3 != -1) {
                        this.y = motionEvent.getX(findPointerIndex3);
                    }
                }
            } else if (this.qj) {
                st(this.k, true, 0, false);
                z = dm();
            }
        } else if (this.qj) {
            VelocityTracker velocityTracker = this.yq;
            velocityTracker.computeCurrentVelocity(1000, this.tp);
            int xVelocity = (int) velocityTracker.getXVelocity(this.j);
            this.dw = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            ix lg = lg();
            float f2 = clientWidth;
            int i = lg.ix;
            float f3 = ((scrollX / f2) - lg.eb) / (lg.k + (this.e / f2));
            int findPointerIndex4 = motionEvent.findPointerIndex(this.j);
            if (findPointerIndex4 != -1) {
                st(st(i, f3, xVelocity, (int) (motionEvent.getX(findPointerIndex4) - this.ut)), true, true, xVelocity);
                z = dm();
            }
        }
        if (z) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.x) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(com.byazt.ew.ix ixVar) {
        com.byazt.ew.ix ixVar2 = this.l;
        if (ixVar2 != null) {
            ixVar2.st((DataSetObserver) null);
            for (int i = 0; i < this.mi.size(); i++) {
                ix ixVar3 = this.mi.get(i);
                this.l.st((ViewGroup) this, ixVar3.ix, ixVar3.st);
            }
            this.mi.clear();
            re();
            this.k = 0;
            scrollTo(0, 0);
        }
        this.l = ixVar;
        this.st = 0;
        if (ixVar != null) {
            if (this.ek == null) {
                this.ek = new re();
            }
            this.l.st((DataSetObserver) this.ek);
            this.dw = false;
            boolean z = this.b;
            this.b = true;
            this.st = this.l.st();
            int i2 = this.m;
            if (i2 >= 0) {
                st(i2, false, true);
                this.m = -1;
                this.v = null;
                this.sl = null;
            } else if (z) {
                requestLayout();
            } else {
                l();
            }
        }
        List<Object> list = this.px;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.px.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.px.get(i3);
        }
    }

    public void setCurrentItem(int i) {
        this.dw = false;
        st(i, !this.b, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i <= 0) {
            ax.ix("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.gi) {
            this.gi = i;
            l();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(k kVar) {
        this.s = kVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.e;
        this.e = i;
        int width = getWidth();
        st(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.iy = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.tf == i) {
            return;
        }
        this.tf = i;
        if (this.au != null) {
            ix(i != 0);
        }
        re(i);
    }

    public void setScroller(Scroller scroller) {
        this.t = scroller;
    }

    public void st() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.t = new Scroller(context, re);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.mp = viewConfiguration.getScaledPagingTouchSlop();
        this.uh = (int) (400.0f * f);
        this.tp = viewConfiguration.getScaledMaximumFlingVelocity();
        this.oj = new EdgeEffect(context);
        this.jz = new EdgeEffect(context);
        this.zw = (int) (25.0f * f);
        this.gu = (int) (2.0f * f);
        this.ab = (int) (f * 16.0f);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.iy;
    }

    @com.byazt.od.st(st = {0, 1, 839, 1318})
    public static class l extends ViewGroup.LayoutParams {
        public int eb;
        public int ix;
        public boolean k;
        public float l;
        public int re;
        public boolean st;

        public l() {
            super(-1, -1);
            this.l = 0.0f;
        }

        public l(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.l = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.ix);
            this.ix = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    private static boolean l(View view) {
        return view.getClass().getAnnotation(st.class) != null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new l(getContext(), attributeSet);
    }

    private void l(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    private void re(int i) {
        k kVar = this.s;
        if (kVar != null) {
            kVar.t(i);
        }
        List<k> list = this.nh;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                k kVar2 = this.nh.get(i2);
                if (kVar2 != null) {
                    kVar2.t(i);
                }
            }
        }
        k kVar3 = this.sp;
        if (kVar3 != null) {
            kVar3.t(i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b4, code lost:
    
        if (r5 != 2) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean l(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            r1 = 0
            if (r0 != r4) goto L9
        L7:
            r0 = r1
            goto L60
        L9:
            if (r0 == 0) goto L60
            android.view.ViewParent r2 = r0.getParent()
        Lf:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1b
            if (r2 != r4) goto L16
            goto L60
        L16:
            android.view.ViewParent r2 = r2.getParent()
            goto Lf
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L2f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L48
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L2f
        L48:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.<init>(r3)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ViewPager"
            com.byazt.hd.ax.k(r2, r0)
            goto L7
        L60:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto Lab
            if (r1 == r0) goto Lab
            if (r5 != r3) goto L90
            android.graphics.Rect r2 = r4.lg
            android.graphics.Rect r2 = r4.st(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.lg
            android.graphics.Rect r3 = r4.st(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L8b
            if (r2 < r3) goto L8b
            boolean r0 = r4.k()
            goto Lc2
        L8b:
            boolean r0 = r1.requestFocus()
            goto Lc2
        L90:
            if (r5 != r2) goto Lb7
            android.graphics.Rect r2 = r4.lg
            android.graphics.Rect r2 = r4.st(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.lg
            android.graphics.Rect r3 = r4.st(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto La6
            if (r2 <= r3) goto Lb9
        La6:
            boolean r0 = r1.requestFocus()
            goto Lc2
        Lab:
            if (r5 == r3) goto Lbe
            r0 = 1
            if (r5 != r0) goto Lb1
            goto Lbe
        Lb1:
            if (r5 == r2) goto Lb9
            r0 = 2
            if (r5 != r0) goto Lb7
            goto Lb9
        Lb7:
            r0 = 0
            goto Lc2
        Lb9:
            boolean r0 = r4.eb()
            goto Lc2
        Lbe:
            boolean r0 = r4.k()
        Lc2:
            if (r0 == 0) goto Lcb
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ew.ViewPager.l(int):boolean");
    }

    public boolean eb() {
        com.byazt.ew.ix ixVar = this.l;
        if (ixVar == null || this.k >= ixVar.st() - 1) {
            return false;
        }
        st(this.k + 1, true);
        return true;
    }

    public boolean k() {
        int i = this.k;
        if (i <= 0) {
            return false;
        }
        st(i - 1, true);
        return true;
    }

    public void st(int i, boolean z) {
        this.dw = false;
        st(i, z, false);
    }

    public void st(int i, boolean z, boolean z2) {
        st(i, z, z2, 0);
    }

    public void st(int i, boolean z, boolean z2, int i2) {
        com.byazt.ew.ix ixVar = this.l;
        if (ixVar != null && ixVar.st() > 0) {
            if (!z2 && this.k == i && this.mi.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.l.st()) {
                i = this.l.st() - 1;
            }
            int i3 = this.gi;
            int i4 = this.k;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.mi.size(); i5++) {
                    this.mi.get(i5).l = true;
                }
            }
            boolean z3 = this.k != i;
            if (this.b) {
                this.k = i;
                if (z3) {
                    eb(i);
                }
                requestLayout();
                return;
            }
            st(i);
            st(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public ix ix(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return st(view);
            }
        }
    }

    public ix ix(int i) {
        for (int i2 = 0; i2 < this.mi.size(); i2++) {
            ix ixVar = this.mi.get(i2);
            if (ixVar.ix == i) {
                return ixVar;
            }
        }
        return null;
    }

    private void ix(int i, float f, int i2) {
        k kVar = this.s;
        if (kVar != null) {
            kVar.st(i, f, i2);
        }
        List<k> list = this.nh;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                k kVar2 = this.nh.get(i3);
                if (kVar2 != null) {
                    kVar2.st(i, f, i2);
                }
            }
        }
        k kVar3 = this.sp;
        if (kVar3 != null) {
            kVar3.st(i, f, i2);
        }
    }

    private void st(int i, boolean z, int i2, boolean z2) {
        ix ix2 = ix(i);
        int clientWidth = ix2 != null ? (int) (getClientWidth() * Math.max(this.g, Math.min(ix2.eb, this.jf))) : 0;
        if (z) {
            st(clientWidth, 0, i2);
            if (z2) {
                eb(i);
                return;
            }
            return;
        }
        if (z2) {
            eb(i);
        }
        st(false);
        scrollTo(clientWidth, 0);
        k(clientWidth);
    }

    private void ix(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.ds : 0, null);
        }
    }

    private boolean ix(float f) {
        boolean z;
        boolean z2;
        float f2 = this.y - f;
        this.y = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.g * clientWidth;
        float f4 = this.jf * clientWidth;
        boolean z3 = false;
        ix ixVar = this.mi.get(0);
        ArrayList<ix> arrayList = this.mi;
        ix ixVar2 = arrayList.get(arrayList.size() - 1);
        if (ixVar.ix != 0) {
            f3 = ixVar.eb * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (ixVar2.ix != this.l.st() - 1) {
            f4 = ixVar2.eb * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.oj.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.jz.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.y += scrollX - i;
        scrollTo(i, getScrollY());
        k(i);
        return z3;
    }

    public void st(k kVar) {
        if (this.nh == null) {
            this.nh = new ArrayList();
        }
        this.nh.add(kVar);
    }

    public void st(boolean z, eb ebVar) {
        st(z, ebVar, 2);
    }

    public void st(boolean z, eb ebVar, int i) {
        boolean z2 = ebVar != null;
        boolean z3 = z2 != (this.au != null);
        this.au = ebVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            this.d = z ? 2 : 1;
            this.ds = i;
        } else {
            this.d = 0;
        }
        if (z3) {
            l();
        }
    }

    public float st(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    public void st(int i, int i2, int i3) {
        int scrollX;
        int abs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.t;
        if (scroller != null && !scroller.isFinished()) {
            scrollX = this.ax ? this.t.getCurrX() : this.t.getStartX();
            this.t.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            st(false);
            l();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float st2 = f2 + (st(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int abs2 = Math.abs(i3);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(st2 / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i5) / ((f * this.l.st(this.k)) + this.e)) + 1.0f) * 100.0f);
        }
        int min = Math.min(abs, 600);
        this.ax = false;
        this.t.startScroll(i4, scrollY, i5, i6, min);
        postInvalidateOnAnimation();
    }

    public ix st(int i, int i2) {
        ix ixVar = new ix();
        ixVar.ix = i;
        ixVar.st = this.l.st((ViewGroup) this, i);
        ixVar.k = this.l.st(i);
        if (i2 >= 0 && i2 < this.mi.size()) {
            this.mi.add(i2, ixVar);
        } else {
            this.mi.add(ixVar);
        }
        return ixVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        if (r9 == r10) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(int r18) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ew.ViewPager.st(int):void");
    }

    private void st(ix ixVar, int i, ix ixVar2) {
        int i2;
        int i3;
        ix ixVar3;
        ix ixVar4;
        int st2 = this.l.st();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.e / clientWidth : 0.0f;
        if (ixVar2 != null) {
            int i4 = ixVar2.ix;
            int i5 = ixVar.ix;
            if (i4 < i5) {
                float f2 = ixVar2.eb + ixVar2.k + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= ixVar.ix && i7 < this.mi.size()) {
                    ix ixVar5 = this.mi.get(i7);
                    while (true) {
                        ixVar4 = ixVar5;
                        if (i6 <= ixVar4.ix || i7 >= this.mi.size() - 1) {
                            break;
                        }
                        i7++;
                        ixVar5 = this.mi.get(i7);
                    }
                    while (i6 < ixVar4.ix) {
                        f2 += this.l.st(i6) + f;
                        i6++;
                    }
                    ixVar4.eb = f2;
                    f2 += ixVar4.k + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.mi.size() - 1;
                float f3 = ixVar2.eb;
                while (true) {
                    i4--;
                    if (i4 < ixVar.ix || size < 0) {
                        break;
                    }
                    ix ixVar6 = this.mi.get(size);
                    while (true) {
                        ixVar3 = ixVar6;
                        if (i4 >= ixVar3.ix || size <= 0) {
                            break;
                        }
                        size--;
                        ixVar6 = this.mi.get(size);
                    }
                    while (i4 > ixVar3.ix) {
                        f3 -= this.l.st(i4) + f;
                        i4--;
                    }
                    f3 -= ixVar3.k + f;
                    ixVar3.eb = f3;
                }
            }
        }
        int size2 = this.mi.size();
        float f4 = ixVar.eb;
        int i8 = ixVar.ix;
        int i9 = i8 - 1;
        this.g = i8 == 0 ? f4 : -3.4028235E38f;
        int i10 = st2 - 1;
        this.jf = i8 == i10 ? (ixVar.k + f4) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            ix ixVar7 = this.mi.get(i11);
            while (true) {
                i3 = ixVar7.ix;
                if (i9 <= i3) {
                    break;
                }
                f4 -= this.l.st(i9) + f;
                i9--;
            }
            f4 -= ixVar7.k + f;
            ixVar7.eb = f4;
            if (i3 == 0) {
                this.g = f4;
            }
            i11--;
            i9--;
        }
        float f5 = ixVar.eb + ixVar.k + f;
        int i12 = ixVar.ix + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            ix ixVar8 = this.mi.get(i13);
            while (true) {
                i2 = ixVar8.ix;
                if (i12 >= i2) {
                    break;
                }
                f5 += this.l.st(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.jf = (ixVar8.k + f5) - 1.0f;
            }
            ixVar8.eb = f5;
            f5 += ixVar8.k + f;
            i13++;
            i12++;
        }
        this.f3787a = false;
    }

    public ix st(View view) {
        for (int i = 0; i < this.mi.size(); i++) {
            ix ixVar = this.mi.get(i);
            if (this.l.st(view, ixVar.st)) {
                return ixVar;
            }
        }
        return null;
    }

    private void st(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.mi.isEmpty()) {
            if (!this.t.isFinished()) {
                this.t.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        ix ix2 = ix(this.k);
        int min = (int) ((ix2 != null ? Math.min(ix2.eb, this.jf) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (min != getScrollX()) {
            st(false);
            scrollTo(min, getScrollY());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.an
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L1b:
            if (r7 >= r6) goto L6b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.byazt.ew.ViewPager$l r9 = (com.byazt.ew.ViewPager.l) r9
            boolean r10 = r9.st
            if (r10 == 0) goto L68
            int r9 = r9.ix
            r9 = r9 & 7
            if (r9 == r2) goto L4f
            r10 = 3
            if (r9 == r10) goto L49
            r10 = 5
            if (r9 == r10) goto L39
            r9 = r3
            goto L5c
        L39:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L45:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L5c
        L49:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5c
        L4f:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L45
        L5c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L67
            r8.offsetLeftAndRight(r3)
        L67:
            r3 = r9
        L68:
            int r7 = r7 + 1
            goto L1b
        L6b:
            r12.ix(r13, r14, r15)
            com.byazt.ew.ViewPager$eb r13 = r12.au
            if (r13 == 0) goto L9e
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L7a:
            if (r1 >= r14) goto L9e
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            com.byazt.ew.ViewPager$l r0 = (com.byazt.ew.ViewPager.l) r0
            boolean r0 = r0.st
            if (r0 != 0) goto L9b
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            com.byazt.ew.ViewPager$eb r3 = r12.au
            r3.st(r15, r0)
        L9b:
            int r1 = r1 + 1
            goto L7a
        L9e:
            r12.ja = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ew.ViewPager.st(int, float, int):void");
    }

    private void st(boolean z) {
        boolean z2 = this.tf == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.t.isFinished()) {
                this.t.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.t.getCurrX();
                int currY = this.t.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        k(currX);
                    }
                }
            }
        }
        this.dw = false;
        for (int i = 0; i < this.mi.size(); i++) {
            ix ixVar = this.mi.get(i);
            if (ixVar.l) {
                ixVar.l = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                postOnAnimation(this.n);
            } else {
                this.n.run();
            }
        }
    }

    private boolean st(float f, float f2) {
        if (f >= this.wy || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.wy)) && f2 < 0.0f;
        }
        return true;
    }

    private int st(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.zw || Math.abs(i2) <= this.uh) {
            i += (int) (f + (i >= this.k ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.mi.size() <= 0) {
            return i;
        }
        return Math.max(this.mi.get(0).ix, Math.min(i, this.mi.get(r4.size() - 1).ix));
    }

    private void st(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.j) {
            int i = actionIndex == 0 ? 1 : 0;
            this.y = motionEvent.getX(i);
            this.j = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.yq;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean st(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && st(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    public boolean st(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                if (keyEvent.hasModifiers(2)) {
                    return k();
                }
                return l(17);
            }
            if (keyCode == 22) {
                if (keyEvent.hasModifiers(2)) {
                    return eb();
                }
                return l(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return l(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return l(1);
                }
            }
        }
        return false;
    }

    private Rect st(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
