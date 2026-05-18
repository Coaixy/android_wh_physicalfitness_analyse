package com.byazt.es;

import android.view.View;
import android.view.ViewParent;

@com.byazt.od.st(st = {0, 1, 1395, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public int[] eb;
    public ViewParent ix;
    public boolean k;
    public final View l;
    public ViewParent st;

    public k(View view) {
        this.l = view;
    }

    private ViewParent k(int i) {
        if (i == 0) {
            return this.st;
        }
        if (i != 1) {
            return null;
        }
        return this.ix;
    }

    public boolean ix() {
        return st(0);
    }

    public void l() {
        l(0);
    }

    public void st(boolean z) {
        if (this.k) {
            mi.m(this.l);
        }
        this.k = z;
    }

    public boolean ix(int i) {
        return st(i, 0);
    }

    public void l(int i) {
        ViewParent k = k(i);
        if (k != null) {
            dm.st(k, this.l, i);
            st(i, (ViewParent) null);
        }
    }

    public boolean st() {
        return this.k;
    }

    public boolean st(int i) {
        return k(i) != null;
    }

    public boolean st(int i, int i2) {
        if (st(i2)) {
            return true;
        }
        if (!st()) {
            return false;
        }
        View view = this.l;
        for (ViewParent parent = this.l.getParent(); parent != null; parent = parent.getParent()) {
            if (dm.st(parent, view, this.l, i, i2)) {
                st(i2, parent);
                dm.ix(parent, view, this.l, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public boolean st(int i, int i2, int i3, int i4, int[] iArr) {
        return st(i, i2, i3, i4, iArr, 0);
    }

    public boolean st(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        ViewParent k;
        int i6;
        int i7;
        if (!st() || (k = k(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.l.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        dm.st(k, this.l, i, i2, i3, i4, i5);
        if (iArr != null) {
            this.l.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public boolean st(int i, int i2, int[] iArr, int[] iArr2) {
        return st(i, i2, iArr, iArr2, 0);
    }

    public boolean st(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent k;
        int i4;
        int i5;
        if (!st() || (k = k(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.l.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (this.eb == null) {
                this.eb = new int[2];
            }
            iArr = this.eb;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        dm.st(k, this.l, i, i2, iArr, i3);
        if (iArr2 != null) {
            this.l.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public boolean st(float f, float f2, boolean z) {
        ViewParent k;
        if (!st() || (k = k(0)) == null) {
            return false;
        }
        return dm.st(k, this.l, f, f2, z);
    }

    public boolean st(float f, float f2) {
        ViewParent k;
        if (!st() || (k = k(0)) == null) {
            return false;
        }
        return dm.st(k, this.l, f, f2);
    }

    private void st(int i, ViewParent viewParent) {
        if (i == 0) {
            this.st = viewParent;
        } else {
            if (i != 1) {
                return;
            }
            this.ix = viewParent;
        }
    }
}
