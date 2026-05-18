package com.byazt.pxn;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.gnl.k;
import com.byazt.iwb.dm;
import com.byazt.iwb.mi;
import com.byazt.ujz.ax;
import com.byazt.ujz.eb;
import com.byazt.ujz.l;
import com.byazt.ujz.lg;
import com.byazt.ujz.m;
import com.byazt.ujz.re;
import com.byazt.ujz.t;
import com.byazt.ujz.v;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 261, 262})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class YogaLayout extends ViewGroup implements com.byazt.lr.ix, mi {
    public final m ix;
    public dm k;
    public k l;
    public final Map<View, m> st;

    public YogaLayout(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m st2;
        this.ix.st((com.byazt.ujz.mi) null);
        if (view instanceof VirtualYogaLayout) {
            VirtualYogaLayout virtualYogaLayout = (VirtualYogaLayout) view;
            virtualYogaLayout.st(this);
            m yogaNode = virtualYogaLayout.getYogaNode();
            m mVar = this.ix;
            mVar.st(yogaNode, mVar.st());
            return;
        }
        super.addView(view, i, layoutParams);
        if (this.st.containsKey(view)) {
            return;
        }
        if (view instanceof YogaLayout) {
            st2 = ((YogaLayout) view).getYogaNode();
        } else {
            st2 = this.st.containsKey(view) ? this.st.get(view) : v.st();
            st2.st(view);
            st2.st((com.byazt.ujz.mi) new ix());
        }
        st((st) view.getLayoutParams(), st2, view);
        this.st.put(view, st2);
        if (view.getVisibility() == 8) {
            view.setTag(151060224, Integer.valueOf(this.ix.st()));
        } else {
            m mVar2 = this.ix;
            mVar2.st(st2, mVar2.st());
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof st;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        k kVar = this.l;
        if (kVar != null) {
            kVar.ix(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new st(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new st(layoutParams);
    }

    public float getBorderRadius() {
        return this.k.st();
    }

    @Override // com.byazt.iwb.mi
    public float getRipple() {
        return this.k.getRipple();
    }

    @Override // com.byazt.iwb.mi
    public float getRubIn() {
        return this.k.getRubIn();
    }

    @Override // com.byazt.iwb.mi
    public float getShine() {
        return this.k.getShine();
    }

    @Override // com.byazt.iwb.mi
    public float getStretch() {
        return this.k.getStretch();
    }

    public m getYogaNode() {
        return this.ix;
    }

    @Override // com.byazt.lr.ix
    public void ix(int i) {
        m mVar = this.ix;
        if (mVar != null) {
            ix(mVar, i);
            requestLayout();
        }
    }

    public void k(View view, int i) {
        int st2;
        view.setVisibility(i);
        try {
            m mVar = this.st.get(view);
            Object tag = view.getTag(151060224);
            if (i != 0) {
                if (i != 8 || (st2 = this.ix.st(mVar)) == -1) {
                    return;
                }
                this.ix.ix(st2);
                view.setTag(151060224, Integer.valueOf(st2));
                st(this.ix);
                return;
            }
            if (tag == null || this.ix.st(mVar) != -1) {
                return;
            }
            int intValue = ((Integer) tag).intValue();
            if (intValue < this.ix.st()) {
                this.ix.st(this.st.get(view), intValue);
            } else {
                this.ix.st(this.st.get(view), this.ix.st());
            }
            st(this.ix);
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.lr.ix
    public void l(View view, int i) {
        k(view, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k kVar = this.l;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.l;
        if (kVar != null) {
            kVar.re();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k kVar = this.l;
        if (kVar != null) {
            kVar.st(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        k kVar = this.l;
        if (kVar != null) {
            kVar.k();
        }
        if (!(getParent() instanceof YogaLayout)) {
            st(View.MeasureSpec.makeMeasureSpec(i3 - i, 1073741824), View.MeasureSpec.makeMeasureSpec(i4 - i2, 1073741824));
        }
        st(this.ix, 0.0f, 0.0f);
        k kVar2 = this.l;
        if (kVar2 != null) {
            kVar2.st(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!(getParent() instanceof YogaLayout)) {
            st(i, i2);
        }
        k kVar = this.l;
        if (kVar != null) {
            int[] st2 = kVar.st(i, i2);
            setMeasuredDimension(st2[0], st2[1]);
        } else {
            setMeasuredDimension(Math.round(this.ix.dm()), Math.round(this.ix.lg()));
        }
        k kVar2 = this.l;
        if (kVar2 != null) {
            kVar2.l();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        k kVar = this.l;
        if (kVar != null) {
            kVar.ix(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        k kVar = this.l;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            st(getChildAt(i), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            st(getChildAt(i), true);
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        st(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        st(getChildAt(i), false);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        st(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            st(getChildAt(i3), false);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            st(getChildAt(i3), true);
        }
        super.removeViewsInLayout(i, i2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.k.st(i);
    }

    public void setBorderRadius(float f) {
        this.k.st(f);
    }

    public void setRipple(float f) {
        dm dmVar = this.k;
        if (dmVar != null) {
            dmVar.ix(f);
        }
    }

    public void setRubIn(float f) {
        dm dmVar = this.k;
        if (dmVar != null) {
            dmVar.eb(f);
        }
    }

    public void setShine(float f) {
        dm dmVar = this.k;
        if (dmVar != null) {
            dmVar.l(f);
        }
    }

    public void setStretch(float f) {
        dm dmVar = this.k;
        if (dmVar != null) {
            dmVar.k(f);
        }
    }

    public m st(View view) {
        return this.st.get(view);
    }

    public YogaLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = new dm(this);
        m st2 = v.st();
        this.ix = st2;
        this.st = new HashMap();
        st2.st(this);
        st2.st((com.byazt.ujz.mi) new ix());
        st((st) generateDefaultLayoutParams(), st2, this);
    }

    @Override // com.byazt.lr.ix
    public void st(int i) {
        m mVar = this.ix;
        if (mVar != null) {
            st(mVar, i);
            requestLayout();
        }
    }

    @Override // com.byazt.lr.ix
    public void ix(View view, int i) {
        m st2;
        if (view == null || (st2 = st(view)) == null) {
            return;
        }
        ix(st2, i);
        view.requestLayout();
    }

    @Override // com.byazt.lr.ix
    public void st(View view, int i) {
        m st2;
        if (view == null || (st2 = st(view)) == null) {
            return;
        }
        st(st2, i);
        view.requestLayout();
    }

    private void ix(m mVar, int i) {
        if (i == -1) {
            mVar.mi(100.0f);
        } else if (i == -2) {
            mVar.eb();
        } else {
            mVar.re(i);
        }
    }

    private void st(m mVar, int i) {
        if (i == -1) {
            mVar.eb(100.0f);
        } else if (i == -2) {
            mVar.k();
        } else {
            mVar.k(i);
        }
    }

    @com.byazt.od.st(st = {0, 1, 261, 2193})
    public static class ix implements com.byazt.ujz.mi {
        @Override // com.byazt.ujz.mi
        public long st(m mVar, float f, com.byazt.ujz.dm dmVar, float f2, com.byazt.ujz.dm dmVar2) {
            View view = (View) mVar.m();
            if (view == null || (view instanceof YogaLayout)) {
                return lg.st(0, 0);
            }
            view.measure(View.MeasureSpec.makeMeasureSpec((int) f, st(dmVar)), View.MeasureSpec.makeMeasureSpec((int) f2, st(dmVar2)));
            return lg.st(view.getMeasuredWidth(), view.getMeasuredHeight());
        }

        private int st(com.byazt.ujz.dm dmVar) {
            if (dmVar == com.byazt.ujz.dm.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return dmVar == com.byazt.ujz.dm.EXACTLY ? 1073741824 : 0;
        }
    }

    @com.byazt.od.st(st = {0, 1, 261, 2135})
    public static class st extends ViewGroup.LayoutParams {
        public float ax;
        public float dm;
        public float e;
        public float eb;
        public float ek;
        public float f;
        public SparseArray<String> ix;
        public float iy;
        public float k;
        public float l;
        public float lg;
        public float m;
        public float mi;
        public float q;
        public float re;
        public float sl;
        public SparseArray<Float> st;
        public float t;
        public float v;

        public st(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof st) {
                st stVar = (st) layoutParams;
                this.st = stVar.st.clone();
                this.ix = stVar.ix.clone();
                return;
            }
            this.st = new SparseArray<>();
            this.ix = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.st.put(15, Float.valueOf(((ViewGroup.LayoutParams) this).width));
            }
            if (layoutParams.height >= 0) {
                this.st.put(16, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            }
        }

        public void ax(float f) {
            this.re = f;
            this.st.put(20, Float.valueOf(f));
        }

        public void dm(float f) {
            this.ax = f;
            this.st.put(11, Float.valueOf(f));
        }

        public void e(float f) {
            this.f = f;
            this.st.put(27, Float.valueOf(f));
        }

        public void eb(float f) {
            this.v = f;
            this.st.put(9, Float.valueOf(f));
        }

        public void ek(float f) {
            this.iy = f;
            this.st.put(25, Float.valueOf(f));
        }

        public void ix(float f) {
            this.dm = f;
            this.st.put(6, Float.valueOf(f));
        }

        public void iy(float f) {
            this.q = f;
            this.st.put(28, Float.valueOf(f));
        }

        public void k(float f) {
            this.m = f;
            this.st.put(8, Float.valueOf(f));
        }

        public void l(float f) {
            this.lg = f;
            this.st.put(7, Float.valueOf(f));
        }

        public void lg(float f) {
            this.ek = f;
            this.st.put(12, Float.valueOf(f));
        }

        public void m(float f) {
            this.e = f;
            this.st.put(13, Float.valueOf(f));
        }

        public void mi(float f) {
            this.t = f;
            this.st.put(10, Float.valueOf(f));
        }

        public void re(float f) {
            this.sl = f;
            this.st.put(14, Float.valueOf(f));
        }

        public void sl(float f) {
            this.k = f;
            this.st.put(18, Float.valueOf(f));
        }

        public void st(float f) {
            this.mi = f;
            this.st.put(5, Float.valueOf(f));
        }

        public void t(float f) {
            this.eb = f;
            this.st.put(19, Float.valueOf(f));
        }

        public void v(float f) {
            this.l = f;
            this.st.put(17, Float.valueOf(f));
        }

        public st(int i, int i2) {
            super(i, i2);
            this.st = new SparseArray<>();
            this.ix = new SparseArray<>();
            if (i == -2 || i == -1 || i >= 0) {
                this.st.put(15, Float.valueOf(i));
            }
            if (i2 == -2 || i2 == -1 || i2 >= 0) {
                this.st.put(16, Float.valueOf(i2));
            }
        }
    }

    private void st(m mVar) {
        if (mVar.ix() != null) {
            st(mVar.ix());
        } else {
            mVar.st(Float.NaN, Float.NaN);
        }
    }

    public void st(View view, m mVar) {
        this.st.put(view, mVar);
        addView(view);
    }

    private void st(View view, boolean z) {
        m mVar = this.st.get(view);
        if (mVar == null) {
            return;
        }
        m ix2 = mVar.ix();
        int i = 0;
        while (true) {
            if (i >= ix2.st()) {
                break;
            }
            if (ix2.st(i).equals(mVar)) {
                ix2.ix(i);
                break;
            }
            i++;
        }
        mVar.st((Object) null);
        this.st.remove(view);
        if (z) {
            this.ix.st(Float.NaN, Float.NaN);
        }
    }

    private void st(m mVar, float f, float f2) {
        View view = (View) mVar.m();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int round = Math.round(mVar.re() + f);
            int round2 = Math.round(mVar.mi() + f2);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(mVar.dm()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(mVar.lg()), 1073741824));
            view.layout(round, round2, view.getMeasuredWidth() + round, view.getMeasuredHeight() + round2);
        }
        int st2 = mVar.st();
        for (int i = 0; i < st2; i++) {
            if (equals(view)) {
                st(mVar.st(i), f, f2);
            } else if (!(view instanceof YogaLayout)) {
                st(mVar.st(i), mVar.re() + f, mVar.mi() + f2);
            }
        }
    }

    private void st(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == 1073741824) {
            this.ix.re(size2);
        }
        if (mode == 1073741824) {
            this.ix.k(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.ix.v(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.ix.m(size);
        }
        this.ix.st(Float.NaN, Float.NaN);
    }

    public static void st(st stVar, m mVar, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            mVar.st(l.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            if (background.getPadding(new Rect())) {
                mVar.ix(com.byazt.ujz.k.LEFT, r0.left);
                mVar.ix(com.byazt.ujz.k.TOP, r0.top);
                mVar.ix(com.byazt.ujz.k.RIGHT, r0.right);
                mVar.ix(com.byazt.ujz.k.BOTTOM, r0.bottom);
            }
        }
        for (int i = 0; i < stVar.st.size(); i++) {
            int keyAt = stVar.st.keyAt(i);
            float floatValue = stVar.st.valueAt(i).floatValue();
            if (keyAt == 4) {
                mVar.l(com.byazt.ujz.st.st(Math.round(floatValue)));
            } else if (keyAt == 0) {
                mVar.st(com.byazt.ujz.st.st(Math.round(floatValue)));
            } else if (keyAt == 9) {
                mVar.ix(com.byazt.ujz.st.st(Math.round(floatValue)));
            } else if (keyAt == 25) {
                mVar.sl(floatValue);
            } else if (keyAt == 8) {
                if (floatValue < 0.0f) {
                    mVar.l();
                } else {
                    mVar.l(floatValue);
                }
            } else if (keyAt == 1) {
                mVar.st(eb.st(Math.round(floatValue)));
            } else if (keyAt == 6) {
                mVar.st(floatValue);
            } else if (keyAt == 7) {
                mVar.ix(floatValue);
            } else if (keyAt == 16) {
                if (floatValue == -1.0f) {
                    mVar.mi(100.0f);
                } else if (floatValue == -2.0f) {
                    mVar.eb();
                } else {
                    mVar.re(floatValue);
                }
            } else if (keyAt == 18) {
                mVar.st(com.byazt.ujz.k.LEFT, floatValue);
            } else if (keyAt == 3) {
                mVar.st(re.st(Math.round(floatValue)));
            } else if (keyAt == 17) {
                mVar.st(com.byazt.ujz.k.TOP, floatValue);
            } else if (keyAt == 20) {
                mVar.st(com.byazt.ujz.k.RIGHT, floatValue);
            } else if (keyAt == 19) {
                mVar.st(com.byazt.ujz.k.BOTTOM, floatValue);
            } else if (keyAt == 28) {
                mVar.lg(floatValue);
            } else if (keyAt == 27) {
                mVar.dm(floatValue);
            } else if (keyAt == 22) {
                mVar.ix(com.byazt.ujz.k.LEFT, floatValue);
            } else if (keyAt == 21) {
                mVar.ix(com.byazt.ujz.k.TOP, floatValue);
            } else if (keyAt == 24) {
                mVar.ix(com.byazt.ujz.k.RIGHT, floatValue);
            } else if (keyAt == 23) {
                mVar.ix(com.byazt.ujz.k.BOTTOM, floatValue);
            } else if (keyAt == 11) {
                mVar.l(com.byazt.ujz.k.LEFT, floatValue);
            } else if (keyAt == 10) {
                mVar.l(com.byazt.ujz.k.TOP, floatValue);
            } else if (keyAt == 13) {
                mVar.l(com.byazt.ujz.k.RIGHT, floatValue);
            } else if (keyAt == 12) {
                mVar.l(com.byazt.ujz.k.BOTTOM, floatValue);
            } else if (keyAt == 14) {
                mVar.st(t.st(Math.round(floatValue)));
            } else if (keyAt == 15) {
                if (floatValue == -1.0f) {
                    mVar.eb(100.0f);
                } else if (floatValue == -2.0f) {
                    mVar.k();
                } else {
                    mVar.k(floatValue);
                }
            } else if (keyAt == 2) {
                mVar.st(ax.st(Math.round(floatValue)));
            }
        }
    }

    public void st(com.byazt.lr.l lVar) {
        this.l = lVar;
    }
}
