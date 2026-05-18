package com.byazt.gj;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.byazt.gj.dm;
import com.byazt.kx.dm;
import com.byazt.pva.e;
import com.byazt.pva.st;
import com.byazt.ya.lg;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 28, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class l implements st.InterfaceC0251st, com.byazt.tj.eb {
    public boolean ab;
    public final Paint ax;
    public l c;
    public boolean dm;
    public l dw;
    public final Paint e;
    public float eb;
    public final Paint ek;
    public final RectF f;
    public final RectF g;
    public List<l> gi;
    public final String i;
    public final com.byazt.ya.dm ix;
    public final RectF iy;
    public final RectF jf;
    public final e k;
    public final dm l;
    public final Matrix mp;
    public com.byazt.pva.dm p;
    public final RectF q;
    public final List<com.byazt.pva.st<?, ?>> qj;
    public BlurMaskFilter re;
    public final Matrix st;
    public final Paint t;
    public Paint wy;
    public com.byazt.pva.k x;
    public float y;
    public boolean z;
    public final Handler mi = new Handler(Looper.getMainLooper());
    public final Path lg = new Path();
    public final Matrix m = new Matrix();
    public final Matrix v = new Matrix();
    public final Paint sl = new com.byazt.fr.st(1);

    @com.byazt.od.st(st = {0, 1, 28, 47})
    /* renamed from: com.byazt.gj.l$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] ix;
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[dm.st.values().length];
            ix = iArr;
            try {
                iArr[dm.st.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ix[dm.st.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ix[dm.st.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ix[dm.st.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[dm.st.values().length];
            st = iArr2;
            try {
                iArr2[dm.st.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                st[dm.st.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                st[dm.st.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                st[dm.st.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                st[dm.st.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                st[dm.st.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                st[dm.st.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public l(com.byazt.ya.dm dmVar, dm dmVar2) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.t = new com.byazt.fr.st(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.ax = new com.byazt.fr.st(1, mode2);
        com.byazt.fr.st stVar = new com.byazt.fr.st(1);
        this.ek = stVar;
        this.e = new com.byazt.fr.st(PorterDuff.Mode.CLEAR);
        this.iy = new RectF();
        this.f = new RectF();
        this.q = new RectF();
        this.g = new RectF();
        this.jf = new RectF();
        this.st = new Matrix();
        this.qj = new ArrayList();
        this.z = true;
        this.eb = 0.0f;
        this.mp = new Matrix();
        this.y = 1.0f;
        this.ix = dmVar;
        this.l = dmVar2;
        this.i = dmVar2.re() + "#draw";
        if (dmVar2.sl() == dm.ix.INVERT) {
            stVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            stVar.setXfermode(new PorterDuffXfermode(mode));
        }
        e m = dmVar2.ek().m();
        this.k = m;
        m.st((st.InterfaceC0251st) this);
        if (dmVar2.m() != null && !dmVar2.m().isEmpty()) {
            com.byazt.pva.dm dmVar3 = new com.byazt.pva.dm(dmVar2.m());
            this.p = dmVar3;
            Iterator<com.byazt.pva.st<com.byazt.kx.ax, Path>> it = dmVar3.ix().iterator();
            while (it.hasNext()) {
                it.next().st(this);
            }
            for (com.byazt.pva.st<Integer, Integer> stVar2 : this.p.l()) {
                st(stVar2);
                stVar2.st(this);
            }
        }
        ax();
    }

    private void ax() {
        if (this.l.k().isEmpty()) {
            ix(true);
            return;
        }
        com.byazt.pva.k kVar = new com.byazt.pva.k(this.l.k());
        this.x = kVar;
        kVar.st();
        this.x.st(new st.InterfaceC0251st() { // from class: com.byazt.gj.l.1
            @Override // com.byazt.pva.st.InterfaceC0251st
            public void st() {
                l lVar = l.this;
                lVar.ix(lVar.x.lg() == 1.0f);
            }
        });
        ix(this.x.mi().floatValue() == 1.0f);
        st(this.x);
    }

    private boolean e() {
        if (this.p.ix().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.p.st().size(); i++) {
            if (this.p.st().get(i).st() != dm.st.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void ek() {
        this.ix.invalidateSelf();
    }

    private void iy() {
        if (this.gi != null) {
            return;
        }
        if (this.dw == null) {
            this.gi = Collections.emptyList();
            return;
        }
        this.gi = new ArrayList();
        for (l lVar = this.dw; lVar != null; lVar = lVar.dw) {
            this.gi.add(lVar);
        }
    }

    public float dm() {
        return this.y;
    }

    public boolean eb() {
        return this.c != null;
    }

    public boolean ix() {
        return this.dm;
    }

    public dm k() {
        return this.l;
    }

    public boolean lg() {
        com.byazt.pva.dm dmVar = this.p;
        return (dmVar == null || dmVar.ix().isEmpty()) ? false : true;
    }

    public boolean m() {
        return this.z;
    }

    public String mi() {
        dm dmVar = this.l;
        if (dmVar != null) {
            return dmVar.mi();
        }
        return null;
    }

    public Matrix re() {
        return this.mp;
    }

    public com.byazt.kx.st sl() {
        return this.l.p();
    }

    @Override // com.byazt.tj.l
    public void st(List<com.byazt.tj.l> list, List<com.byazt.tj.l> list2) {
    }

    public com.byazt.bgb.m t() {
        return this.l.x();
    }

    public String v() {
        return this.l.re();
    }

    private void eb(Canvas canvas, Matrix matrix, com.byazt.pva.st<com.byazt.kx.ax, Path> stVar, com.byazt.pva.st<Integer, Integer> stVar2) {
        com.byazt.fn.lg.st(canvas, this.iy, this.t);
        canvas.drawRect(this.iy, this.sl);
        this.ax.setAlpha((int) (stVar2.mi().intValue() * 2.55f));
        this.lg.set(stVar.mi());
        this.lg.transform(matrix);
        canvas.drawPath(this.lg, this.ax);
        canvas.restore();
    }

    private void k(Canvas canvas, Matrix matrix, com.byazt.pva.st<com.byazt.kx.ax, Path> stVar, com.byazt.pva.st<Integer, Integer> stVar2) {
        com.byazt.fn.lg.st(canvas, this.iy, this.t);
        this.lg.set(stVar.mi());
        this.lg.transform(matrix);
        this.sl.setAlpha((int) (stVar2.mi().intValue() * 2.55f));
        canvas.drawPath(this.lg, this.sl);
        canvas.restore();
    }

    public void ix(l lVar) {
        this.dw = lVar;
    }

    public void l() {
        this.dm = true;
    }

    private void ix(RectF rectF, Matrix matrix) {
        if (eb() && this.l.sl() != dm.ix.INVERT) {
            this.g.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.c.st(this.g, matrix, true);
            if (rectF.intersect(this.g)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void l(float f) {
        this.ix.gi().l().st(this.l.re(), f);
    }

    public void st(Runnable runnable) {
        this.mi.post(runnable);
    }

    public static l st(k kVar, dm dmVar, com.byazt.ya.dm dmVar2, com.byazt.ya.re reVar, Context context) {
        switch (AnonymousClass2.st[dmVar.v().ordinal()]) {
            case 1:
                return new m(dmVar2, dmVar, kVar, reVar);
            case 2:
                return new k(dmVar2, dmVar, reVar.ix(dmVar.mi()), reVar, context);
            case 3:
                return new v(dmVar2, dmVar);
            case 4:
                if (st(dmVar2, dmVar, "text:")) {
                    return new re(dmVar2, dmVar, context);
                }
                if (st(dmVar2, dmVar, "videoview:")) {
                    lg.st st = st(dmVar2, dmVar);
                    if (st != null) {
                        lg.st.C0314st c0314st = st.st;
                        if (c0314st != null && c0314st.st > 0.0f) {
                            return new eb(dmVar2, dmVar, context, c0314st);
                        }
                        if (st.ix) {
                            return new ix(dmVar2, dmVar, context);
                        }
                        return new ax(dmVar2, dmVar, context);
                    }
                    return new ax(dmVar2, dmVar, context);
                }
                if (st(dmVar2, dmVar, "animview:")) {
                    return new st(dmVar2, dmVar, context);
                }
                if (st(dmVar2, dmVar, "view:")) {
                    return new t(dmVar2, dmVar, context);
                }
                return new mi(dmVar2, dmVar);
            case 5:
                return new lg(dmVar2, dmVar);
            case 6:
                return new sl(dmVar2, dmVar);
            default:
                com.byazt.fn.eb.ix("Unknown layer type " + dmVar.v());
                return null;
        }
    }

    private void l(Canvas canvas, Matrix matrix, com.byazt.pva.st<com.byazt.kx.ax, Path> stVar, com.byazt.pva.st<Integer, Integer> stVar2) {
        com.byazt.fn.lg.st(canvas, this.iy, this.ax);
        canvas.drawRect(this.iy, this.sl);
        this.ax.setAlpha((int) (stVar2.mi().intValue() * 2.55f));
        this.lg.set(stVar.mi());
        this.lg.transform(matrix);
        canvas.drawPath(this.lg, this.ax);
        canvas.restore();
    }

    public void ix(Canvas canvas, Matrix matrix, int i) {
        st(i);
    }

    private void ix(Canvas canvas, Matrix matrix, com.byazt.pva.st<com.byazt.kx.ax, Path> stVar, com.byazt.pva.st<Integer, Integer> stVar2) {
        com.byazt.fn.lg.st(canvas, this.iy, this.sl);
        canvas.drawRect(this.iy, this.sl);
        this.lg.set(stVar.mi());
        this.lg.transform(matrix);
        this.sl.setAlpha((int) (stVar2.mi().intValue() * 2.55f));
        canvas.drawPath(this.lg, this.ax);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(boolean z) {
        if (z != this.z) {
            this.z = z;
            ek();
        }
    }

    public BlurMaskFilter ix(float f) {
        if (this.eb == f) {
            return this.re;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.re = blurMaskFilter;
        this.eb = f;
        return blurMaskFilter;
    }

    private static lg.st st(com.byazt.ya.dm dmVar, dm dmVar2) {
        com.byazt.ya.lg re;
        if (dmVar == null || dmVar2 == null || (re = dmVar.re(dmVar2.mi())) == null) {
            return null;
        }
        return re.m();
    }

    private static boolean st(com.byazt.ya.dm dmVar, dm dmVar2, String str) {
        com.byazt.ya.lg re;
        if (dmVar == null || dmVar2 == null || str == null || (re = dmVar.re(dmVar2.mi())) == null) {
            return false;
        }
        return str.equals(re.ax());
    }

    public void st(boolean z) {
        if (z && this.wy == null) {
            this.wy = new com.byazt.fr.st();
        }
        this.ab = z;
    }

    @Override // com.byazt.pva.st.InterfaceC0251st
    public void st() {
        ek();
    }

    public void st(l lVar) {
        this.c = lVar;
    }

    public void st(com.byazt.pva.st<?, ?> stVar) {
        if (stVar == null) {
            return;
        }
        this.qj.add(stVar);
    }

    public void st(RectF rectF, Matrix matrix, boolean z) {
        this.iy.set(0.0f, 0.0f, 0.0f, 0.0f);
        iy();
        this.st.set(matrix);
        if (z) {
            List<l> list = this.gi;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.st.preConcat(this.gi.get(size).k.k());
                }
            } else {
                l lVar = this.dw;
                if (lVar != null) {
                    this.st.preConcat(lVar.k.k());
                }
            }
        }
        this.st.preConcat(this.k.k());
    }

    @Override // com.byazt.tj.eb
    public void st(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        Integer mi;
        com.byazt.ya.eb.st(this.i);
        if (this.z && !this.l.i()) {
            iy();
            com.byazt.ya.eb.st("Layer#parentMatrix");
            this.mp.set(matrix);
            this.m.reset();
            this.m.set(matrix);
            for (int size = this.gi.size() - 1; size >= 0; size--) {
                this.m.preConcat(this.gi.get(size).k.k());
            }
            com.byazt.ya.eb.ix("Layer#parentMatrix");
            com.byazt.pva.st<?, Integer> st = this.k.st();
            int intValue = (int) ((((i / 255.0f) * ((st == null || (mi = st.mi()) == null) ? 100 : mi.intValue())) / 100.0f) * 255.0f);
            if (!eb() && !lg()) {
                this.m.preConcat(this.k.k());
                com.byazt.ya.eb.st("Layer#drawLayer");
                ix(canvas, this.m, intValue);
                com.byazt.ya.eb.ix("Layer#drawLayer");
                l(com.byazt.ya.eb.ix(this.i));
                return;
            }
            com.byazt.ya.eb.st("Layer#computeBounds");
            st(this.iy, this.m, false);
            ix(this.iy, matrix);
            this.m.preConcat(this.k.k());
            st(this.iy, this.m);
            this.f.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            canvas.getMatrix(this.v);
            if (!this.v.isIdentity()) {
                Matrix matrix2 = this.v;
                matrix2.invert(matrix2);
                this.v.mapRect(this.f);
            }
            if (!this.iy.intersect(this.f)) {
                this.iy.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
            com.byazt.ya.eb.ix("Layer#computeBounds");
            if (this.iy.width() >= 1.0f && this.iy.height() >= 1.0f) {
                com.byazt.ya.eb.st("Layer#saveLayer");
                this.sl.setAlpha(255);
                com.byazt.fn.lg.st(canvas, this.iy, this.sl);
                com.byazt.ya.eb.ix("Layer#saveLayer");
                st(canvas);
                com.byazt.ya.eb.st("Layer#drawLayer");
                ix(canvas, this.m, intValue);
                com.byazt.ya.eb.ix("Layer#drawLayer");
                if (lg()) {
                    st(canvas, this.m);
                }
                if (eb()) {
                    com.byazt.ya.eb.st("Layer#drawMatte");
                    com.byazt.ya.eb.st("Layer#saveLayer");
                    com.byazt.fn.lg.st(canvas, this.iy, this.ek, 19);
                    com.byazt.ya.eb.ix("Layer#saveLayer");
                    st(canvas);
                    this.c.st(canvas, matrix, intValue);
                    com.byazt.ya.eb.st("Layer#restoreLayer");
                    canvas.restore();
                    com.byazt.ya.eb.ix("Layer#restoreLayer");
                    com.byazt.ya.eb.ix("Layer#drawMatte");
                }
                com.byazt.ya.eb.st("Layer#restoreLayer");
                canvas.restore();
                com.byazt.ya.eb.ix("Layer#restoreLayer");
            }
            if (this.ab && (paint = this.wy) != null) {
                paint.setStyle(Paint.Style.STROKE);
                this.wy.setColor(-251901);
                this.wy.setStrokeWidth(4.0f);
                canvas.drawRect(this.iy, this.wy);
                this.wy.setStyle(Paint.Style.FILL);
                this.wy.setColor(1357638635);
                canvas.drawRect(this.iy, this.wy);
            }
            l(com.byazt.ya.eb.ix(this.i));
            return;
        }
        com.byazt.ya.eb.ix(this.i);
    }

    private void st(Canvas canvas) {
        com.byazt.ya.eb.st("Layer#clearLayer");
        RectF rectF = this.iy;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.e);
        com.byazt.ya.eb.ix("Layer#clearLayer");
    }

    private void st(RectF rectF, Matrix matrix) {
        this.q.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (lg()) {
            int size = this.p.st().size();
            for (int i = 0; i < size; i++) {
                com.byazt.kx.dm dmVar = this.p.st().get(i);
                Path mi = this.p.ix().get(i).mi();
                if (mi != null) {
                    this.lg.set(mi);
                    this.lg.transform(matrix);
                    int i2 = AnonymousClass2.ix[dmVar.st().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && dmVar.k()) {
                        return;
                    }
                    this.lg.computeBounds(this.jf, false);
                    if (i == 0) {
                        this.q.set(this.jf);
                    } else {
                        RectF rectF2 = this.q;
                        rectF2.set(Math.min(rectF2.left, this.jf.left), Math.min(this.q.top, this.jf.top), Math.max(this.q.right, this.jf.right), Math.max(this.q.bottom, this.jf.bottom));
                    }
                }
            }
            if (rectF.intersect(this.q)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public void st(int i) {
        this.y = ((this.k.st() != null ? this.k.st().mi().intValue() : 100) / 100.0f) * (i / 255.0f);
    }

    private void st(Canvas canvas, Matrix matrix) {
        com.byazt.ya.eb.st("Layer#saveLayer");
        com.byazt.fn.lg.st(canvas, this.iy, this.t, 19);
        if (Build.VERSION.SDK_INT < 28) {
            st(canvas);
        }
        com.byazt.ya.eb.ix("Layer#saveLayer");
        for (int i = 0; i < this.p.st().size(); i++) {
            com.byazt.kx.dm dmVar = this.p.st().get(i);
            com.byazt.pva.st<com.byazt.kx.ax, Path> stVar = this.p.ix().get(i);
            com.byazt.pva.st<Integer, Integer> stVar2 = this.p.l().get(i);
            int i2 = AnonymousClass2.ix[dmVar.st().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.sl.setColor(-16777216);
                        this.sl.setAlpha(255);
                        canvas.drawRect(this.iy, this.sl);
                    }
                    if (dmVar.k()) {
                        l(canvas, matrix, stVar, stVar2);
                    } else {
                        st(canvas, matrix, stVar);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (dmVar.k()) {
                            ix(canvas, matrix, stVar, stVar2);
                        } else {
                            st(canvas, matrix, stVar, stVar2);
                        }
                    }
                } else if (dmVar.k()) {
                    eb(canvas, matrix, stVar, stVar2);
                } else {
                    k(canvas, matrix, stVar, stVar2);
                }
            } else if (e()) {
                this.sl.setAlpha(255);
                canvas.drawRect(this.iy, this.sl);
            }
        }
        com.byazt.ya.eb.st("Layer#restoreLayer");
        canvas.restore();
        com.byazt.ya.eb.ix("Layer#restoreLayer");
    }

    private void st(Canvas canvas, Matrix matrix, com.byazt.pva.st<com.byazt.kx.ax, Path> stVar, com.byazt.pva.st<Integer, Integer> stVar2) {
        this.lg.set(stVar.mi());
        this.lg.transform(matrix);
        this.sl.setAlpha((int) (stVar2.mi().intValue() * 2.55f));
        canvas.drawPath(this.lg, this.sl);
    }

    private void st(Canvas canvas, Matrix matrix, com.byazt.pva.st<com.byazt.kx.ax, Path> stVar) {
        this.lg.set(stVar.mi());
        this.lg.transform(matrix);
        canvas.drawPath(this.lg, this.ax);
    }

    public void st(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.k.st(f);
        if (this.p != null) {
            for (int i = 0; i < this.p.ix().size(); i++) {
                this.p.ix().get(i).st(f);
            }
        }
        com.byazt.pva.k kVar = this.x;
        if (kVar != null) {
            kVar.st(f);
        }
        l lVar = this.c;
        if (lVar != null) {
            lVar.st(f);
        }
        for (int i2 = 0; i2 < this.qj.size(); i2++) {
            this.qj.get(i2).st(f);
        }
    }
}
