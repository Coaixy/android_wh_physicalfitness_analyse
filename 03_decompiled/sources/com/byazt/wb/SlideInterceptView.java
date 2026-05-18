package com.byazt.wb;

import android.content.Context;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.hd.ab;
import com.byazt.hv.jf;
import com.byazt.iv.tp;
import com.byazt.tmb.aa;
import com.byazt.tmb.m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 256, 2210})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class SlideInterceptView extends View implements ab.st {
    public final aa dm;
    public float eb;
    public float ix;
    public MotionEvent k;
    public long l;
    public final st lg;
    public final com.byazt.lib.st m;
    public boolean mi;
    public float re;
    public final Map<Integer, ix> sl;
    public float st;
    public final ab v;

    @com.byazt.od.st(st = {0, 1, 256, 1442})
    public static class ix {
        public float eb;
        public float ix;
        public float k;
        public long l;
        public MotionEvent mi;
        public boolean re = false;
        public float st;

        public ix(float f, float f2, long j, MotionEvent motionEvent) {
            this.st = f;
            this.ix = f2;
            this.l = j;
            this.k = f;
            this.eb = f2;
            this.mi = motionEvent;
        }
    }

    public interface st {
        void st(View view, m mVar);
    }

    public SlideInterceptView(Context context, aa aaVar, st stVar) {
        super(context);
        this.mi = false;
        this.m = new com.byazt.lib.st();
        this.v = new ab(this);
        this.sl = new HashMap();
        this.dm = aaVar;
        this.lg = stVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r11 != 6) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x013a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x013b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean ix(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.wb.SlideInterceptView.ix(android.view.MotionEvent):boolean");
    }

    private boolean st(float f, float f2, int i, int i2) {
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        boolean z3 = (i & 4) == 4;
        boolean z4 = (i & 8) == 8;
        if (z && (-f2) > i2) {
            return true;
        }
        if (z2 && f2 > i2) {
            return true;
        }
        if (!z3 || (-f) <= i2) {
            return z4 && f > ((float) i2);
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.m.st(motionEvent)) {
            return false;
        }
        com.byazt.lib.st stVar = this.m;
        StringBuilder sb = new StringBuilder();
        sb.append(getId());
        stVar.st(this, sb.toString(), motionEvent);
        return jf.ix().cb() ? ix(motionEvent) : st(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x005d, code lost:
    
        if (r10 != 3) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean st(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.wb.SlideInterceptView.st(android.view.MotionEvent):boolean");
    }

    private boolean st(ix ixVar, float f, float f2, long j, float f3, float f4, MotionEvent motionEvent) {
        int f5 = this.dm.f();
        int l = tp.l(getContext(), this.dm.q());
        int p = this.dm.p();
        int l2 = tp.l(getContext(), this.dm.x());
        if (this.dm.i() == 1 && !ixVar.re) {
            if (st(f, f2, f5, l)) {
                ixVar.re = true;
                st stVar = this.lg;
                if (stVar != null) {
                    stVar.st(this, st(ixVar, f3, f4, motionEvent));
                }
                return true;
            }
        }
        if (ixVar.re || !st(f, f2, j, p, l2)) {
            return false;
        }
        ixVar.re = true;
        st stVar2 = this.lg;
        if (stVar2 != null) {
            stVar2.st(this, st(ixVar, f3, f4, motionEvent));
        }
        return true;
    }

    private boolean st(float f, float f2, long j, int i, int i2) {
        if (i <= 0 || j < i) {
            return false;
        }
        float f3 = i2;
        return Math.abs(f) <= f3 && Math.abs(f2) <= f3;
    }

    private m st(float f, float f2, MotionEvent motionEvent) {
        m mVar = new m();
        mVar.st(this.st);
        mVar.ix(this.ix);
        mVar.l(f);
        mVar.k(f2);
        mVar.k(motionEvent.getSource());
        mVar.st(this.l);
        mVar.ix(System.currentTimeMillis());
        return mVar;
    }

    private m st(ix ixVar, float f, float f2, MotionEvent motionEvent) {
        m mVar = new m();
        mVar.st(ixVar.st);
        mVar.ix(ixVar.ix);
        mVar.l(f);
        mVar.k(f2);
        mVar.k(motionEvent.getSource());
        mVar.st(ixVar.l);
        mVar.ix(System.currentTimeMillis());
        return mVar;
    }

    @Override // com.byazt.hd.ab.st
    public void st(Message message) {
        if (jf.ix().cb()) {
            Iterator<Map.Entry<Integer, ix>> it = this.sl.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                ix value = it.next().getValue();
                if (value != null && !value.re && st(value.k - value.st, value.eb - value.ix, System.currentTimeMillis() - value.l, this.dm.p(), tp.l(getContext(), this.dm.x()))) {
                    value.re = true;
                    st stVar = this.lg;
                    if (stVar != null) {
                        stVar.st(this, st(value, value.k, value.eb, value.mi));
                    }
                    z = true;
                }
            }
            if (z) {
                this.mi = true;
                return;
            }
            return;
        }
        if (!st(this.eb - this.st, this.re - this.ix, System.currentTimeMillis() - this.l, this.dm.p(), tp.l(getContext(), this.dm.x())) || this.mi) {
            return;
        }
        this.mi = true;
        st stVar2 = this.lg;
        if (stVar2 != null) {
            stVar2.st(this, st(this.eb, this.re, this.k));
        }
    }

    public void st() {
        this.v.removeMessages(1);
        this.sl.clear();
    }
}
