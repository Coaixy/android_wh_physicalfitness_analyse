package com.byazt.rl;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.byazt.brl.mi;
import com.byazt.rl.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 289, 1530})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class FlexboxLayout extends ViewGroup implements com.byazt.rl.st {
    public SparseIntArray ax;
    public Drawable dm;
    public List<l> e;
    public int eb;
    public k ek;
    public k.st f;
    public int ix;
    public com.byazt.gnl.k iy;
    public int k;
    public int l;
    public int lg;
    public int m;
    public Drawable mi;
    public int re;
    public int sl;
    public int st;
    public int[] t;
    public int v;

    @com.byazt.od.st(st = {0, 1, 289, 1556})
    public static class st extends ViewGroup.MarginLayoutParams implements ix {
        public static final Parcelable.Creator<st> CREATOR = new Parcelable.Creator<st>() { // from class: com.byazt.rl.FlexboxLayout.st.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public st createFromParcel(Parcel parcel) {
                return new st(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public st[] newArray(int i) {
                return new st[i];
            }
        };
        public int dm;
        public float eb;
        public float ix;
        public int k;
        public float l;
        public int lg;
        public boolean m;
        public int mi;
        public int re;
        public int st;

        public st(st stVar) {
            super((ViewGroup.MarginLayoutParams) stVar);
            this.st = 1;
            this.ix = 0.0f;
            this.l = 0.0f;
            this.k = -1;
            this.eb = -1.0f;
            this.re = -1;
            this.mi = -1;
            this.dm = ViewCompat.MEASURED_SIZE_MASK;
            this.lg = ViewCompat.MEASURED_SIZE_MASK;
            this.st = stVar.st;
            this.ix = stVar.ix;
            this.l = stVar.l;
            this.k = stVar.k;
            this.eb = stVar.eb;
            this.re = stVar.re;
            this.mi = stVar.mi;
            this.dm = stVar.dm;
            this.lg = stVar.lg;
            this.m = stVar.m;
        }

        @Override // com.byazt.rl.ix
        public int ax() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.byazt.rl.ix
        public int dm() {
            return this.mi;
        }

        @Override // com.byazt.rl.ix
        public int e() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.byazt.rl.ix
        public float eb() {
            return this.l;
        }

        @Override // com.byazt.rl.ix
        public int ek() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.byazt.rl.ix
        public int ix() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.byazt.rl.ix
        public float k() {
            return this.ix;
        }

        @Override // com.byazt.rl.ix
        public int l() {
            return this.st;
        }

        @Override // com.byazt.rl.ix
        public int lg() {
            return this.dm;
        }

        @Override // com.byazt.rl.ix
        public int m() {
            return this.lg;
        }

        @Override // com.byazt.rl.ix
        public int mi() {
            return this.re;
        }

        @Override // com.byazt.rl.ix
        public int re() {
            return this.k;
        }

        @Override // com.byazt.rl.ix
        public float sl() {
            return this.eb;
        }

        @Override // com.byazt.rl.ix
        public int st() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.byazt.rl.ix
        public int t() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.byazt.rl.ix
        public boolean v() {
            return this.m;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.st);
            parcel.writeFloat(this.ix);
            parcel.writeFloat(this.l);
            parcel.writeInt(this.k);
            parcel.writeFloat(this.eb);
            parcel.writeInt(this.re);
            parcel.writeInt(this.mi);
            parcel.writeInt(this.dm);
            parcel.writeInt(this.lg);
            parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public void ix(float f) {
            this.l = f;
        }

        public void k(int i) {
            this.k = i;
        }

        public void l(int i) {
            this.st = i;
        }

        public void st(float f) {
            this.ix = f;
        }

        @Override // com.byazt.rl.ix
        public void ix(int i) {
            this.mi = i;
        }

        public void l(float f) {
            this.eb = f;
        }

        @Override // com.byazt.rl.ix
        public void st(int i) {
            this.re = i;
        }

        public st(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.st = 1;
            this.ix = 0.0f;
            this.l = 0.0f;
            this.k = -1;
            this.eb = -1.0f;
            this.re = -1;
            this.mi = -1;
            this.dm = ViewCompat.MEASURED_SIZE_MASK;
            this.lg = ViewCompat.MEASURED_SIZE_MASK;
        }

        public st(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.st = 1;
            this.ix = 0.0f;
            this.l = 0.0f;
            this.k = -1;
            this.eb = -1.0f;
            this.re = -1;
            this.mi = -1;
            this.dm = ViewCompat.MEASURED_SIZE_MASK;
            this.lg = ViewCompat.MEASURED_SIZE_MASK;
        }

        public st(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.st = 1;
            this.ix = 0.0f;
            this.l = 0.0f;
            this.k = -1;
            this.eb = -1.0f;
            this.re = -1;
            this.mi = -1;
            this.dm = ViewCompat.MEASURED_SIZE_MASK;
            this.lg = ViewCompat.MEASURED_SIZE_MASK;
        }

        public st(Parcel parcel) {
            super(0, 0);
            this.st = 1;
            this.ix = 0.0f;
            this.l = 0.0f;
            this.k = -1;
            this.eb = -1.0f;
            this.re = -1;
            this.mi = -1;
            this.dm = ViewCompat.MEASURED_SIZE_MASK;
            this.lg = ViewCompat.MEASURED_SIZE_MASK;
            this.st = parcel.readInt();
            this.ix = parcel.readFloat();
            this.l = parcel.readFloat();
            this.k = parcel.readInt();
            this.eb = parcel.readFloat();
            this.re = parcel.readInt();
            this.mi = parcel.readInt();
            this.dm = parcel.readInt();
            this.lg = parcel.readInt();
            this.m = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayout(Context context) {
        super(context, null);
        this.re = -1;
        this.ek = new k(this);
        this.e = new ArrayList();
        this.f = new k.st();
    }

    private boolean eb(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View l = l(i - i3);
            if (l != null && l.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private boolean k(int i, int i2) {
        return eb(i, i2) ? st() ? (this.m & 1) != 0 : (this.lg & 1) != 0 : st() ? (this.m & 2) != 0 : (this.lg & 2) != 0;
    }

    private boolean re(int i) {
        if (i >= 0 && i < this.e.size()) {
            for (int i2 = i + 1; i2 < this.e.size(); i2++) {
                if (this.e.get(i2).ix() > 0) {
                    return false;
                }
            }
            if (st()) {
                return (this.lg & 4) != 0;
            }
            if ((this.m & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.ax == null) {
            this.ax = new SparseIntArray(getChildCount());
        }
        this.t = this.ek.st(view, i, layoutParams, this.ax);
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof st;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof st ? new st((st) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new st((ViewGroup.MarginLayoutParams) layoutParams) : new st(layoutParams);
    }

    @Override // com.byazt.rl.st
    public int getAlignContent() {
        return this.eb;
    }

    @Override // com.byazt.rl.st
    public int getAlignItems() {
        return this.k;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.mi;
    }

    public Drawable getDividerDrawableVertical() {
        return this.dm;
    }

    @Override // com.byazt.rl.st
    public int getFlexDirection() {
        return this.st;
    }

    @Override // com.byazt.rl.st
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<l> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.e.size());
        for (l lVar : this.e) {
            if (lVar.ix() != 0) {
                arrayList.add(lVar);
            }
        }
        return arrayList;
    }

    @Override // com.byazt.rl.st
    public List<l> getFlexLinesInternal() {
        return this.e;
    }

    @Override // com.byazt.rl.st
    public int getFlexWrap() {
        return this.ix;
    }

    public int getJustifyContent() {
        return this.l;
    }

    @Override // com.byazt.rl.st
    public int getLargestMainSize() {
        Iterator<l> it = this.e.iterator();
        int i = Integer.MIN_VALUE;
        while (it.hasNext()) {
            i = Math.max(i, it.next().eb);
        }
        return i;
    }

    @Override // com.byazt.rl.st
    public int getMaxLine() {
        return this.re;
    }

    public int getShowDividerHorizontal() {
        return this.lg;
    }

    public int getShowDividerVertical() {
        return this.m;
    }

    @Override // com.byazt.rl.st
    public int getSumOfCrossSize() {
        int size = this.e.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            l lVar = this.e.get(i2);
            if (k(i2)) {
                i += st() ? this.v : this.sl;
            }
            if (re(i2)) {
                i += st() ? this.v : this.sl;
            }
            i += lVar.mi;
        }
        return i;
    }

    @Override // com.byazt.rl.st
    public View ix(int i) {
        return l(i);
    }

    public View l(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.t;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.byazt.gnl.k kVar = this.iy;
        if (kVar != null) {
            kVar.eb();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.byazt.gnl.k kVar = this.iy;
        if (kVar != null) {
            kVar.re();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.dm == null && this.mi == null) {
            return;
        }
        if (this.lg == 0 && this.m == 0) {
            return;
        }
        int st2 = mi.st(this);
        int i = this.st;
        if (i == 0) {
            st(canvas, st2 == 1, this.ix == 2);
            return;
        }
        if (i == 1) {
            st(canvas, st2 != 1, this.ix == 2);
            return;
        }
        if (i == 2) {
            boolean z = st2 == 1;
            if (this.ix == 2) {
                z = !z;
            }
            ix(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = st2 == 1;
        if (this.ix == 2) {
            z2 = !z2;
        }
        ix(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        com.byazt.gnl.k kVar = this.iy;
        if (kVar != null) {
            kVar.k();
        }
        int st2 = mi.st(this);
        int i5 = this.st;
        if (i5 == 0) {
            st(st2 == 1, i, i2, i3, i4);
        } else if (i5 == 1) {
            st(st2 != 1, i, i2, i3, i4);
        } else if (i5 == 2) {
            z2 = st2 == 1;
            st(this.ix == 2 ? !z2 : z2, false, i, i2, i3, i4);
        } else {
            if (i5 != 3) {
                throw new IllegalStateException("Invalid flex direction is set: " + this.st);
            }
            z2 = st2 == 1;
            st(this.ix == 2 ? !z2 : z2, true, i, i2, i3, i4);
        }
        com.byazt.gnl.k kVar2 = this.iy;
        if (kVar2 != null) {
            kVar2.st(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        com.byazt.gnl.k kVar = this.iy;
        if (kVar != null) {
            int[] st2 = kVar.st(i, i2);
            st(st2[0], st2[1]);
        } else {
            st(i, i2);
        }
        com.byazt.gnl.k kVar2 = this.iy;
        if (kVar2 != null) {
            kVar2.l();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.byazt.gnl.k kVar = this.iy;
        if (kVar != null) {
            kVar.ix(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        com.byazt.gnl.k kVar = this.iy;
        if (kVar != null) {
            kVar.st(z);
        }
    }

    public void setAlignContent(int i) {
        if (this.eb != i) {
            this.eb = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.k != i) {
            this.k = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.mi) {
            return;
        }
        this.mi = drawable;
        if (drawable != null) {
            this.v = drawable.getIntrinsicHeight();
        } else {
            this.v = 0;
        }
        ix();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.dm) {
            return;
        }
        this.dm = drawable;
        if (drawable != null) {
            this.sl = drawable.getIntrinsicWidth();
        } else {
            this.sl = 0;
        }
        ix();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.st != i) {
            this.st = i;
            requestLayout();
        }
    }

    @Override // com.byazt.rl.st
    public void setFlexLines(List<l> list) {
        this.e = list;
    }

    public void setFlexWrap(int i) {
        if (this.ix != i) {
            this.ix = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.l != i) {
            this.l = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.re != i) {
            this.re = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.lg) {
            this.lg = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.m) {
            this.m = i;
            requestLayout();
        }
    }

    @Override // com.byazt.rl.st
    public int st(View view) {
        return 0;
    }

    private void ix(int i, int i2) {
        this.e.clear();
        this.f.st();
        this.ek.st(this.f, i, i2);
        this.e = this.f.st;
        this.ek.st(i, i2);
        if (this.k == 3) {
            for (l lVar : this.e) {
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < lVar.dm; i4++) {
                    View l = l(lVar.ek + i4);
                    if (l != null && l.getVisibility() != 8) {
                        st stVar = (st) l.getLayoutParams();
                        i3 = this.ix != 2 ? Math.max(i3, l.getMeasuredHeight() + Math.max(lVar.sl - l.getBaseline(), ((ViewGroup.MarginLayoutParams) stVar).topMargin) + ((ViewGroup.MarginLayoutParams) stVar).bottomMargin) : Math.max(i3, l.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) stVar).topMargin + Math.max((lVar.sl - l.getMeasuredHeight()) + l.getBaseline(), ((ViewGroup.MarginLayoutParams) stVar).bottomMargin));
                    }
                }
                lVar.mi = i3;
            }
        }
        this.ek.ix(i, i2, getPaddingTop() + getPaddingBottom());
        this.ek.st();
        st(this.st, i, i2, this.f.ix);
    }

    private void st(int i, int i2) {
        if (this.ax == null) {
            this.ax = new SparseIntArray(getChildCount());
        }
        if (this.ek.ix(this.ax)) {
            this.t = this.ek.st(this.ax);
        }
        int i3 = this.st;
        if (i3 == 0 || i3 == 1) {
            ix(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            l(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.st);
        }
    }

    private boolean eb(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.e.get(i2).ix() > 0) {
                return false;
            }
        }
        return true;
    }

    private void l(int i, int i2) {
        this.e.clear();
        this.f.st();
        this.ek.ix(this.f, i, i2);
        this.e = this.f.st;
        this.ek.st(i, i2);
        this.ek.ix(i, i2, getPaddingLeft() + getPaddingRight());
        this.ek.st();
        st(this.st, i, i2, this.f.ix);
    }

    private boolean k(int i) {
        if (i >= 0 && i < this.e.size()) {
            if (eb(i)) {
                return st() ? (this.lg & 1) != 0 : (this.m & 1) != 0;
            }
            if (st()) {
                return (this.lg & 2) != 0;
            }
            if ((this.m & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.rl.st
    public View st(int i) {
        return getChildAt(i);
    }

    private void st(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int resolveSizeAndState;
        int resolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i)));
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            resolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            resolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            resolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            resolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            resolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            resolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(resolveSizeAndState, resolveSizeAndState2);
    }

    private void ix(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top2;
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.e.size();
        for (int i3 = 0; i3 < size; i3++) {
            l lVar = this.e.get(i3);
            for (int i4 = 0; i4 < lVar.dm; i4++) {
                int i5 = lVar.ek + i4;
                View l = l(i5);
                if (l != null && l.getVisibility() != 8) {
                    st stVar = (st) l.getLayoutParams();
                    if (k(i5, i4)) {
                        if (z2) {
                            top2 = l.getBottom() + ((ViewGroup.MarginLayoutParams) stVar).bottomMargin;
                        } else {
                            top2 = (l.getTop() - ((ViewGroup.MarginLayoutParams) stVar).topMargin) - this.v;
                        }
                        ix(canvas, lVar.st, top2, lVar.mi);
                    }
                    if (i4 == lVar.dm - 1 && (this.lg & 4) > 0) {
                        if (z2) {
                            bottom = (l.getTop() - ((ViewGroup.MarginLayoutParams) stVar).topMargin) - this.v;
                        } else {
                            bottom = l.getBottom() + ((ViewGroup.MarginLayoutParams) stVar).bottomMargin;
                        }
                        ix(canvas, lVar.st, bottom, lVar.mi);
                    }
                }
            }
            if (k(i3)) {
                if (z) {
                    i2 = lVar.l;
                } else {
                    i2 = lVar.st - this.sl;
                }
                st(canvas, i2, paddingTop, max);
            }
            if (re(i3) && (this.m & 4) > 0) {
                if (z) {
                    i = lVar.st - this.sl;
                } else {
                    i = lVar.l;
                }
                st(canvas, i, paddingTop, max);
            }
        }
    }

    @Override // com.byazt.rl.st
    public boolean st() {
        int i = this.st;
        return i == 0 || i == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.rl.FlexboxLayout.st(boolean, int, int, int, int):void");
    }

    private void ix(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.mi;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.v + i2);
        this.mi.draw(canvas);
    }

    @Override // com.byazt.rl.st
    public int ix(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    private void ix() {
        if (this.mi == null && this.dm == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.rl.FlexboxLayout.st(boolean, boolean, int, int, int, int):void");
    }

    private void st(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.e.size();
        for (int i3 = 0; i3 < size; i3++) {
            l lVar = this.e.get(i3);
            for (int i4 = 0; i4 < lVar.dm; i4++) {
                int i5 = lVar.ek + i4;
                View l = l(i5);
                if (l != null && l.getVisibility() != 8) {
                    st stVar = (st) l.getLayoutParams();
                    if (k(i5, i4)) {
                        if (z) {
                            left = l.getRight() + ((ViewGroup.MarginLayoutParams) stVar).rightMargin;
                        } else {
                            left = (l.getLeft() - ((ViewGroup.MarginLayoutParams) stVar).leftMargin) - this.sl;
                        }
                        st(canvas, left, lVar.ix, lVar.mi);
                    }
                    if (i4 == lVar.dm - 1 && (this.m & 4) > 0) {
                        if (z) {
                            right = (l.getLeft() - ((ViewGroup.MarginLayoutParams) stVar).leftMargin) - this.sl;
                        } else {
                            right = l.getRight() + ((ViewGroup.MarginLayoutParams) stVar).rightMargin;
                        }
                        st(canvas, right, lVar.ix, lVar.mi);
                    }
                }
            }
            if (k(i3)) {
                if (z2) {
                    i2 = lVar.k;
                } else {
                    i2 = lVar.ix - this.v;
                }
                ix(canvas, paddingLeft, i2, max);
            }
            if (re(i3) && (this.lg & 4) > 0) {
                if (z2) {
                    i = lVar.ix - this.v;
                } else {
                    i = lVar.k;
                }
                ix(canvas, paddingLeft, i, max);
            }
        }
    }

    private void st(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.dm;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.sl + i, i3 + i2);
        this.dm.draw(canvas);
    }

    @Override // com.byazt.rl.st
    public int st(View view, int i, int i2) {
        int i3;
        int i4;
        if (st()) {
            i3 = k(i, i2) ? this.sl : 0;
            if ((this.m & 4) <= 0) {
                return i3;
            }
            i4 = this.sl;
        } else {
            i3 = k(i, i2) ? this.v : 0;
            if ((this.lg & 4) <= 0) {
                return i3;
            }
            i4 = this.v;
        }
        return i3 + i4;
    }

    @Override // com.byazt.rl.st
    public void st(l lVar) {
        if (st()) {
            if ((this.m & 4) > 0) {
                int i = lVar.eb;
                int i2 = this.sl;
                lVar.eb = i + i2;
                lVar.re += i2;
                return;
            }
            return;
        }
        if ((this.lg & 4) > 0) {
            int i3 = lVar.eb;
            int i4 = this.v;
            lVar.eb = i3 + i4;
            lVar.re += i4;
        }
    }

    @Override // com.byazt.rl.st
    public int st(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.byazt.rl.st
    public void st(View view, int i, int i2, l lVar) {
        if (k(i, i2)) {
            if (st()) {
                int i3 = lVar.eb;
                int i4 = this.sl;
                lVar.eb = i3 + i4;
                lVar.re += i4;
                return;
            }
            int i5 = lVar.eb;
            int i6 = this.v;
            lVar.eb = i5 + i6;
            lVar.re += i6;
        }
    }

    public void st(com.byazt.lr.l lVar) {
        this.iy = lVar;
    }
}
