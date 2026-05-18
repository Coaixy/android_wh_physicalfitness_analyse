package com.byazt.lr;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.brl.dm;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1085, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st<E extends ViewGroup> extends l {
    public List<l<View>> st;

    public st(Context context) {
        this(context, null);
    }

    public C0208st dm() {
        return new C0208st(this);
    }

    @Override // com.byazt.lr.l
    public void ix() {
        super.ix();
    }

    @Override // com.byazt.lr.l
    public l l(String str) {
        l<View> re;
        if (!TextUtils.isEmpty(str) && m(str) != null) {
            return this;
        }
        for (l<View> lVar : this.st) {
            if (lVar != null && (re = lVar.re(str)) != null) {
                return re;
            }
        }
        return null;
    }

    public List<l<View>> mi() {
        return this.st;
    }

    public void st(l lVar) {
        if (lVar == null) {
            return;
        }
        this.st.add(lVar);
        View lg = lVar.lg();
        if (lg != null) {
            ((ViewGroup) this.eb).addView(lg);
        }
    }

    public st(Context context, st stVar) {
        super(context, stVar);
        this.st = new ArrayList();
    }

    @Override // com.byazt.lr.l
    public l ix(String str) {
        l<View> eb;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.sl)) {
            return this;
        }
        for (l<View> lVar : this.st) {
            if (lVar != null && (eb = lVar.eb(str)) != null) {
                return eb;
            }
        }
        return null;
    }

    public void st(l lVar, ViewGroup.LayoutParams layoutParams) {
        if (lVar == null) {
            return;
        }
        this.st.add(lVar);
        View lg = lVar.lg();
        if (lg != null) {
            ((ViewGroup) this.eb).addView(lg, layoutParams);
        }
    }

    @Override // com.byazt.lr.l
    public l st(String str) {
        l<View> k;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.v)) {
            return this;
        }
        for (l<View> lVar : this.st) {
            if (lVar != null && (k = lVar.k(str)) != null) {
                return k;
            }
        }
        return null;
    }

    @com.byazt.od.st(st = {0, 1, 1085, 230})
    /* renamed from: com.byazt.lr.st$st, reason: collision with other inner class name */
    public static class C0208st {
        public float ax;
        public st c;
        public float dm;
        public boolean e;
        public float eb;
        public boolean ek;
        public boolean f;
        public boolean g;
        public boolean i;
        public boolean iy;
        public boolean jf;
        public float lg;
        public float m;
        public float mi;
        public boolean p;
        public boolean q;
        public float re;
        public float sl;
        public float t;
        public float v;
        public ViewGroup.LayoutParams x;
        public float st = -2.0f;
        public float ix = -2.0f;
        public float l = 0.0f;
        public float k = 0.0f;

        public C0208st(st stVar) {
            this.c = stVar;
        }

        public void st(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            str.hashCode();
            switch (str) {
                case "paddingLeft":
                    this.v = dm.st(context, str2);
                    this.e = true;
                    break;
                case "minWidth":
                    this.l = dm.st(context, str2);
                    break;
                case "height":
                    if (!TextUtils.equals(str2, "match_parent")) {
                        if (!TextUtils.equals(str2, "wrap_content")) {
                            this.ix = dm.st(context, str2);
                            break;
                        } else {
                            this.ix = -2.0f;
                            break;
                        }
                    } else {
                        this.ix = -1.0f;
                        break;
                    }
                case "margin":
                    this.eb = dm.st(context, str2);
                    break;
                case "marginTop":
                    this.dm = dm.st(context, str2);
                    this.i = true;
                    break;
                case "padding":
                    this.m = dm.st(context, str2);
                    this.ek = true;
                    break;
                case "marginBottom":
                    this.lg = dm.st(context, str2);
                    this.p = true;
                    break;
                case "minHeight":
                    this.k = dm.st(context, str2);
                    break;
                case "paddingTop":
                    this.sl = dm.st(context, str2);
                    this.f = true;
                    break;
                case "width":
                    if (!TextUtils.equals(str2, "match_parent")) {
                        if (!TextUtils.equals(str2, "wrap_content")) {
                            this.st = dm.st(context, str2);
                            break;
                        } else {
                            this.st = -2.0f;
                            break;
                        }
                    } else {
                        this.st = -1.0f;
                        break;
                    }
                case "paddingBottom":
                    this.ax = dm.st(context, str2);
                    this.q = true;
                    break;
                case "paddingRight":
                    this.t = dm.st(context, str2);
                    this.iy = true;
                    break;
                case "marginRight":
                    this.mi = dm.st(context, str2);
                    this.jf = true;
                    break;
                case "marginLeft":
                    this.re = dm.st(context, str2);
                    this.g = true;
                    break;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.st + ", mHeight=" + this.ix + ", mMargin=" + this.eb + ", mMarginLeft=" + this.re + ", mMarginRight=" + this.mi + ", mMarginTop=" + this.dm + ", mMarginBottom=" + this.lg + ", mParams=" + this.x + '}';
        }

        public ViewGroup.LayoutParams st() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.st, (int) this.ix);
            marginLayoutParams.leftMargin = (int) (this.g ? this.re : this.eb);
            marginLayoutParams.rightMargin = (int) (this.jf ? this.mi : this.eb);
            marginLayoutParams.topMargin = (int) (this.i ? this.dm : this.eb);
            marginLayoutParams.bottomMargin = (int) (this.p ? this.lg : this.eb);
            return marginLayoutParams;
        }
    }
}
