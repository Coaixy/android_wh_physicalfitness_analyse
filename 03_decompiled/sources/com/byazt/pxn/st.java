package com.byazt.pxn;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.byazt.brl.dm;
import com.byazt.brl.l;
import com.byazt.gnl.st;
import com.byazt.lr.st;
import com.byazt.me.RoundImageView;
import com.byazt.pvb.mi;
import com.byazt.pxn.YogaLayout;
import com.byazt.ujz.ax;
import com.byazt.ujz.eb;
import com.byazt.ujz.k;
import com.byazt.ujz.m;
import com.byazt.ujz.re;
import com.byazt.ujz.t;

@com.byazt.od.st(st = {0, 1, 261, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.lr.st<YogaLayout> {
    public com.byazt.ujz.st dv;
    public ax hu;
    public re nb;
    public com.byazt.ujz.st od;
    public m qk;
    public eb wd;

    @com.byazt.od.st(st = {0, 1, 261, 230})
    /* renamed from: com.byazt.pxn.st$st, reason: collision with other inner class name */
    public static class C0254st extends st.C0208st {
        public float ab;
        public float by;
        public int dw;
        public float gi;
        public boolean gu;
        public boolean j;
        public int mp;
        public float qj;
        public boolean tp;
        public boolean uh;
        public int ut;
        public int vr;
        public int wy;
        public int y;
        public boolean yq;
        public int z;
        public boolean zw;

        public C0254st(com.byazt.lr.st stVar) {
            super(stVar);
            this.dw = 1;
            this.gi = 0.0f;
            this.qj = 1.0f;
            this.z = com.byazt.ujz.st.AUTO.st();
            this.ab = -1.0f;
            this.wy = t.RELATIVE.st();
        }

        private void k() {
            com.byazt.lr.st stVar = this.c;
            if (stVar instanceof st) {
                if (((st) stVar).px() == eb.ROW && this.c.y() == -2 && this.st == -1.0f && !this.c.gu()) {
                    this.st = -2.0f;
                    this.qj = 1.0f;
                    this.gi = 1.0f;
                    this.j = true;
                    this.ab = -1.0f;
                }
                if (((st) this.c).px() == eb.COLUMN && this.c.vr() == -2 && this.ix == -1.0f && !this.c.gu()) {
                    this.ix = -2.0f;
                    this.qj = 1.0f;
                    this.gi = 1.0f;
                    this.j = true;
                    this.ab = -1.0f;
                }
            }
        }

        @Override // com.byazt.lr.st.C0208st
        /* renamed from: ix, reason: merged with bridge method [inline-methods] */
        public YogaLayout.st st() {
            k();
            YogaLayout.st stVar = new YogaLayout.st((int) this.st, (int) this.ix);
            stVar.sl((int) (this.g ? this.re : this.eb));
            stVar.ax((int) (this.jf ? this.mi : this.eb));
            stVar.v((int) (this.i ? this.dm : this.eb));
            stVar.t((int) (this.p ? this.lg : this.eb));
            stVar.st(this.dw);
            stVar.eb(this.z);
            stVar.ix(this.gi);
            stVar.l(this.qj);
            stVar.e(this.l);
            stVar.iy(this.k);
            if (this.j) {
                stVar.k(this.ab);
            }
            stVar.re(this.wy);
            if (this.yq) {
                stVar.mi(this.mp);
            }
            if (this.uh) {
                stVar.lg(this.y);
            }
            if (this.tp) {
                stVar.dm(this.vr);
            }
            if (this.zw) {
                stVar.m(this.ut);
            }
            if (this.gu && l()) {
                float f = this.by;
                if (f > 0.0f) {
                    stVar.ek(f);
                    stVar.l(0.0f);
                    stVar.ix(0.0f);
                }
            }
            return stVar;
        }

        public boolean l() {
            float f = this.st;
            if (f == -1.0f && this.ix == -1.0f) {
                return false;
            }
            return f == -2.0f || this.ix == -2.0f;
        }

        @Override // com.byazt.lr.st.C0208st
        public String toString() {
            return "LayoutParams{mOrder=" + this.dw + ", mFlexGrow=" + this.gi + ", mFlexShrink=" + this.qj + ", mAlignSelf=" + this.z + ", mFlexBasis=" + this.ab + ", mPosition=" + this.wy + ", mTop=" + this.mp + ", mBottom=" + this.y + ", mLeft=" + this.vr + ", mRight=" + this.ut + '}';
        }

        @Override // com.byazt.lr.st.C0208st
        public void st(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.st(context, str, str2);
            str.hashCode();
            switch (str) {
                case "flexBasis":
                    this.j = true;
                    float st = l.st(str2, -1.0f);
                    this.ab = st;
                    this.ab = dm.st(context, st);
                    break;
                case "bottom":
                    this.uh = true;
                    this.y = (int) dm.st(context, l.st(str2, 0));
                    break;
                case "top":
                    this.yq = true;
                    this.mp = (int) dm.st(context, l.st(str2, 0));
                    break;
                case "left":
                    this.tp = true;
                    this.vr = (int) dm.st(context, l.st(str2, 0));
                    break;
                case "order":
                    this.dw = l.st(str2, 1);
                    break;
                case "ratio":
                    this.gu = true;
                    this.by = l.st(str2, 0.0f);
                    break;
                case "right":
                    this.zw = true;
                    this.ut = (int) dm.st(context, l.st(str2, 0));
                    break;
                case "position":
                    this.wy = t.st(str2).st();
                    break;
                case "flexShrink":
                    this.qj = l.st(str2, 1.0f);
                    break;
                case "flexGrow":
                    this.gi = l.st(str2, 0.0f);
                    break;
                case "alignSelf":
                    this.z = com.byazt.ujz.st.st(str2).st();
                    break;
            }
        }
    }

    public st(Context context) {
        super(context);
        this.wd = eb.ROW;
        this.hu = ax.NO_WRAP;
        this.nb = re.FLEX_START;
        com.byazt.ujz.st stVar = com.byazt.ujz.st.STRETCH;
        this.dv = stVar;
        this.od = stVar;
    }

    @Override // com.byazt.lr.l
    public void dw() {
        ImageView.ScaleType scaleType;
        if (this.tp) {
            mi miVar = this.rh;
            if (miVar != null) {
                miVar.st();
            }
            com.byazt.gnl.eb.st().ix().st(this.lg, this.j, new st.InterfaceC0162st() { // from class: com.byazt.pxn.st.1
                @Override // com.byazt.gnl.st.InterfaceC0162st
                public void st(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (st.this.rh != null) {
                            mi miVar2 = st.this.rh;
                            st stVar = st.this;
                            miVar2.ix(stVar, stVar.j);
                            return;
                        }
                        return;
                    }
                    if (st.this.rh != null) {
                        mi miVar3 = st.this.rh;
                        st stVar2 = st.this;
                        miVar3.st(stVar2, stVar2.j);
                    }
                    final Bitmap st = dm.st(st.this.ix, bitmap, (int) st.this.uh);
                    if (st != null) {
                        dm.st(new Runnable() { // from class: com.byazt.pxn.st.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                st.this.st(new BitmapDrawable(st));
                            }
                        });
                    }
                }
            });
            return;
        }
        mi miVar2 = this.rh;
        if (miVar2 != null) {
            miVar2.st();
        }
        RoundImageView roundImageView = new RoundImageView(this.ix);
        com.byazt.gnl.eb.st().ix().st(this.lg, this.j, roundImageView, this.eb.getWidth(), this.eb.getHeight(), new st.InterfaceC0162st() { // from class: com.byazt.pxn.st.2
            @Override // com.byazt.gnl.st.InterfaceC0162st
            public void st(Bitmap bitmap) {
                if (bitmap == null) {
                    if (st.this.rh != null) {
                        mi miVar3 = st.this.rh;
                        st stVar = st.this;
                        miVar3.ix(stVar, stVar.j);
                        return;
                    }
                    return;
                }
                if (st.this.rh != null) {
                    mi miVar4 = st.this.rh;
                    st stVar2 = st.this;
                    miVar4.st(stVar2, stVar2.j);
                }
            }
        });
        if (!this.zw || (scaleType = this.yq) == ImageView.ScaleType.FIT_XY) {
            roundImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            roundImageView.setScaleType(scaleType);
        }
        roundImageView.setCornerRadius(this.gu);
        YogaLayout.st stVar = new YogaLayout.st(-1, -1);
        stVar.re(t.ABSOLUTE.st());
        stVar.mi(0.0f);
        stVar.dm(0.0f);
        T t = this.eb;
        if (t instanceof YogaLayout) {
            ((YogaLayout) t).addView(roundImageView, 0, stVar);
            st(roundImageView);
        }
    }

    public eb px() {
        return this.wd;
    }

    @Override // com.byazt.lr.l
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public YogaLayout st() {
        YogaLayout yogaLayout = new YogaLayout(this.ix);
        yogaLayout.st(this);
        this.qk = yogaLayout.getYogaNode();
        return yogaLayout;
    }

    @Override // com.byazt.lr.st
    /* renamed from: sp, reason: merged with bridge method [inline-methods] */
    public C0254st dm() {
        return new C0254st(this);
    }

    @Override // com.byazt.lr.st, com.byazt.lr.l
    public void ix() {
        super.ix();
        this.qk.st(this.wd);
        this.qk.st(this.hu);
        this.qk.st(this.nb);
        this.qk.st(this.dv);
        this.qk.l(this.od);
        this.qk.st(true);
    }

    @Override // com.byazt.lr.l
    public void sl() {
        if (this.wy) {
            this.qk.ix(k.ALL, this.dw);
        }
        if (this.mp) {
            this.qk.ix(k.LEFT, this.gi);
        }
        if (this.y) {
            this.qk.ix(k.RIGHT, this.qj);
        }
        if (this.vr) {
            this.qk.ix(k.TOP, this.z);
        }
        if (this.ut) {
            this.qk.ix(k.BOTTOM, this.ab);
        }
    }

    @Override // com.byazt.lr.l
    public void st(Drawable drawable) {
        ImageView.ScaleType scaleType;
        RoundImageView roundImageView = new RoundImageView(this.ix);
        roundImageView.setImageDrawable(drawable);
        if (this.zw && (scaleType = this.yq) != ImageView.ScaleType.FIT_XY) {
            roundImageView.setScaleType(scaleType);
        } else {
            roundImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        roundImageView.setCornerRadius(this.gu);
        YogaLayout.st stVar = new YogaLayout.st(-1, -1);
        stVar.re(t.ABSOLUTE.st());
        stVar.mi(0.0f);
        stVar.dm(0.0f);
        T t = this.eb;
        if (t instanceof YogaLayout) {
            ((YogaLayout) t).addView(roundImageView, 0, stVar);
            st(roundImageView);
        }
    }

    private void st(final RoundImageView roundImageView) {
        this.eb.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.pxn.st.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                m st;
                if (st.this.eb == null || (st = ((YogaLayout) st.this.eb).st(roundImageView)) == null) {
                    return;
                }
                int width = st.this.eb.getWidth();
                st.k(width);
                int height = st.this.eb.getHeight();
                st.re(height);
                roundImageView.setCornerRadius(st.this.gu);
                st.this.eb.requestLayout();
                if (width > 0 || height > 0) {
                    st.this.eb.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    @Override // com.byazt.lr.st
    public void st(com.byazt.lr.l lVar) {
        super.st(lVar);
    }

    @Override // com.byazt.lr.st
    public void st(com.byazt.lr.l lVar, ViewGroup.LayoutParams layoutParams) {
        if (lVar == null) {
            return;
        }
        ((com.byazt.lr.st) this).st.add(lVar);
        View lg = lVar.lg();
        if (lg != null) {
            ((YogaLayout) this.eb).addView(lg, layoutParams);
        }
    }

    @Override // com.byazt.lr.l
    public void st(String str, String str2) {
        super.st(str, str2);
        str.hashCode();
        switch (str) {
            case "alignItems":
                this.dv = com.byazt.ujz.st.st(str2);
                break;
            case "flexDirection":
                this.wd = eb.st(str2);
                break;
            case "alignContent":
                this.od = com.byazt.ujz.st.st(str2);
                break;
            case "flexWrap":
                this.hu = ax.st(str2);
                break;
            case "justifyContent":
                this.nb = re.st(str2);
                break;
        }
    }
}
