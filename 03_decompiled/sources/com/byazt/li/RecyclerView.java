package com.byazt.li;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import com.amap.api.services.core.AMapException;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.byazt.li.ax;
import com.byazt.li.ix;
import com.byazt.li.k;
import com.byazt.li.st;
import com.byazt.li.t;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 1397})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class RecyclerView extends ViewGroup implements com.byazt.es.l {
    public static final Interpolator by;
    public static final Class<?>[] zw;

    /* renamed from: a, reason: collision with root package name */
    public boolean f3801a;
    public int aa;
    public boolean ab;
    public final AccessibilityManager an;
    public EdgeEffect au;
    public lg ax;
    public int b;
    public re c;
    public List<ax> ca;
    public com.byazt.es.k co;
    public EdgeEffect d;
    public final com.byazt.li.ax dm;
    public EdgeEffect ds;
    public final i dw;
    public final ArrayList<dm> e;
    public final e eb;
    public iy ek;
    public ax el;
    public final int[] eu;
    public float ez;
    public boolean f;
    public boolean g;
    public final int gh;
    public com.byazt.li.k gi;
    public final f gu;
    public Runnable hu;
    public boolean i;
    public float id;
    public boolean iy;
    public int ja;
    public boolean jf;
    public final int jn;
    public t jz;
    public boolean lg;
    public final Runnable m;
    public com.byazt.li.ix mi;
    public boolean mp;
    public int n;
    public final ax.ix nb;
    public List<v> nh;
    public EdgeEffect o;
    public final ArrayList<t> oj;
    public int oy;
    public boolean p;
    public eb px;
    public boolean q;
    public k.st qj;
    public int qm;
    public com.byazt.li.st re;
    public re.st rh;
    public final Rect rt;
    public int s;
    public final RectF sl;
    public int sp;
    public st t;
    public VelocityTracker tf;
    public sl uj;
    public final List<p> ut;
    public final Rect v;
    public final int[] vr;
    public int vu;
    public int vz;
    public boolean w;
    public final int[] wd;
    public int wg;
    public boolean wy;
    public boolean x;
    public final int[] y;
    public k yi;
    public final g z;
    public final int[] zh;
    public static final int[] j = {R.attr.nestedScrollingEnabled};
    public static final int[] yq = {R.attr.clipToPadding};
    public static final boolean st = false;
    public static final boolean ix = true;
    public static final boolean l = true;
    public static final boolean k = true;
    public static final boolean uh = false;
    public static final boolean tp = false;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2269})
    public static abstract class ax {
        public void st(RecyclerView recyclerView, int i) {
        }

        public void st(RecyclerView recyclerView, int i, int i2) {
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2293})
    public static abstract class dm {
        @Deprecated
        public void st(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void st(Rect rect, View view, RecyclerView recyclerView, g gVar) {
            st(rect, ((m) view.getLayoutParams()).k(), recyclerView);
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR})
    public final class e {
        public int dm;
        public ek eb;
        public ArrayList<p> ix;
        public int k;
        public final ArrayList<p> l;
        public jf lg;
        public final List<p> mi;
        public final ArrayList<p> st;

        public e() {
            ArrayList<p> arrayList = new ArrayList<>();
            this.st = arrayList;
            this.ix = null;
            this.l = new ArrayList<>();
            this.mi = Collections.unmodifiableList(arrayList);
            this.dm = 2;
            this.k = 2;
        }

        private void eb(p pVar) {
            View view = pVar.st;
            if (view instanceof ViewGroup) {
                st((ViewGroup) view, false);
            }
        }

        public void dm() {
            int size = this.l.size();
            for (int i = 0; i < size; i++) {
                p pVar = this.l.get(i);
                if (pVar != null) {
                    pVar.ix(6);
                    pVar.st((Object) null);
                }
            }
            st stVar = RecyclerView.this.t;
            if (stVar == null || !stVar.ix()) {
                k();
            }
        }

        public void ix() {
            lg lgVar = RecyclerView.this.ax;
            this.k = this.dm + (lgVar != null ? lgVar.e : 0);
            for (int size = this.l.size() - 1; size >= 0 && this.l.size() > this.k; size--) {
                l(size);
            }
        }

        public void k() {
            for (int size = this.l.size() - 1; size >= 0; size--) {
                l(size);
            }
            this.l.clear();
            if (RecyclerView.k) {
                RecyclerView.this.qj.st();
            }
        }

        public List<p> l() {
            return this.mi;
        }

        public void lg() {
            int size = this.l.size();
            for (int i = 0; i < size; i++) {
                this.l.get(i).st();
            }
            int size2 = this.st.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.st.get(i2).st();
            }
            ArrayList<p> arrayList = this.ix;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.ix.get(i3).st();
                }
            }
        }

        public void m() {
            int size = this.l.size();
            for (int i = 0; i < size; i++) {
                m mVar = (m) this.l.get(i).st.getLayoutParams();
                if (mVar != null) {
                    mVar.l = true;
                }
            }
        }

        public ek mi() {
            if (this.eb == null) {
                this.eb = new ek();
            }
            return this.eb;
        }

        public void re() {
            this.st.clear();
            ArrayList<p> arrayList = this.ix;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public void st() {
            this.st.clear();
            k();
        }

        public void l(int i) {
            st(this.l.get(i), true);
            this.l.remove(i);
        }

        public int eb() {
            return this.st.size();
        }

        public void st(int i) {
            this.dm = i;
            ix();
        }

        public p eb(int i) {
            int size;
            int ix;
            ArrayList<p> arrayList = this.ix;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    p pVar = this.ix.get(i2);
                    if (!pVar.v() && pVar.k() == i) {
                        pVar.ix(32);
                        return pVar;
                    }
                }
                if (RecyclerView.this.t.ix() && (ix = RecyclerView.this.re.ix(i)) > 0 && ix < RecyclerView.this.t.st()) {
                    long ix2 = RecyclerView.this.t.ix(ix);
                    for (int i3 = 0; i3 < size; i3++) {
                        p pVar2 = this.ix.get(i3);
                        if (!pVar2.v() && pVar2.mi() == ix2) {
                            pVar2.ix(32);
                            return pVar2;
                        }
                    }
                }
            }
            return null;
        }

        public View ix(int i) {
            return st(i, false);
        }

        public void l(View view) {
            p eb = RecyclerView.eb(view);
            if (!eb.st(12) && eb.dw() && !RecyclerView.this.ix(eb)) {
                if (this.ix == null) {
                    this.ix = new ArrayList<>();
                }
                eb.st(this, true);
                this.ix.add(eb);
                return;
            }
            if (eb.ax() && !eb.iy() && !RecyclerView.this.t.ix()) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.st());
            }
            eb.st(this, false);
            this.st.add(eb);
        }

        public boolean st(p pVar) {
            if (pVar.iy()) {
                return RecyclerView.this.z.st();
            }
            int i = pVar.l;
            if (i >= 0 && i < RecyclerView.this.t.st()) {
                if (RecyclerView.this.z.st() || RecyclerView.this.t.st(pVar.l) == pVar.dm()) {
                    return !RecyclerView.this.t.ix() || pVar.mi() == RecyclerView.this.t.ix(pVar.l);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + pVar + RecyclerView.this.st());
        }

        public void ix(p pVar) {
            boolean z;
            boolean z2 = true;
            if (!pVar.lg() && pVar.st.getParent() == null) {
                if (!pVar.f()) {
                    if (!pVar.L_()) {
                        boolean c = pVar.c();
                        st stVar = RecyclerView.this.t;
                        if ((stVar != null && c && stVar.ix((st) pVar)) || pVar.p()) {
                            if (this.k <= 0 || pVar.st(526)) {
                                z = false;
                            } else {
                                int size = this.l.size();
                                if (size >= this.k && size > 0) {
                                    l(0);
                                    size--;
                                }
                                if (RecyclerView.k && size > 0 && !RecyclerView.this.qj.st(pVar.l)) {
                                    int i = size - 1;
                                    while (i >= 0) {
                                        if (!RecyclerView.this.qj.st(this.l.get(i).l)) {
                                            break;
                                        } else {
                                            i--;
                                        }
                                    }
                                    size = i + 1;
                                }
                                this.l.add(size, pVar);
                                z = true;
                            }
                            if (z) {
                                z2 = false;
                            } else {
                                st(pVar, true);
                            }
                            r1 = z;
                        } else {
                            z2 = false;
                        }
                        RecyclerView.this.dm.mi(pVar);
                        if (r1 || z2 || !c) {
                            return;
                        }
                        pVar.e = null;
                        return;
                    }
                    throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.st());
                }
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + pVar + RecyclerView.this.st());
            }
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(pVar.lg());
            sb.append(" isAttached:");
            sb.append(pVar.st.getParent() != null);
            sb.append(RecyclerView.this.st());
            throw new IllegalArgumentException(sb.toString());
        }

        public View k(int i) {
            return this.st.get(i).st;
        }

        public void k(p pVar) {
            st stVar = RecyclerView.this.t;
            if (stVar != null) {
                stVar.st((st) pVar);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.z != null) {
                recyclerView.dm.mi(pVar);
            }
        }

        private boolean st(p pVar, int i, int i2, long j) {
            pVar.e = RecyclerView.this;
            int dm = pVar.dm();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.eb.ix(dm, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.t.ix((st) pVar, i);
            this.eb.ix(pVar.dm(), RecyclerView.this.getNanoTime() - nanoTime);
            if (!RecyclerView.this.z.st()) {
                return true;
            }
            pVar.mi = i2;
            return true;
        }

        public void l(p pVar) {
            if (pVar.ax) {
                this.ix.remove(pVar);
            } else {
                this.st.remove(pVar);
            }
            pVar.t = null;
            pVar.ax = false;
            pVar.sl();
        }

        public void l(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.l.size() - 1; size >= 0; size--) {
                p pVar = this.l.get(size);
                if (pVar != null && (i3 = pVar.l) >= i && i3 < i4) {
                    pVar.ix(2);
                    l(size);
                }
            }
        }

        public View st(int i, boolean z) {
            return st(i, z, Long.MAX_VALUE).st;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x017d  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x019a  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01bd  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x01f6  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0220 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0204  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x01cc  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.byazt.li.RecyclerView.p st(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 604
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.li.RecyclerView.e.st(int, boolean, long):com.byazt.li.RecyclerView$p");
        }

        public void ix(View view) {
            p eb = RecyclerView.eb(view);
            eb.t = null;
            eb.ax = false;
            eb.sl();
            ix(eb);
        }

        public p ix(int i, boolean z) {
            View l;
            int size = this.st.size();
            for (int i2 = 0; i2 < size; i2++) {
                p pVar = this.st.get(i2);
                if (!pVar.v() && pVar.k() == i && !pVar.ax() && (RecyclerView.this.z.mi || !pVar.iy())) {
                    pVar.ix(32);
                    return pVar;
                }
            }
            if (!z && (l = RecyclerView.this.mi.l(i)) != null) {
                p eb = RecyclerView.eb(l);
                RecyclerView.this.mi.eb(l);
                int ix = RecyclerView.this.mi.ix(l);
                if (ix != -1) {
                    RecyclerView.this.mi.eb(ix);
                    l(l);
                    eb.ix(8224);
                    return eb;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + eb + RecyclerView.this.st());
            }
            int size2 = this.l.size();
            for (int i3 = 0; i3 < size2; i3++) {
                p pVar2 = this.l.get(i3);
                if (!pVar2.ax() && pVar2.k() == i) {
                    if (!z) {
                        this.l.remove(i3);
                    }
                    return pVar2;
                }
            }
            return null;
        }

        public void ix(int i, int i2) {
            int size = this.l.size();
            for (int i3 = 0; i3 < size; i3++) {
                p pVar = this.l.get(i3);
                if (pVar != null && pVar.l >= i) {
                    pVar.st(i2, true);
                }
            }
        }

        private void st(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    st((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        public void st(View view) {
            p eb = RecyclerView.eb(view);
            if (eb.f()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (eb.lg()) {
                eb.m();
            } else if (eb.v()) {
                eb.sl();
            }
            ix(eb);
        }

        public void st(p pVar, boolean z) {
            RecyclerView.l(pVar);
            if (pVar.st(16384)) {
                pVar.st(0, 16384);
            }
            if (z) {
                k(pVar);
            }
            pVar.e = null;
            mi().st(pVar);
        }

        public p st(long j, int i, boolean z) {
            for (int size = this.st.size() - 1; size >= 0; size--) {
                p pVar = this.st.get(size);
                if (pVar.mi() == j && !pVar.v()) {
                    if (i == pVar.dm()) {
                        pVar.ix(32);
                        if (pVar.iy() && !RecyclerView.this.z.st()) {
                            pVar.st(2, 14);
                        }
                        return pVar;
                    }
                    if (!z) {
                        this.st.remove(size);
                        RecyclerView.this.removeDetachedView(pVar.st, false);
                        ix(pVar.st);
                    }
                }
            }
            int size2 = this.l.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                p pVar2 = this.l.get(size2);
                if (pVar2.mi() == j) {
                    if (i == pVar2.dm()) {
                        if (!z) {
                            this.l.remove(size2);
                        }
                        return pVar2;
                    }
                    if (!z) {
                        l(size2);
                        return null;
                    }
                }
            }
        }

        public void st(st stVar, st stVar2, boolean z) {
            st();
            mi().st(stVar, stVar2, z);
        }

        public void st(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.l.size();
            for (int i7 = 0; i7 < size; i7++) {
                p pVar = this.l.get(i7);
                if (pVar != null && (i6 = pVar.l) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        pVar.st(i2 - i, false);
                    } else {
                        pVar.st(i3, false);
                    }
                }
            }
        }

        public void st(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.l.size() - 1; size >= 0; size--) {
                p pVar = this.l.get(size);
                if (pVar != null) {
                    int i4 = pVar.l;
                    if (i4 >= i3) {
                        pVar.st(-i2, z);
                    } else if (i4 >= i) {
                        pVar.ix(8);
                        l(size);
                    }
                }
            }
        }

        public void st(jf jfVar) {
            this.lg = jfVar;
        }

        public void st(ek ekVar) {
            ek ekVar2 = this.eb;
            if (ekVar2 != null) {
                ekVar2.l();
            }
            this.eb = ekVar;
            if (ekVar == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.eb.ix();
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2297})
    public static class eb {
        public EdgeEffect st(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 1104})
    public class i implements Runnable {
        public int eb;
        public Interpolator ix;
        public int k;
        public boolean mi;
        public boolean re;
        public OverScroller st;

        public i() {
            Interpolator interpolator = RecyclerView.by;
            this.ix = interpolator;
            this.re = false;
            this.mi = false;
            this.st = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private void k() {
            this.re = false;
            if (this.mi) {
                st();
            }
        }

        private void l() {
            this.mi = false;
            this.re = true;
        }

        public void ix(int i, int i2) {
            st(i, i2, 0, 0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x00e3, code lost:
        
            if (r8 > 0) goto L50;
         */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00f6 A[ADDED_TO_REGION] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 410
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.li.RecyclerView.i.run():void");
        }

        public void st() {
            if (this.re) {
                this.mi = true;
            } else {
                RecyclerView.this.removeCallbacks(this);
                com.byazt.es.mi.st(RecyclerView.this, this);
            }
        }

        private int ix(int i, int i2, int i3, int i4) {
            int i5;
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            int sqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int sqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            int i6 = width / 2;
            float f = width;
            float f2 = i6;
            float st = f2 + (st(Math.min(1.0f, (sqrt2 * 1.0f) / f)) * f2);
            if (sqrt > 0) {
                i5 = Math.round(Math.abs(st / sqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    abs = abs2;
                }
                i5 = (int) (((abs / f) + 1.0f) * 300.0f);
            }
            return Math.min(i5, 2000);
        }

        public void st(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.eb = 0;
            this.k = 0;
            this.st.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            st();
        }

        public void st(int i, int i2, int i3, int i4) {
            st(i, i2, ix(i, i2, i3, i4));
        }

        private float st(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        public void st(int i, int i2, int i3) {
            st(i, i2, i3, RecyclerView.by);
        }

        public void ix() {
            RecyclerView.this.removeCallbacks(this);
            this.st.abortAnimation();
        }

        public void st(int i, int i2, Interpolator interpolator) {
            int ix = ix(i, i2, 0, 0);
            if (interpolator == null) {
                interpolator = RecyclerView.by;
            }
            st(i, i2, ix, interpolator);
        }

        public void st(int i, int i2, int i3, Interpolator interpolator) {
            if (this.ix != interpolator) {
                this.ix = interpolator;
                this.st = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            RecyclerView.this.setScrollState(2);
            this.eb = 0;
            this.k = 0;
            this.st.startScroll(0, 0, i, i2, i3);
            st();
        }
    }

    public interface iy {
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, GLMapStaticValue.AM_PARAMETERNAME_MAXFPS})
    public static abstract class jf {
        public abstract View st(e eVar, int i, int i2);
    }

    public interface k {
        int st(int i, int i2);
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 1097})
    public static abstract class l {
        public void st() {
        }

        public void st(int i, int i2, Object obj) {
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2318})
    public static abstract class lg {
        public boolean ax;
        public com.byazt.li.ix dm;
        public int e;
        public int eb;
        public boolean ek;
        public int f;
        public final t.ix ix;
        public boolean iy;
        public boolean k;
        public boolean l;
        public RecyclerView lg;
        public com.byazt.li.t m;
        public int mi;
        public int re;
        public q sl;
        public final t.ix st;
        public boolean t;
        public com.byazt.li.t v;

        public interface st {
            void ix(int i, int i2);
        }

        public lg() {
            t.ix ixVar = new t.ix() { // from class: com.byazt.li.RecyclerView.lg.1
                @Override // com.byazt.li.t.ix
                public int ix() {
                    return lg.this.i() - lg.this.dw();
                }

                @Override // com.byazt.li.t.ix
                public View st(int i) {
                    return lg.this.dm(i);
                }

                @Override // com.byazt.li.t.ix
                public int ix(View view) {
                    return lg.this.lg(view) + ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).rightMargin;
                }

                @Override // com.byazt.li.t.ix
                public int st() {
                    return lg.this.x();
                }

                @Override // com.byazt.li.t.ix
                public int st(View view) {
                    return lg.this.mi(view) - ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).leftMargin;
                }
            };
            this.st = ixVar;
            t.ix ixVar2 = new t.ix() { // from class: com.byazt.li.RecyclerView.lg.2
                @Override // com.byazt.li.t.ix
                public int ix() {
                    return lg.this.p() - lg.this.gi();
                }

                @Override // com.byazt.li.t.ix
                public View st(int i) {
                    return lg.this.dm(i);
                }

                @Override // com.byazt.li.t.ix
                public int ix(View view) {
                    return lg.this.m(view) + ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).bottomMargin;
                }

                @Override // com.byazt.li.t.ix
                public int st() {
                    return lg.this.c();
                }

                @Override // com.byazt.li.t.ix
                public int st(View view) {
                    return lg.this.dm(view) - ((ViewGroup.MarginLayoutParams) ((m) view.getLayoutParams())).topMargin;
                }
            };
            this.ix = ixVar2;
            this.m = new com.byazt.li.t(ixVar);
            this.v = new com.byazt.li.t(ixVar2);
            this.t = false;
            this.ax = false;
            this.ek = false;
            this.l = true;
            this.k = true;
        }

        public int ab() {
            return com.byazt.es.mi.k(this.lg);
        }

        public final boolean ax() {
            return this.k;
        }

        public int c() {
            RecyclerView recyclerView = this.lg;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int dm(g gVar) {
            return 0;
        }

        public int dw() {
            RecyclerView recyclerView = this.lg;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public boolean e() {
            q qVar = this.sl;
            return qVar != null && qVar.mi();
        }

        public int eb(g gVar) {
            return 0;
        }

        public boolean ek() {
            RecyclerView recyclerView = this.lg;
            return recyclerView != null && recyclerView.lg;
        }

        public int f() {
            return -1;
        }

        public int g() {
            return this.eb;
        }

        public int gi() {
            RecyclerView recyclerView = this.lg;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int i() {
            return this.mi;
        }

        public int ix(int i, e eVar, g gVar) {
            return 0;
        }

        public abstract m ix();

        public int iy() {
            return com.byazt.es.mi.st(this.lg);
        }

        public int jf() {
            return this.re;
        }

        public int k(g gVar) {
            return 0;
        }

        public int l(g gVar) {
            return 0;
        }

        public boolean lg() {
            return false;
        }

        public void m(int i) {
            RecyclerView recyclerView = this.lg;
            if (recyclerView != null) {
                recyclerView.eb(i);
            }
        }

        public int mi(g gVar) {
            return 0;
        }

        public void mp() {
            q qVar = this.sl;
            if (qVar != null) {
                qVar.eb();
            }
        }

        public int p() {
            return this.f;
        }

        public int q() {
            com.byazt.li.ix ixVar = this.dm;
            if (ixVar != null) {
                return ixVar.ix();
            }
            return 0;
        }

        public View qj() {
            View focusedChild;
            RecyclerView recyclerView = this.lg;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.dm.l(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int re(g gVar) {
            return 0;
        }

        public boolean sl() {
            return false;
        }

        public int st(int i, e eVar, g gVar) {
            return 0;
        }

        public void t() {
            RecyclerView recyclerView = this.lg;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void v(int i) {
        }

        public int wy() {
            return com.byazt.es.mi.eb(this.lg);
        }

        public int x() {
            RecyclerView recyclerView = this.lg;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public boolean y() {
            int q = q();
            for (int i = 0; i < q; i++) {
                ViewGroup.LayoutParams layoutParams = dm(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public int z() {
            RecyclerView recyclerView = this.lg;
            st adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.st();
            }
            return 0;
        }

        public int ax(View view) {
            return ((m) view.getLayoutParams()).ix.right;
        }

        public View dm(int i) {
            com.byazt.li.ix ixVar = this.dm;
            if (ixVar != null) {
                return ixVar.ix(i);
            }
            return null;
        }

        public int eb(View view) {
            Rect rect = ((m) view.getLayoutParams()).ix;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void ix(g gVar) {
        }

        public View k(View view, int i) {
            return null;
        }

        public void l(RecyclerView recyclerView) {
        }

        public void lg(int i) {
            RecyclerView recyclerView = this.lg;
            if (recyclerView != null) {
                recyclerView.re(i);
            }
        }

        public void mi(int i) {
            st(i, dm(i));
        }

        public void re(int i) {
            if (dm(i) != null) {
                this.dm.st(i);
            }
        }

        public int sl(View view) {
            return ((m) view.getLayoutParams()).ix.bottom;
        }

        public View st(View view, int i, e eVar, g gVar) {
            return null;
        }

        public int v(View view) {
            return ((m) view.getLayoutParams()).ix.top;
        }

        public int dm(View view) {
            return view.getTop() - v(view);
        }

        public void ix(int i, int i2) {
            this.mi = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.eb = mode;
            if (mode == 0 && !RecyclerView.ix) {
                this.mi = 0;
            }
            this.f = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.re = mode2;
            if (mode2 != 0 || RecyclerView.ix) {
                return;
            }
            this.f = 0;
        }

        public void k(int i) {
        }

        public boolean l() {
            return false;
        }

        public int m(View view) {
            return view.getBottom() + sl(view);
        }

        public int mi(View view) {
            return view.getLeft() - t(view);
        }

        public void st(int i, int i2, g gVar, st stVar) {
        }

        public int t(View view) {
            return ((m) view.getLayoutParams()).ix.left;
        }

        public void eb(int i, int i2) {
            this.lg.setMeasuredDimension(i, i2);
        }

        public boolean k() {
            return false;
        }

        public void l(int i, int i2) {
            int q = q();
            if (q == 0) {
                this.lg.eb(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < q; i7++) {
                View dm = dm(i7);
                Rect rect = this.lg.v;
                st(dm, rect);
                int i8 = rect.left;
                if (i8 < i6) {
                    i6 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i4) {
                    i4 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i5) {
                    i5 = i11;
                }
            }
            this.lg.v.set(i6, i4, i3, i5);
            st(this.lg.v, i, i2);
        }

        public int lg(View view) {
            return view.getRight() + ax(view);
        }

        public int re(View view) {
            Rect rect = ((m) view.getLayoutParams()).ix;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void st(int i, st stVar) {
        }

        public int k(View view) {
            return ((m) view.getLayoutParams()).k();
        }

        public void st(RecyclerView recyclerView, e eVar) {
        }

        public void k(int i, int i2) {
            View dm = dm(i);
            if (dm != null) {
                mi(i);
                l(dm, i2);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.lg.toString());
            }
        }

        public boolean st(m mVar) {
            return mVar != null;
        }

        public boolean st(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        public void st(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.lg = null;
                this.dm = null;
                this.mi = 0;
                this.f = 0;
            } else {
                this.lg = recyclerView;
                this.dm = recyclerView.mi;
                this.mi = recyclerView.getWidth();
                this.f = recyclerView.getHeight();
            }
            this.eb = 1073741824;
            this.re = 1073741824;
        }

        public void k(RecyclerView recyclerView) {
            ix(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public void ix(RecyclerView recyclerView) {
            this.ax = true;
            l(recyclerView);
        }

        public void ix(RecyclerView recyclerView, e eVar) {
            this.ax = false;
            st(recyclerView, eVar);
        }

        public void ix(View view) {
            ix(view, -1);
        }

        public void l(View view) {
            this.dm.st(view);
        }

        public void ix(View view, int i) {
            st(view, i, false);
        }

        public void l(View view, int i) {
            st(view, i, (m) view.getLayoutParams());
        }

        public View ix(int i) {
            int q = q();
            for (int i2 = 0; i2 < q; i2++) {
                View dm = dm(i2);
                p eb = RecyclerView.eb(dm);
                if (eb != null && eb.k() == i && !eb.L_() && (this.lg.z.st() || !eb.iy())) {
                    return dm;
                }
            }
            return null;
        }

        public void l(e eVar) {
            for (int q = q() - 1; q >= 0; q--) {
                if (!RecyclerView.eb(dm(q)).L_()) {
                    st(q, eVar);
                }
            }
        }

        public void st(Rect rect, int i, int i2) {
            eb(st(i, rect.width() + x() + dw(), ab()), st(i2, rect.height() + c() + gi(), wy()));
        }

        public void ix(e eVar) {
            int eb = eVar.eb();
            for (int i = eb - 1; i >= 0; i--) {
                View k = eVar.k(i);
                p eb2 = RecyclerView.eb(k);
                if (!eb2.L_()) {
                    eb2.st(false);
                    if (eb2.f()) {
                        this.lg.removeDetachedView(k, false);
                    }
                    re reVar = this.lg.c;
                    if (reVar != null) {
                        reVar.k(eb2);
                    }
                    eb2.st(true);
                    eVar.ix(k);
                }
            }
            eVar.re();
            if (eb > 0) {
                this.lg.invalidate();
            }
        }

        public static int st(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        public void st(String str) {
            RecyclerView recyclerView = this.lg;
            if (recyclerView != null) {
                recyclerView.st(str);
            }
        }

        public boolean st() {
            return this.ek;
        }

        public void st(e eVar, g gVar) {
            com.byazt.hd.ax.k("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public m st(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof m) {
                return new m((m) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new m((ViewGroup.MarginLayoutParams) layoutParams) : new m(layoutParams);
        }

        private static boolean ix(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        public m st(Context context, AttributeSet attributeSet) {
            return new m(context, attributeSet);
        }

        public void st(RecyclerView recyclerView, g gVar, int i) {
            com.byazt.hd.ax.k("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        private int[] ix(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            int x = x();
            int c = c();
            int i = i() - dw();
            int p = p() - gi();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top2 = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top2;
            int i2 = left - x;
            int min = Math.min(0, i2);
            int i3 = top2 - c;
            int min2 = Math.min(0, i3);
            int i4 = width - i;
            int max = Math.max(0, i4);
            int max2 = Math.max(0, height - p);
            if (iy() != 1) {
                if (min == 0) {
                    min = Math.min(i2, max);
                }
                max = min;
            } else if (max == 0) {
                max = Math.max(min, i4);
            }
            if (min2 == 0) {
                min2 = Math.min(i3, max2);
            }
            return new int[]{max, min2};
        }

        public void st(q qVar) {
            q qVar2 = this.sl;
            if (qVar2 != null && qVar != qVar2 && qVar2.mi()) {
                this.sl.eb();
            }
            this.sl = qVar;
            qVar.st(this.lg, this);
        }

        public void st(View view) {
            st(view, -1);
        }

        public void st(View view, int i) {
            st(view, i, true);
        }

        private void st(View view, int i, boolean z) {
            p eb = RecyclerView.eb(view);
            if (!z && !eb.iy()) {
                this.lg.dm.re(eb);
            } else {
                this.lg.dm.eb(eb);
            }
            m mVar = (m) view.getLayoutParams();
            if (!eb.v() && !eb.lg()) {
                if (view.getParent() == this.lg) {
                    int ix = this.dm.ix(view);
                    if (i == -1) {
                        i = this.dm.ix();
                    }
                    if (ix == -1) {
                        throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.lg.indexOfChild(view) + this.lg.st());
                    }
                    if (ix != i) {
                        this.lg.ax.k(ix, i);
                    }
                } else {
                    this.dm.st(view, i, false);
                    mVar.l = true;
                    q qVar = this.sl;
                    if (qVar != null && qVar.mi()) {
                        this.sl.ix(view);
                    }
                }
            } else {
                if (eb.lg()) {
                    eb.m();
                } else {
                    eb.sl();
                }
                this.dm.st(view, i, view.getLayoutParams(), false);
            }
            if (mVar.k) {
                eb.st.invalidate();
                mVar.k = false;
            }
        }

        public void ix(q qVar) {
            if (this.sl == qVar) {
                this.sl = null;
            }
        }

        private void st(int i, View view) {
            this.dm.eb(i);
        }

        public void st(View view, int i, m mVar) {
            p eb = RecyclerView.eb(view);
            if (eb.iy()) {
                this.lg.dm.eb(eb);
            } else {
                this.lg.dm.re(eb);
            }
            this.dm.st(view, i, mVar, eb.iy());
        }

        public void st(View view, e eVar) {
            l(view);
            eVar.st(view);
        }

        public void st(int i, e eVar) {
            View dm = dm(i);
            re(i);
            eVar.st(dm);
        }

        public void st(e eVar) {
            for (int q = q() - 1; q >= 0; q--) {
                st(eVar, q, dm(q));
            }
        }

        private void st(e eVar, int i, View view) {
            p eb = RecyclerView.eb(view);
            if (eb.L_()) {
                return;
            }
            if (eb.ax() && !eb.iy() && !this.lg.t.ix()) {
                re(i);
                eVar.ix(eb);
            } else {
                mi(i);
                eVar.l(view);
                this.lg.dm.dm(eb);
            }
        }

        public boolean st(View view, int i, int i2, m mVar) {
            return (!view.isLayoutRequested() && this.l && ix(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) mVar).width) && ix(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) mVar).height)) ? false : true;
        }

        public void st(View view, int i, int i2) {
            m mVar = (m) view.getLayoutParams();
            Rect lg = this.lg.lg(view);
            int i3 = i + lg.left + lg.right;
            int i4 = i2 + lg.top + lg.bottom;
            int st2 = st(i(), g(), x() + dw() + ((ViewGroup.MarginLayoutParams) mVar).leftMargin + ((ViewGroup.MarginLayoutParams) mVar).rightMargin + i3, ((ViewGroup.MarginLayoutParams) mVar).width, l());
            int st3 = st(p(), jf(), c() + gi() + ((ViewGroup.MarginLayoutParams) mVar).topMargin + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) mVar).height, k());
            if (st(view, st2, st3, mVar)) {
                view.measure(st2, st3);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0016, code lost:
        
            if (r5 == 1073741824) goto L13;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int st(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L1b
                if (r7 < 0) goto L12
            L10:
                r5 = r3
                goto L2d
            L12:
                if (r7 != r1) goto L18
                if (r5 == r2) goto L20
                if (r5 == r3) goto L20
            L18:
                r5 = r6
                r7 = r5
                goto L2d
            L1b:
                if (r7 < 0) goto L1e
                goto L10
            L1e:
                if (r7 != r1) goto L22
            L20:
                r7 = r4
                goto L2d
            L22:
                if (r7 != r0) goto L18
                if (r5 == r2) goto L2b
                if (r5 == r3) goto L2b
                r7 = r4
                r5 = r6
                goto L2d
            L2b:
                r7 = r4
                r5 = r2
            L2d:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.li.RecyclerView.lg.st(int, int, int, int, boolean):int");
        }

        public void st(View view, int i, int i2, int i3, int i4) {
            m mVar = (m) view.getLayoutParams();
            Rect rect = mVar.ix;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) mVar).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) mVar).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) mVar).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) mVar).bottomMargin);
        }

        public void st(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((m) view.getLayoutParams()).ix;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.lg != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.lg.sl;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void st(View view, Rect rect) {
            RecyclerView.st(view, rect);
        }

        public boolean st(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return st(recyclerView, view, rect, z, false);
        }

        public boolean st(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] ix = ix(recyclerView, view, rect, z);
            int i = ix[0];
            int i2 = ix[1];
            if ((z2 && !st(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.st(i, i2);
            }
            return true;
        }

        private boolean st(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int x = x();
            int c = c();
            int i3 = i() - dw();
            int p = p() - gi();
            Rect rect = this.lg.v;
            st(focusedChild, rect);
            return rect.left - i < i3 && rect.right - i > x && rect.top - i2 < p && rect.bottom - i2 > c;
        }

        @Deprecated
        public boolean st(RecyclerView recyclerView, View view, View view2) {
            return e() || recyclerView.ax();
        }

        public boolean st(RecyclerView recyclerView, g gVar, View view, View view2) {
            return st(recyclerView, view, view2);
        }

        public void st(e eVar, g gVar, int i, int i2) {
            this.lg.eb(i, i2);
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2336})
    public class mi implements re.st {
        public mi() {
        }

        @Override // com.byazt.li.RecyclerView.re.st
        public void st(p pVar) {
            pVar.st(true);
            if (pVar.dm != null && pVar.lg == null) {
                pVar.dm = null;
            }
            pVar.lg = null;
            if (pVar.x() || RecyclerView.this.st(pVar.st) || !pVar.f()) {
                return;
            }
            RecyclerView.this.removeDetachedView(pVar.st, false);
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2412})
    public static abstract class re {
        public st st = null;
        public ArrayList<Object> ix = new ArrayList<>();
        public long l = 120;
        public long k = 120;
        public long eb = 250;
        public long re = 250;

        @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 1946})
        public static class ix {
            public int ix;
            public int k;
            public int l;
            public int st;

            public ix st(p pVar) {
                return st(pVar, 0);
            }

            public ix st(p pVar, int i) {
                View view = pVar.st;
                this.st = view.getLeft();
                this.ix = view.getTop();
                this.l = view.getRight();
                this.k = view.getBottom();
                return this;
            }
        }

        public interface st {
            void st(p pVar);
        }

        public long dm() {
            return this.re;
        }

        public long eb() {
            return this.eb;
        }

        public abstract boolean ix();

        public abstract boolean ix(p pVar, ix ixVar, ix ixVar2);

        public abstract void k();

        public abstract void k(p pVar);

        public abstract boolean l(p pVar, ix ixVar, ix ixVar2);

        public final void lg() {
            int size = this.ix.size();
            for (int i = 0; i < size; i++) {
                this.ix.get(i);
            }
            this.ix.clear();
        }

        public ix m() {
            return new ix();
        }

        public boolean mi(p pVar) {
            return true;
        }

        public long re() {
            return this.l;
        }

        public abstract void st();

        public void st(st stVar) {
            this.st = stVar;
        }

        public abstract boolean st(p pVar, p pVar2, ix ixVar, ix ixVar2);

        public abstract boolean st(p pVar, ix ixVar, ix ixVar2);

        public static int eb(p pVar) {
            int i = pVar.m;
            int i2 = i & 14;
            if (pVar.ax()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i2;
            }
            int re = pVar.re();
            int eb = pVar.eb();
            return (re == -1 || eb == -1 || re == eb) ? i2 : i2 | 2048;
        }

        public long mi() {
            return this.k;
        }

        public final void re(p pVar) {
            st stVar = this.st;
            if (stVar != null) {
                stVar.st(pVar);
            }
        }

        public ix st(g gVar, p pVar, int i, List<Object> list) {
            return m().st(pVar);
        }

        public ix st(g gVar, p pVar) {
            return m().st(pVar);
        }

        public boolean st(p pVar, List<Object> list) {
            return mi(pVar);
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2418})
    public static abstract class sl {
        public abstract boolean st(int i, int i2);
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2416})
    public static abstract class st<VH extends p> {
        public final ix st = new ix();
        public boolean ix = false;

        public long ix(int i) {
            return -1L;
        }

        public final void l() {
            this.st.st();
        }

        public abstract int st();

        public int st(int i) {
            return 0;
        }

        public abstract VH st(ViewGroup viewGroup, int i);

        public abstract void st(VH vh, int i);

        public boolean ix(VH vh) {
            return false;
        }

        public void st(VH vh) {
        }

        public final VH ix(ViewGroup viewGroup, int i) {
            try {
                com.byazt.zb.st.st("RV CreateView");
                VH st = st(viewGroup, i);
                if (st.st.getParent() == null) {
                    st.re = i;
                    return st;
                }
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            } finally {
                com.byazt.zb.st.st();
            }
        }

        public void st(VH vh, int i, List<Object> list) {
            st((st<VH>) vh, i);
        }

        public void st(l lVar) {
            this.st.registerObserver(lVar);
        }

        public final void st(int i, Object obj) {
            this.st.st(i, 1, obj);
        }

        public final void st(int i, int i2) {
            this.st.st(i, i2);
        }

        public final void ix(VH vh, int i) {
            vh.l = i;
            if (ix()) {
                vh.eb = ix(i);
            }
            vh.st(1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX);
            com.byazt.zb.st.st("RV OnBindView");
            st(vh, i, vh.jf());
            vh.g();
            ViewGroup.LayoutParams layoutParams = vh.st.getLayoutParams();
            if (layoutParams instanceof m) {
                ((m) layoutParams).l = true;
            }
            com.byazt.zb.st.st();
        }

        public final boolean ix() {
            return this.ix;
        }

        public void ix(l lVar) {
            this.st.unregisterObserver(lVar);
        }
    }

    public interface t {
        boolean st(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    public interface v {
        void ix(View view);

        void st(View view);
    }

    static {
        Class cls = Integer.TYPE;
        zw = new Class[]{Context.class, AttributeSet.class, cls, cls};
        by = new Interpolator() { // from class: com.byazt.li.RecyclerView.6
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f2) {
                float f3 = f2 - 1.0f;
                return (f3 * f3 * f3 * f3 * f3) + 1.0f;
            }
        };
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private void ab() {
        z();
        setScrollState(0);
    }

    private View by() {
        p k2;
        g gVar = this.z;
        int i2 = gVar.sl;
        if (i2 == -1) {
            i2 = 0;
        }
        int k3 = gVar.k();
        for (int i3 = i2; i3 < k3; i3++) {
            p k4 = k(i3);
            if (k4 == null) {
                break;
            }
            if (k4.st.hasFocusable()) {
                return k4.st;
            }
        }
        int min = Math.min(k3, i2);
        do {
            min--;
            if (min < 0 || (k2 = k(min)) == null) {
                return null;
            }
        } while (!k2.st.hasFocusable());
        return k2.st;
    }

    private void c() {
        this.mi = new com.byazt.li.ix(new ix.InterfaceC0204ix() { // from class: com.byazt.li.RecyclerView.4
            @Override // com.byazt.li.ix.InterfaceC0204ix
            public View ix(int i2) {
                return RecyclerView.this.getChildAt(i2);
            }

            @Override // com.byazt.li.ix.InterfaceC0204ix
            public void k(View view) {
                p eb2 = RecyclerView.eb(view);
                if (eb2 != null) {
                    eb2.ix(RecyclerView.this);
                }
            }

            @Override // com.byazt.li.ix.InterfaceC0204ix
            public void l(int i2) {
                p eb2;
                View ix2 = ix(i2);
                if (ix2 != null && (eb2 = RecyclerView.eb(ix2)) != null) {
                    if (eb2.f() && !eb2.L_()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + eb2 + RecyclerView.this.st());
                    }
                    eb2.ix(256);
                }
                RecyclerView.this.detachViewFromParent(i2);
            }

            @Override // com.byazt.li.ix.InterfaceC0204ix
            public int st() {
                return RecyclerView.this.getChildCount();
            }

            @Override // com.byazt.li.ix.InterfaceC0204ix
            public void ix() {
                int st2 = st();
                for (int i2 = 0; i2 < st2; i2++) {
                    View ix2 = ix(i2);
                    RecyclerView.this.v(ix2);
                    ix2.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
            }

            @Override // com.byazt.li.ix.InterfaceC0204ix
            public void st(View view, int i2) {
                RecyclerView.this.addView(view, i2);
                RecyclerView.this.sl(view);
            }

            @Override // com.byazt.li.ix.InterfaceC0204ix
            public int st(View view) {
                return RecyclerView.this.indexOfChild(view);
            }

            @Override // com.byazt.li.ix.InterfaceC0204ix
            public void st(int i2) {
                View childAt = RecyclerView.this.getChildAt(i2);
                if (childAt != null) {
                    RecyclerView.this.v(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeViewAt(i2);
            }

            @Override // com.byazt.li.ix.InterfaceC0204ix
            public p ix(View view) {
                return RecyclerView.eb(view);
            }

            @Override // com.byazt.li.ix.InterfaceC0204ix
            public void l(View view) {
                p eb2 = RecyclerView.eb(view);
                if (eb2 != null) {
                    eb2.st(RecyclerView.this);
                }
            }

            @Override // com.byazt.li.ix.InterfaceC0204ix
            public void st(View view, int i2, ViewGroup.LayoutParams layoutParams) {
                p eb2 = RecyclerView.eb(view);
                if (eb2 != null) {
                    if (!eb2.f() && !eb2.L_()) {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + eb2 + RecyclerView.this.st());
                    }
                    eb2.t();
                }
                RecyclerView.this.attachViewToParent(view, i2, layoutParams);
            }
        });
    }

    private boolean dw() {
        int ix2 = this.mi.ix();
        for (int i2 = 0; i2 < ix2; i2++) {
            p eb2 = eb(this.mi.ix(i2));
            if (eb2 != null && !eb2.L_() && eb2.dw()) {
                return true;
            }
        }
        return false;
    }

    private void eb(p pVar) {
        View view = pVar.st;
        boolean z = view.getParent() == this;
        this.eb.l(ix(view));
        if (pVar.f()) {
            this.mi.st(view, -1, view.getLayoutParams(), true);
        } else if (z) {
            this.mi.k(view);
        } else {
            this.mi.st(view, true);
        }
    }

    private com.byazt.es.k getScrollingChildHelper() {
        if (this.co == null) {
            this.co = new com.byazt.es.k(this);
        }
        return this.co;
    }

    private void gi() {
        this.dw.ix();
        lg lgVar = this.ax;
        if (lgVar != null) {
            lgVar.mp();
        }
    }

    private void j() {
        View findViewById;
        if (!this.w || this.t == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!tp || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.mi.l(focusedChild)) {
                    return;
                }
            } else if (this.mi.ix() == 0) {
                requestFocus();
                return;
            }
        }
        View view = null;
        p st2 = (this.z.t == -1 || !this.t.ix()) ? null : st(this.z.t);
        if (st2 != null && !this.mi.l(st2.st) && st2.st.hasFocusable()) {
            view = st2.st;
        } else if (this.mi.ix() > 0) {
            view = by();
        }
        if (view != null) {
            int i2 = this.z.ax;
            if (i2 != -1 && (findViewById = view.findViewById(i2)) != null && findViewById.isFocusable()) {
                view = findViewById;
            }
            view.requestFocus();
        }
    }

    private boolean mp() {
        return this.c != null && this.ax.sl();
    }

    private void qj() {
        boolean z;
        EdgeEffect edgeEffect = this.au;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.au.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.ds;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.ds.isFinished();
        }
        EdgeEffect edgeEffect3 = this.d;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.d.isFinished();
        }
        EdgeEffect edgeEffect4 = this.o;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.o.isFinished();
        }
        if (z) {
            com.byazt.es.mi.l(this);
        }
    }

    private void tp() {
        this.z.st(4);
        eb();
        sl();
        g gVar = this.z;
        gVar.k = 1;
        if (gVar.m) {
            for (int ix2 = this.mi.ix() - 1; ix2 >= 0; ix2--) {
                p eb2 = eb(this.mi.ix(ix2));
                if (!eb2.L_()) {
                    long st2 = st(eb2);
                    re.ix st3 = this.c.st(this.z, eb2);
                    p st4 = this.dm.st(st2);
                    if (st4 != null && !st4.L_()) {
                        boolean st5 = this.dm.st(st4);
                        boolean st6 = this.dm.st(eb2);
                        if (!st5 || st4 != eb2) {
                            re.ix ix3 = this.dm.ix(st4);
                            this.dm.l(eb2, st3);
                            re.ix l2 = this.dm.l(eb2);
                            if (ix3 == null) {
                                st(st2, eb2, st4);
                            } else {
                                st(st4, eb2, ix3, l2, st5, st6);
                            }
                        }
                    }
                    this.dm.l(eb2, st3);
                }
            }
            this.dm.st(this.nb);
        }
        this.ax.ix(this.eb);
        g gVar2 = this.z;
        gVar2.ix = gVar2.eb;
        this.p = false;
        this.x = false;
        gVar2.m = false;
        gVar2.v = false;
        this.ax.t = false;
        ArrayList<p> arrayList = this.eb.ix;
        if (arrayList != null) {
            arrayList.clear();
        }
        lg lgVar = this.ax;
        if (lgVar.iy) {
            lgVar.e = 0;
            lgVar.iy = false;
            this.eb.ix();
        }
        this.ax.ix(this.z);
        t();
        st(false);
        this.dm.st();
        int[] iArr = this.zh;
        if (m(iArr[0], iArr[1])) {
            dm(0, 0);
        }
        j();
        ut();
    }

    private void uh() {
        eb();
        sl();
        this.z.st(6);
        this.re.eb();
        this.z.eb = this.t.st();
        g gVar = this.z;
        gVar.l = 0;
        gVar.mi = false;
        this.ax.st(this.eb, gVar);
        g gVar2 = this.z;
        gVar2.re = false;
        gVar2.m = gVar2.m && this.c != null;
        gVar2.k = 4;
        t();
        st(false);
    }

    private void ut() {
        g gVar = this.z;
        gVar.t = -1L;
        gVar.sl = -1;
        gVar.ax = -1;
    }

    private void vr() {
        View focusedChild = (this.w && hasFocus() && this.t != null) ? getFocusedChild() : null;
        p k2 = focusedChild != null ? k(focusedChild) : null;
        if (k2 == null) {
            ut();
            return;
        }
        this.z.t = this.t.ix() ? k2.mi() : -1L;
        this.z.sl = this.p ? -1 : k2.iy() ? k2.k : k2.eb();
        this.z.ax = t(k2.st);
    }

    private void wy() {
        this.ja = 0;
    }

    @SuppressLint({"InlinedApi"})
    private void x() {
        if (com.byazt.es.mi.lg(this) == 0) {
            com.byazt.es.mi.ix(this, 8);
        }
    }

    private void y() {
        boolean z;
        if (this.p) {
            this.re.st();
        }
        if (mp()) {
            this.re.ix();
        } else {
            this.re.eb();
        }
        boolean z2 = this.ab || this.wy;
        this.z.m = this.q && this.c != null && ((z = this.p) || z2 || this.ax.t) && (!z || this.t.ix());
        g gVar = this.z;
        gVar.v = gVar.m && z2 && !this.p && mp();
    }

    private void yq() {
        this.z.st(1);
        st(this.z);
        this.z.lg = false;
        eb();
        this.dm.st();
        sl();
        y();
        vr();
        g gVar = this.z;
        gVar.dm = gVar.m && this.wy;
        this.wy = false;
        this.ab = false;
        gVar.mi = gVar.v;
        gVar.eb = this.t.st();
        st(this.zh);
        if (this.z.m) {
            int ix2 = this.mi.ix();
            for (int i2 = 0; i2 < ix2; i2++) {
                p eb2 = eb(this.mi.ix(i2));
                if (!eb2.L_() && (!eb2.ax() || this.t.ix())) {
                    this.dm.st(eb2, this.c.st(this.z, eb2, re.eb(eb2), eb2.jf()));
                    if (this.z.dm && eb2.dw() && !eb2.iy() && !eb2.L_() && !eb2.ax()) {
                        this.dm.st(st(eb2), eb2);
                    }
                }
            }
        }
        if (this.z.v) {
            f();
            g gVar2 = this.z;
            boolean z = gVar2.re;
            gVar2.re = false;
            this.ax.st(this.eb, gVar2);
            this.z.re = z;
            for (int i3 = 0; i3 < this.mi.ix(); i3++) {
                p eb3 = eb(this.mi.ix(i3));
                if (!eb3.L_() && !this.dm.k(eb3)) {
                    int eb4 = re.eb(eb3);
                    boolean st2 = eb3.st(8192);
                    if (!st2) {
                        eb4 |= 4096;
                    }
                    re.ix st3 = this.c.st(this.z, eb3, eb4, eb3.jf());
                    if (st2) {
                        st(eb3, st3);
                    } else {
                        this.dm.ix(eb3, st3);
                    }
                }
            }
            q();
        } else {
            q();
        }
        t();
        st(false);
        this.z.k = 2;
    }

    private void z() {
        VelocityTracker velocityTracker = this.tf;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        dm(0);
        qj();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        lg lgVar = this.ax;
        if (lgVar == null || !lgVar.st(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    public boolean ax() {
        return this.s > 0;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof m) && this.ax.st((m) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        lg lgVar = this.ax;
        if (lgVar != null && lgVar.l()) {
            return this.ax.eb(this.z);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        lg lgVar = this.ax;
        if (lgVar != null && lgVar.l()) {
            return this.ax.l(this.z);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        lg lgVar = this.ax;
        if (lgVar != null && lgVar.l()) {
            return this.ax.mi(this.z);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        lg lgVar = this.ax;
        if (lgVar != null && lgVar.k()) {
            return this.ax.re(this.z);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        lg lgVar = this.ax;
        if (lgVar != null && lgVar.k()) {
            return this.ax.k(this.z);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        lg lgVar = this.ax;
        if (lgVar != null && lgVar.k()) {
            return this.ax.dm(this.z);
        }
        return 0;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return getScrollingChildHelper().st(f2, f3, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().st(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().st(i2, i3, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().st(i2, i3, i4, i5, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    public void dm() {
        if (this.d == null) {
            EdgeEffect st2 = this.px.st(this, 2);
            this.d = st2;
            if (this.lg) {
                st2.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                st2.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        int size = this.e.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.e.get(i2);
        }
        EdgeEffect edgeEffect = this.au;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.lg ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.au;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.ds;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.lg) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.ds;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.d;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.lg ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.d;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.o;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.lg) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.o;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(save4);
        }
        if ((z || this.c == null || this.e.size() <= 0 || !this.c.ix()) ? z : true) {
            com.byazt.es.mi.l(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public void e() {
        if (this.t == null) {
            com.byazt.hd.ax.k("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.ax == null) {
            com.byazt.hd.ax.k("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        g gVar = this.z;
        gVar.lg = false;
        if (gVar.k == 1) {
            yq();
        } else if (!this.re.re() && this.ax.i() == getWidth() && this.ax.p() == getHeight()) {
            this.ax.k(this);
            tp();
        }
        this.ax.k(this);
        uh();
        tp();
    }

    public void ek() {
        if (this.mp || !this.iy) {
            return;
        }
        com.byazt.es.mi.st(this, this.hu);
        this.mp = true;
    }

    public void f() {
        int l2 = this.mi.l();
        for (int i2 = 0; i2 < l2; i2++) {
            p eb2 = eb(this.mi.k(i2));
            if (!eb2.L_()) {
                eb2.ix();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i2) {
        View view2;
        boolean z;
        View k2 = this.ax.k(view, i2);
        if (k2 != null) {
            return k2;
        }
        boolean z2 = (this.t == null || this.ax == null || ax() || this.jf) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i2 == 2 || i2 == 1)) {
            if (this.ax.k()) {
                int i3 = i2 == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i3) == null;
                if (uh) {
                    i2 = i3;
                }
            } else {
                z = false;
            }
            if (!z && this.ax.l()) {
                int i4 = (this.ax.iy() == 1) ^ (i2 == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i4) == null;
                if (uh) {
                    i2 = i4;
                }
                z = z3;
            }
            if (z) {
                k();
                if (l(view) == null) {
                    return null;
                }
                eb();
                this.ax.st(view, i2, this.eb, this.z);
                st(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i2);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i2);
            if (findNextFocus == null && z2) {
                k();
                if (l(view) == null) {
                    return null;
                }
                eb();
                view2 = this.ax.st(view, i2, this.eb, this.z);
                st(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 == null || view2.hasFocusable()) {
            return st(view, view2, i2) ? view2 : super.focusSearch(view, i2);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i2);
        }
        st(view2, (View) null);
        return view;
    }

    public void g() {
        int l2 = this.mi.l();
        for (int i2 = 0; i2 < l2; i2++) {
            p eb2 = eb(this.mi.k(i2));
            if (eb2 != null && !eb2.L_()) {
                eb2.ix(6);
            }
        }
        iy();
        this.eb.dm();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        lg lgVar = this.ax;
        if (lgVar != null) {
            return lgVar.ix();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + st());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        lg lgVar = this.ax;
        if (lgVar != null) {
            return lgVar.st(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + st());
    }

    public st getAdapter() {
        return this.t;
    }

    @Override // android.view.View
    public int getBaseline() {
        lg lgVar = this.ax;
        return lgVar != null ? lgVar.f() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        k kVar = this.yi;
        return kVar == null ? super.getChildDrawingOrder(i2, i3) : kVar.st(i2, i3);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.lg;
    }

    public eb getEdgeEffectFactory() {
        return this.px;
    }

    public re getItemAnimator() {
        return this.c;
    }

    public int getItemDecorationCount() {
        return this.e.size();
    }

    public lg getLayoutManager() {
        return this.ax;
    }

    public int getMaxFlingVelocity() {
        return this.jn;
    }

    public int getMinFlingVelocity() {
        return this.gh;
    }

    public long getNanoTime() {
        if (k) {
            return System.nanoTime();
        }
        return 0L;
    }

    public sl getOnFlingListener() {
        return this.uj;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.w;
    }

    public ek getRecycledViewPool() {
        return this.eb.mi();
    }

    public int getScrollState() {
        return this.aa;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().ix();
    }

    public void i() {
        p pVar;
        int ix2 = this.mi.ix();
        for (int i2 = 0; i2 < ix2; i2++) {
            View ix3 = this.mi.ix(i2);
            p ix4 = ix(ix3);
            if (ix4 != null && (pVar = ix4.lg) != null) {
                View view = pVar.st;
                int left = ix3.getLeft();
                int top2 = ix3.getTop();
                if (left != view.getLeft() || top2 != view.getTop()) {
                    view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
                }
            }
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.iy;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().st();
    }

    public void ix() {
        this.re = new com.byazt.li.st(new st.InterfaceC0205st() { // from class: com.byazt.li.RecyclerView.5
            @Override // com.byazt.li.st.InterfaceC0205st
            public void ix(int i2, int i3) {
                RecyclerView.this.st(i2, i3, false);
                RecyclerView.this.ab = true;
            }

            @Override // com.byazt.li.st.InterfaceC0205st
            public void k(int i2, int i3) {
                RecyclerView.this.re(i2, i3);
                RecyclerView.this.ab = true;
            }

            @Override // com.byazt.li.st.InterfaceC0205st
            public void l(int i2, int i3) {
                RecyclerView.this.mi(i2, i3);
                RecyclerView.this.ab = true;
            }

            @Override // com.byazt.li.st.InterfaceC0205st
            public p st(int i2) {
                p st2 = RecyclerView.this.st(i2, true);
                if (st2 == null || RecyclerView.this.mi.l(st2.st)) {
                    return null;
                }
                return st2;
            }

            @Override // com.byazt.li.st.InterfaceC0205st
            public void st(int i2, int i3) {
                RecyclerView.this.st(i2, i3, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.ab = true;
                recyclerView.z.l += i3;
            }

            @Override // com.byazt.li.st.InterfaceC0205st
            public void st(int i2, int i3, Object obj) {
                RecyclerView.this.st(i2, i3, obj);
                RecyclerView.this.wy = true;
            }
        });
    }

    public void iy() {
        int l2 = this.mi.l();
        for (int i2 = 0; i2 < l2; i2++) {
            ((m) this.mi.k(i2).getLayoutParams()).l = true;
        }
        this.eb.m();
    }

    public boolean jf() {
        return !this.q || this.p || this.re.k();
    }

    public void k() {
        if (this.q && !this.p) {
            if (!this.re.k()) {
                return;
            }
            if (this.re.st(4) && !this.re.st(11)) {
                com.byazt.zb.st.st("RV PartialInvalidate");
                eb();
                sl();
                this.re.ix();
                if (!this.g) {
                    if (dw()) {
                        e();
                    } else {
                        this.re.l();
                    }
                }
                st(true);
                t();
                com.byazt.zb.st.st();
                return;
            }
            if (!this.re.k()) {
                return;
            }
        }
        com.byazt.zb.st.st("RV FullInvalidate");
        e();
        com.byazt.zb.st.st();
    }

    public void l() {
        re reVar = this.c;
        if (reVar != null) {
            reVar.k();
        }
        lg lgVar = this.ax;
        if (lgVar != null) {
            lgVar.l(this.eb);
            this.ax.ix(this.eb);
        }
        this.eb.st();
    }

    public void lg() {
        if (this.ds == null) {
            EdgeEffect st2 = this.px.st(this, 1);
            this.ds = st2;
            if (this.lg) {
                st2.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                st2.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void m() {
        if (this.o == null) {
            EdgeEffect st2 = this.px.st(this, 3);
            this.o = st2;
            if (this.lg) {
                st2.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                st2.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void mi() {
        if (this.au == null) {
            EdgeEffect st2 = this.px.st(this, 0);
            this.au = st2;
            if (this.lg) {
                st2.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                st2.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r1 >= 30.0f) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.s = r0
            r1 = 1
            r5.iy = r1
            boolean r2 = r5.q
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = r0
        L15:
            r5.q = r1
            com.byazt.li.RecyclerView$lg r1 = r5.ax
            if (r1 == 0) goto L1e
            r1.ix(r5)
        L1e:
            r5.mp = r0
            boolean r0 = com.byazt.li.RecyclerView.k
            if (r0 == 0) goto L61
            java.lang.ThreadLocal<com.byazt.li.k> r0 = com.byazt.li.k.st
            java.lang.Object r1 = r0.get()
            com.byazt.li.k r1 = (com.byazt.li.k) r1
            r5.gi = r1
            if (r1 != 0) goto L5c
            com.byazt.li.k r1 = new com.byazt.li.k
            r1.<init>()
            r5.gi = r1
            android.view.Display r1 = com.byazt.es.mi.mi(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L4e
            if (r1 == 0) goto L4e
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L4e
            goto L50
        L4e:
            r1 = 1114636288(0x42700000, float:60.0)
        L50:
            com.byazt.li.k r2 = r5.gi
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.k = r3
            r0.set(r2)
        L5c:
            com.byazt.li.k r0 = r5.gi
            r0.st(r5)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.li.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.byazt.li.k kVar;
        super.onDetachedFromWindow();
        re reVar = this.c;
        if (reVar != null) {
            reVar.k();
        }
        re();
        this.iy = false;
        lg lgVar = this.ax;
        if (lgVar != null) {
            lgVar.ix(this, this.eb);
        }
        this.ut.clear();
        removeCallbacks(this.hu);
        this.dm.ix();
        if (!k || (kVar = this.gi) == null) {
            return;
        }
        kVar.ix(this);
        this.gi = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.e.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.e.get(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            com.byazt.li.RecyclerView$lg r0 = r5.ax
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.jf
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L76
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            com.byazt.li.RecyclerView$lg r0 = r5.ax
            boolean r0 = r0.k()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = r2
        L2d:
            com.byazt.li.RecyclerView$lg r3 = r5.ax
            boolean r3 = r3.l()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L63
        L3c:
            r3 = r2
            goto L63
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L61
            r0 = 26
            float r3 = r6.getAxisValue(r0)
            com.byazt.li.RecyclerView$lg r0 = r5.ax
            boolean r0 = r0.k()
            if (r0 == 0) goto L57
            float r0 = -r3
            goto L3c
        L57:
            com.byazt.li.RecyclerView$lg r0 = r5.ax
            boolean r0 = r0.l()
            if (r0 == 0) goto L61
            r0 = r2
            goto L63
        L61:
            r0 = r2
            r3 = r0
        L63:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6b
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L76
        L6b:
            float r2 = r5.ez
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.id
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.st(r2, r0, r6)
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.li.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.jf) {
            return false;
        }
        if (st(motionEvent)) {
            ab();
            return true;
        }
        lg lgVar = this.ax;
        if (lgVar == null) {
            return false;
        }
        boolean l2 = lgVar.l();
        boolean k2 = this.ax.k();
        if (this.tf == null) {
            this.tf = VelocityTracker.obtain();
        }
        this.tf.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f3801a) {
                this.f3801a = false;
            }
            this.n = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.vz = x;
            this.oy = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.wg = y;
            this.qm = y;
            if (this.aa == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
            int[] iArr = this.wd;
            iArr[1] = 0;
            iArr[0] = 0;
            int i2 = l2;
            if (k2) {
                i2 = (l2 ? 1 : 0) | 2;
            }
            lg(i2, 0);
        } else if (actionMasked == 1) {
            this.tf.clear();
            dm(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.n);
            if (findPointerIndex < 0) {
                com.byazt.hd.ax.k("RecyclerView", "Error processing scroll; pointer index for id " + this.n + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.aa != 1) {
                int i3 = x2 - this.oy;
                int i4 = y2 - this.qm;
                if (l2 == 0 || Math.abs(i3) <= this.vu) {
                    z = false;
                } else {
                    this.vz = x2;
                    z = true;
                }
                if (k2 && Math.abs(i4) > this.vu) {
                    this.wg = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            ab();
        } else if (actionMasked == 5) {
            this.n = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.vz = x3;
            this.oy = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.wg = y3;
            this.qm = y3;
        } else if (actionMasked == 6) {
            l(motionEvent);
        }
        return this.aa == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        com.byazt.zb.st.st("RV OnLayout");
        e();
        com.byazt.zb.st.st();
        this.q = true;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        lg lgVar = this.ax;
        if (lgVar == null) {
            eb(i2, i3);
            return;
        }
        if (lgVar.st()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.ax.st(this.eb, this.z, i2, i3);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.t == null) {
                return;
            }
            if (this.z.k == 1) {
                yq();
            }
            this.ax.ix(i2, i3);
            this.z.lg = true;
            uh();
            this.ax.l(i2, i3);
            if (this.ax.lg()) {
                this.ax.ix(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.z.lg = true;
                uh();
                this.ax.l(i2, i3);
                return;
            }
            return;
        }
        if (this.f) {
            this.ax.st(this.eb, this.z, i2, i3);
            return;
        }
        if (this.i) {
            eb();
            sl();
            y();
            t();
            g gVar = this.z;
            if (gVar.v) {
                gVar.mi = true;
            } else {
                this.re.eb();
                this.z.mi = false;
            }
            this.i = false;
            st(false);
        } else if (this.z.v) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        st stVar = this.t;
        if (stVar != null) {
            this.z.eb = stVar.st();
        } else {
            this.z.eb = 0;
        }
        eb();
        this.ax.st(this.eb, this.z, i2, i3);
        st(false);
        this.z.mi = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (ax()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0117  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.li.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void p() {
        int i2;
        for (int size = this.ut.size() - 1; size >= 0; size--) {
            p pVar = this.ut.get(size);
            if (pVar.st.getParent() == this && !pVar.L_() && (i2 = pVar.ek) != -1) {
                com.byazt.es.mi.st(pVar.st, i2);
                pVar.ek = -1;
            }
        }
        this.ut.clear();
    }

    public void q() {
        int l2 = this.mi.l();
        for (int i2 = 0; i2 < l2; i2++) {
            p eb2 = eb(this.mi.k(i2));
            if (!eb2.L_()) {
                eb2.st();
            }
        }
        this.eb.lg();
    }

    public void re() {
        setScrollState(0);
        gi();
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        p eb2 = eb(view);
        if (eb2 != null) {
            if (eb2.f()) {
                eb2.t();
            } else if (!eb2.L_()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + eb2 + st());
            }
        }
        view.clearAnimation();
        v(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.ax.st(this, this.z, view, view2) && view2 != null) {
            st(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.ax.st(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.oj.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.oj.get(i2);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.b != 0 || this.jf) {
            this.g = true;
        } else {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        lg lgVar = this.ax;
        if (lgVar == null) {
            com.byazt.hd.ax.k("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.jf) {
            return;
        }
        boolean l2 = lgVar.l();
        boolean k2 = this.ax.k();
        if (l2 || k2) {
            if (!l2) {
                i2 = 0;
            }
            if (!k2) {
                i3 = 0;
            }
            st(i2, i3, (MotionEvent) null);
        }
    }

    public void setAdapter(st stVar) {
        setLayoutFrozen(false);
        st(stVar, false, true);
        l(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(k kVar) {
        if (kVar != this.yi) {
            this.yi = kVar;
            setChildrenDrawingOrderEnabled(kVar != null);
        }
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.lg) {
            v();
        }
        this.lg = z;
        super.setClipToPadding(z);
        if (this.q) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(eb ebVar) {
        st(ebVar);
        this.px = ebVar;
        v();
    }

    public void setHasFixedSize(boolean z) {
        this.f = z;
    }

    public void setItemAnimator(re reVar) {
        re reVar2 = this.c;
        if (reVar2 != null) {
            reVar2.k();
            this.c.st(null);
        }
        this.c = reVar;
        if (reVar != null) {
            reVar.st(this.rh);
        }
    }

    public void setItemViewCacheSize(int i2) {
        this.eb.st(i2);
    }

    public void setLayoutFrozen(boolean z) {
        if (z != this.jf) {
            st("Do not setLayoutFrozen in layout or scroll");
            if (z) {
                long uptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
                this.jf = true;
                this.f3801a = true;
                re();
                return;
            }
            this.jf = false;
            if (this.g && this.ax != null && this.t != null) {
                requestLayout();
            }
            this.g = false;
        }
    }

    public void setLayoutManager(lg lgVar) {
        if (lgVar != this.ax) {
            re();
            if (this.ax != null) {
                re reVar = this.c;
                if (reVar != null) {
                    reVar.k();
                }
                this.ax.l(this.eb);
                this.ax.ix(this.eb);
                this.eb.st();
                if (this.iy) {
                    this.ax.ix(this, this.eb);
                }
                this.ax.st((RecyclerView) null);
                this.ax = null;
            } else {
                this.eb.st();
            }
            this.mi.st();
            this.ax = lgVar;
            if (lgVar != null) {
                if (lgVar.lg != null) {
                    throw new IllegalArgumentException("LayoutManager " + lgVar + " is already attached to a RecyclerView:" + lgVar.lg.st());
                }
                lgVar.st(this);
                if (this.iy) {
                    this.ax.ix(this);
                }
            }
            this.eb.ix();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().st(z);
    }

    public void setOnFlingListener(sl slVar) {
        this.uj = slVar;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.w = z;
    }

    public void setRecycledViewPool(ek ekVar) {
        this.eb.st(ekVar);
    }

    public void setRecyclerListener(iy iyVar) {
        this.ek = iyVar;
    }

    public void setScrollState(int i2) {
        if (i2 != this.aa) {
            this.aa = i2;
            if (i2 != 2) {
                gi();
            }
            mi(i2);
        }
    }

    public void setViewCacheExtension(jf jfVar) {
        this.eb.st(jfVar);
    }

    public void sl() {
        this.s++;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().ix(i2);
    }

    @Override // android.view.View, com.byazt.es.ix
    public void stopNestedScroll() {
        getScrollingChildHelper().l();
    }

    public void t() {
        ix(true);
    }

    public void v() {
        this.o = null;
        this.ds = null;
        this.d = null;
        this.au = null;
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_INTRA})
    public static class ek {
        public SparseArray<st> st = new SparseArray<>();
        public int ix = 0;

        @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 1485})
        public static class st {
            public final ArrayList<p> st = new ArrayList<>();
            public int ix = 5;
            public long l = 0;
            public long k = 0;
        }

        public void ix(int i, long j) {
            st ix = ix(i);
            ix.k = st(ix.k, j);
        }

        public void l() {
            this.ix--;
        }

        public void st() {
            for (int i = 0; i < this.st.size(); i++) {
                this.st.valueAt(i).st.clear();
            }
        }

        public boolean ix(int i, long j, long j2) {
            long j3 = ix(i).k;
            return j3 == 0 || j + j3 < j2;
        }

        public void ix() {
            this.ix++;
        }

        public p st(int i) {
            st stVar = this.st.get(i);
            if (stVar == null || stVar.st.isEmpty()) {
                return null;
            }
            return stVar.st.remove(r2.size() - 1);
        }

        private st ix(int i) {
            st stVar = this.st.get(i);
            if (stVar != null) {
                return stVar;
            }
            st stVar2 = new st();
            this.st.put(i, stVar2);
            return stVar2;
        }

        public void st(p pVar) {
            int dm = pVar.dm();
            ArrayList<p> arrayList = ix(dm).st;
            if (this.st.get(dm).ix > arrayList.size()) {
                pVar.i();
                arrayList.add(pVar);
            }
        }

        public long st(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        public void st(int i, long j) {
            st ix = ix(i);
            ix.l = st(ix.l, j);
        }

        public boolean st(int i, long j, long j2) {
            long j3 = ix(i).l;
            return j3 == 0 || j + j3 < j2;
        }

        public void st(st stVar, st stVar2, boolean z) {
            if (stVar != null) {
                l();
            }
            if (!z && this.ix == 0) {
                st();
            }
            if (stVar2 != null) {
                ix();
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, AMapException.CODE_AMAP_ENGINE_RETURN_TIMEOUT})
    public static class g {
        public int ax;
        public int e;
        public int ek;
        public SparseArray<Object> iy;
        public int sl;
        public long t;
        public int st = -1;
        public int ix = 0;
        public int l = 0;
        public int k = 1;
        public int eb = 0;
        public boolean re = false;
        public boolean mi = false;
        public boolean dm = false;
        public boolean lg = false;
        public boolean m = false;
        public boolean v = false;

        public boolean ix() {
            return this.v;
        }

        public int k() {
            return this.mi ? this.ix - this.l : this.eb;
        }

        public boolean l() {
            return this.st != -1;
        }

        public void st(int i) {
            if ((this.k & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.k));
        }

        public String toString() {
            return "State{mTargetPosition=" + this.st + ", mData=" + this.iy + ", mItemCount=" + this.eb + ", mIsMeasuring=" + this.lg + ", mPreviousLayoutItemCount=" + this.ix + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.l + ", mStructureChanged=" + this.re + ", mInPreLayout=" + this.mi + ", mRunSimpleAnimations=" + this.m + ", mRunPredictiveAnimations=" + this.v + '}';
        }

        public void st(st stVar) {
            this.k = 1;
            this.eb = stVar.st();
            this.mi = false;
            this.dm = false;
            this.lg = false;
        }

        public boolean st() {
            return this.mi;
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 2305})
    public static class ix extends Observable<l> {
        public void st() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((l) ((Observable) this).mObservers.get(size)).st();
            }
        }

        public void st(int i, int i2) {
            st(i, i2, null);
        }

        public void st(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((l) ((Observable) this).mObservers.get(size)).st(i, i2, obj);
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 1099})
    public static abstract class p {
        public static final List<Object> iy = Collections.emptyList();
        public RecyclerView e;
        public WeakReference<RecyclerView> ix;
        public int m;
        public final View st;
        public int l = -1;
        public int k = -1;
        public long eb = -1;
        public int re = -1;
        public int mi = -1;
        public p dm = null;
        public p lg = null;
        public List<Object> v = null;
        public List<Object> sl = null;
        public int f = 0;
        public e t = null;
        public boolean ax = false;
        public int q = 0;
        public int ek = -1;

        public p(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.st = view;
        }

        private void gi() {
            if (this.v == null) {
                ArrayList arrayList = new ArrayList();
                this.v = arrayList;
                this.sl = Collections.unmodifiableList(arrayList);
            }
        }

        public boolean L_() {
            return (this.m & 128) != 0;
        }

        public boolean ax() {
            return (this.m & 4) != 0;
        }

        public boolean c() {
            return (this.m & 16) == 0 && com.byazt.es.mi.re(this.st);
        }

        public final int dm() {
            return this.re;
        }

        public boolean dw() {
            return (this.m & 2) != 0;
        }

        public boolean e() {
            return (this.m & 1) != 0;
        }

        public final int eb() {
            RecyclerView recyclerView = this.e;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.k(this);
        }

        public boolean ek() {
            return (this.m & 2) != 0;
        }

        public boolean f() {
            return (this.m & 256) != 0;
        }

        public void g() {
            List<Object> list = this.v;
            if (list != null) {
                list.clear();
            }
            this.m &= -1025;
        }

        public void i() {
            this.m = 0;
            this.l = -1;
            this.k = -1;
            this.eb = -1L;
            this.mi = -1;
            this.f = 0;
            this.dm = null;
            this.lg = null;
            g();
            this.q = 0;
            this.ek = -1;
            RecyclerView.l(this);
        }

        public void ix() {
            if (this.k == -1) {
                this.k = this.l;
            }
        }

        public boolean iy() {
            return (this.m & 8) != 0;
        }

        public List<Object> jf() {
            if ((this.m & 1024) != 0) {
                return iy;
            }
            List<Object> list = this.v;
            return (list == null || list.size() == 0) ? iy : this.sl;
        }

        public final int k() {
            int i = this.mi;
            return i == -1 ? this.l : i;
        }

        public boolean lg() {
            return this.t != null;
        }

        public void m() {
            this.t.l(this);
        }

        public final long mi() {
            return this.eb;
        }

        public final boolean p() {
            return (this.m & 16) == 0 && !com.byazt.es.mi.re(this.st);
        }

        public boolean q() {
            return (this.m & 512) != 0 || ax();
        }

        public final int re() {
            return this.k;
        }

        public void sl() {
            this.m &= -33;
        }

        public void st(int i, int i2, boolean z) {
            ix(8);
            st(i2, z);
            this.l = i;
        }

        public void t() {
            this.m &= -257;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ViewHolder{" + Integer.toHexString(hashCode()) + " position=" + this.l + " id=" + this.eb + ", oldPos=" + this.k + ", pLpos:" + this.mi);
            if (lg()) {
                sb.append(" scrap ");
                sb.append(this.ax ? "[changeScrap]" : "[attachedScrap]");
            }
            if (ax()) {
                sb.append(" invalid");
            }
            if (!e()) {
                sb.append(" unbound");
            }
            if (ek()) {
                sb.append(" update");
            }
            if (iy()) {
                sb.append(" removed");
            }
            if (L_()) {
                sb.append(" ignored");
            }
            if (f()) {
                sb.append(" tmpDetached");
            }
            if (!p()) {
                sb.append(" not recyclable(" + this.f + ")");
            }
            if (q()) {
                sb.append(" undefined adapter position");
            }
            if (this.st.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append(com.alipay.sdk.util.f.d);
            return sb.toString();
        }

        public boolean v() {
            return (this.m & 32) != 0;
        }

        public boolean x() {
            return (this.m & 16) != 0;
        }

        public void ix(int i) {
            this.m = i | this.m;
        }

        public void ix(RecyclerView recyclerView) {
            recyclerView.st(this, this.q);
            this.q = 0;
        }

        public void st(int i, boolean z) {
            if (this.k == -1) {
                this.k = this.l;
            }
            if (this.mi == -1) {
                this.mi = this.l;
            }
            if (z) {
                this.mi += i;
            }
            this.l += i;
            if (this.st.getLayoutParams() != null) {
                ((m) this.st.getLayoutParams()).l = true;
            }
        }

        public void st() {
            this.k = -1;
            this.mi = -1;
        }

        public void st(e eVar, boolean z) {
            this.t = eVar;
            this.ax = z;
        }

        public boolean st(int i) {
            return (i & this.m) != 0;
        }

        public void st(int i, int i2) {
            this.m = (i & i2) | (this.m & (~i2));
        }

        public void st(Object obj) {
            if (obj == null) {
                ix(1024);
            } else if ((1024 & this.m) == 0) {
                gi();
                this.v.add(obj);
            }
        }

        public void st(RecyclerView recyclerView) {
            int i = this.ek;
            if (i != -1) {
                this.q = i;
            } else {
                this.q = com.byazt.es.mi.ix(this.st);
            }
            recyclerView.st(this, 4);
        }

        public final void st(boolean z) {
            int i = this.f;
            int i2 = z ? i - 1 : i + 1;
            this.f = i2;
            if (i2 < 0) {
                this.f = 0;
                com.byazt.hd.ax.k("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.m |= 16;
            } else if (z && i2 == 0) {
                this.m &= -17;
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int t(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    public void ix(ax axVar) {
        List<ax> list = this.ca;
        if (list != null) {
            list.remove(axVar);
        }
    }

    public void sl(View view) {
        eb(view);
        List<v> list = this.nh;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.nh.get(size).st(view);
            }
        }
    }

    public void v(View view) {
        eb(view);
        List<v> list = this.nh;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.nh.get(size).ix(view);
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.gu = new f();
        this.eb = new e();
        this.dm = new com.byazt.li.ax();
        this.m = new Runnable() { // from class: com.byazt.li.RecyclerView.1
            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView = RecyclerView.this;
                if (!recyclerView.q || recyclerView.isLayoutRequested()) {
                    return;
                }
                RecyclerView recyclerView2 = RecyclerView.this;
                if (!recyclerView2.iy) {
                    recyclerView2.requestLayout();
                } else if (recyclerView2.jf) {
                    recyclerView2.g = true;
                } else {
                    recyclerView2.k();
                }
            }
        };
        this.v = new Rect();
        this.rt = new Rect();
        this.sl = new RectF();
        this.e = new ArrayList<>();
        this.oj = new ArrayList<>();
        this.b = 0;
        this.p = false;
        this.x = false;
        this.s = 0;
        this.sp = 0;
        this.px = new eb();
        this.c = new com.byazt.li.l();
        this.aa = 0;
        this.n = -1;
        this.ez = Float.MIN_VALUE;
        this.id = Float.MIN_VALUE;
        this.w = true;
        this.dw = new i();
        this.qj = k ? new k.st() : null;
        this.z = new g();
        this.ab = false;
        this.wy = false;
        this.rh = new mi();
        this.mp = false;
        this.zh = new int[2];
        this.eu = new int[2];
        this.y = new int[2];
        this.wd = new int[2];
        this.vr = new int[2];
        this.ut = new ArrayList();
        this.hu = new Runnable() { // from class: com.byazt.li.RecyclerView.2
            @Override // java.lang.Runnable
            public void run() {
                re reVar = RecyclerView.this.c;
                if (reVar != null) {
                    reVar.st();
                }
                RecyclerView.this.mp = false;
            }
        };
        this.nb = new ax.ix() { // from class: com.byazt.li.RecyclerView.3
            @Override // com.byazt.li.ax.ix
            public void ix(p pVar, re.ix ixVar, re.ix ixVar2) {
                RecyclerView.this.st(pVar, ixVar, ixVar2);
            }

            @Override // com.byazt.li.ax.ix
            public void l(p pVar, re.ix ixVar, re.ix ixVar2) {
                pVar.st(false);
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.p) {
                    if (recyclerView.c.st(pVar, pVar, ixVar, ixVar2)) {
                        RecyclerView.this.ek();
                    }
                } else if (recyclerView.c.l(pVar, ixVar, ixVar2)) {
                    RecyclerView.this.ek();
                }
            }

            @Override // com.byazt.li.ax.ix
            public void st(p pVar, re.ix ixVar, re.ix ixVar2) {
                RecyclerView.this.eb.l(pVar);
                RecyclerView.this.ix(pVar, ixVar, ixVar2);
            }

            @Override // com.byazt.li.ax.ix
            public void st(p pVar) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.ax.st(pVar.st, recyclerView.eb);
            }
        };
        if (attributeSet != null) {
            try {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yq, i2, 0);
                this.lg = obtainStyledAttributes.getBoolean(0, true);
                obtainStyledAttributes.recycle();
            } catch (Exception e2) {
                com.byazt.hd.ax.st(e2);
            }
        } else {
            this.lg = true;
        }
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.vu = viewConfiguration.getScaledTouchSlop();
        this.ez = com.byazt.es.mi.st(viewConfiguration, context);
        this.id = com.byazt.es.mi.ix(viewConfiguration, context);
        this.gh = viewConfiguration.getScaledMinimumFlingVelocity();
        this.jn = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.c.st(this.rh);
        ix();
        c();
        x();
        if (com.byazt.es.mi.ix(this) == 0) {
            com.byazt.es.mi.st(this, 1);
        }
        this.an = (AccessibilityManager) getContext().getSystemService("accessibility");
        try {
            if (attributeSet != null) {
                setDescendantFocusability(262144);
            } else {
                setDescendantFocusability(262144);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
        setNestedScrollingEnabled(true);
    }

    public void re(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int l2 = this.mi.l();
        if (i2 < i3) {
            i6 = -1;
            i5 = i2;
            i4 = i3;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i8 = 0; i8 < l2; i8++) {
            p eb2 = eb(this.mi.k(i8));
            if (eb2 != null && (i7 = eb2.l) >= i5 && i7 <= i4) {
                if (i7 == i2) {
                    eb2.st(i3 - i2, false);
                } else {
                    eb2.st(i6, false);
                }
                this.z.re = true;
            }
        }
        this.eb.st(i2, i3);
        requestLayout();
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 1098})
    public static class m extends ViewGroup.MarginLayoutParams {
        public final Rect ix;
        public boolean k;
        public boolean l;
        public p st;

        public m(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.ix = new Rect();
            this.l = true;
            this.k = false;
        }

        public boolean ix() {
            return this.st.iy();
        }

        public int k() {
            return this.st.k();
        }

        public boolean l() {
            return this.st.dw();
        }

        public boolean st() {
            return this.st.ax();
        }

        public m(int i, int i2) {
            super(i, i2);
            this.ix = new Rect();
            this.l = true;
            this.k = false;
        }

        public m(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.ix = new Rect();
            this.l = true;
            this.k = false;
        }

        public m(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.ix = new Rect();
            this.l = true;
            this.k = false;
        }

        public m(m mVar) {
            super((ViewGroup.MarginLayoutParams) mVar);
            this.ix = new Rect();
            this.l = true;
            this.k = false;
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 1100})
    public static abstract class q {
        public boolean dm;
        public boolean eb;
        public RecyclerView ix;
        public boolean k;
        public lg l;
        public View re;
        public int st = -1;
        public final st mi = new st(0, 0);

        public interface ix {
            PointF l(int i);
        }

        @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, 1916})
        public static class st {
            public Interpolator eb;
            public int ix;
            public int k;
            public int l;
            public int mi;
            public boolean re;
            public int st;

            public st(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            private void ix() {
                if (this.eb != null && this.l <= 0) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.l <= 0) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public void st(int i) {
                this.k = i;
            }

            public void update(int i, int i2, int i3, Interpolator interpolator) {
                this.st = i;
                this.ix = i2;
                this.l = i3;
                this.eb = interpolator;
                this.re = true;
            }

            public st(int i, int i2, int i3, Interpolator interpolator) {
                this.k = -1;
                this.re = false;
                this.mi = 0;
                this.st = i;
                this.ix = i2;
                this.l = i3;
                this.eb = interpolator;
            }

            public boolean st() {
                return this.k >= 0;
            }

            public void st(RecyclerView recyclerView) {
                int i = this.k;
                if (i >= 0) {
                    this.k = -1;
                    recyclerView.st(i);
                    this.re = false;
                    return;
                }
                if (this.re) {
                    ix();
                    Interpolator interpolator = this.eb;
                    if (interpolator == null) {
                        int i2 = this.l;
                        if (i2 == Integer.MIN_VALUE) {
                            recyclerView.dw.ix(this.st, this.ix);
                        } else {
                            recyclerView.dw.st(this.st, this.ix, i2);
                        }
                    } else {
                        recyclerView.dw.st(this.st, this.ix, this.l, interpolator);
                    }
                    int i3 = this.mi + 1;
                    this.mi = i3;
                    if (i3 > 10) {
                        com.byazt.hd.ax.k("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.re = false;
                    return;
                }
                this.mi = 0;
            }
        }

        public int dm() {
            return this.st;
        }

        public final void eb() {
            if (this.eb) {
                this.eb = false;
                st();
                this.ix.z.st = -1;
                this.re = null;
                this.st = -1;
                this.k = false;
                this.l.ix(this);
                this.l = null;
                this.ix = null;
            }
        }

        public void ix(View view) {
            if (st(view) == dm()) {
                this.re = view;
            }
        }

        public PointF k(int i) {
            Object k = k();
            if (k instanceof ix) {
                return ((ix) k).l(i);
            }
            com.byazt.hd.ax.ix("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + ix.class.getCanonicalName());
            return null;
        }

        public void l(int i) {
            this.st = i;
        }

        public int lg() {
            return this.ix.ax.q();
        }

        public boolean mi() {
            return this.eb;
        }

        public boolean re() {
            return this.k;
        }

        public abstract void st();

        public abstract void st(int i, int i2, g gVar, st stVar);

        public abstract void st(View view, g gVar, st stVar);

        public void st(RecyclerView recyclerView, lg lgVar) {
            if (this.dm) {
                com.byazt.hd.ax.ix("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.ix = recyclerView;
            this.l = lgVar;
            int i = this.st;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.z.st = i;
            this.eb = true;
            this.k = true;
            this.re = eb(dm());
            this.ix.dw.st();
            this.dm = true;
        }

        public lg k() {
            return this.l;
        }

        public View eb(int i) {
            return this.ix.ax.ix(i);
        }

        public void st(int i, int i2) {
            PointF k;
            RecyclerView recyclerView = this.ix;
            if (!this.eb || this.st == -1 || recyclerView == null) {
                eb();
            }
            if (this.k && this.re == null && this.l != null && (k = k(this.st)) != null) {
                float f = k.x;
                if (f != 0.0f || k.y != 0.0f) {
                    recyclerView.st((int) Math.signum(f), (int) Math.signum(k.y), (int[]) null);
                }
            }
            this.k = false;
            View view = this.re;
            if (view != null) {
                if (st(view) == this.st) {
                    st(this.re, recyclerView.z, this.mi);
                    this.mi.st(recyclerView);
                    eb();
                } else {
                    com.byazt.hd.ax.k("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.re = null;
                }
            }
            if (this.eb) {
                st(i, i2, recyclerView.z, this.mi);
                boolean st2 = this.mi.st();
                this.mi.st(recyclerView);
                if (st2) {
                    if (this.eb) {
                        this.k = true;
                        recyclerView.dw.st();
                    } else {
                        eb();
                    }
                }
            }
        }

        public int st(View view) {
            return this.ix.dm(view);
        }

        public void st(PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float sqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        lg lgVar = this.ax;
        if (lgVar != null) {
            return lgVar.st(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + st());
    }

    public void ix(int i2) {
        if (this.jf) {
            return;
        }
        lg lgVar = this.ax;
        if (lgVar == null) {
            com.byazt.hd.ax.k("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            lgVar.st(this, this.z, i2);
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MASK_STREAM_OPEN_TIME, AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT})
    public class f extends l {
        public f() {
        }

        public void ix() {
            if (RecyclerView.l) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f && recyclerView.iy) {
                    com.byazt.es.mi.st(recyclerView, recyclerView.m);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.i = true;
            recyclerView2.requestLayout();
        }

        @Override // com.byazt.li.RecyclerView.l
        public void st() {
            RecyclerView.this.st((String) null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.z.re = true;
            recyclerView.l(true);
            if (RecyclerView.this.re.k()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // com.byazt.li.RecyclerView.l
        public void st(int i, int i2, Object obj) {
            RecyclerView.this.st((String) null);
            if (RecyclerView.this.re.st(i, i2, obj)) {
                ix();
            }
        }
    }

    public String st() {
        return PPSLabelView.Code + super.toString() + ", adapter:" + this.t + ", layout:" + this.ax + ", context:" + getContext();
    }

    private boolean m(int i2, int i3) {
        st(this.zh);
        int[] iArr = this.zh;
        return (iArr[0] == i2 && iArr[1] == i3) ? false : true;
    }

    private void st(st stVar, boolean z, boolean z2) {
        st stVar2 = this.t;
        if (stVar2 != null) {
            stVar2.ix(this.gu);
        }
        if (!z || z2) {
            l();
        }
        this.re.st();
        st stVar3 = this.t;
        this.t = stVar;
        if (stVar != null) {
            stVar.st(this.gu);
        }
        this.eb.st(stVar3, this.t, z);
        this.z.re = true;
    }

    public int dm(View view) {
        p eb2 = eb(view);
        if (eb2 != null) {
            return eb2.k();
        }
        return -1;
    }

    public Rect lg(View view) {
        m mVar = (m) view.getLayoutParams();
        if (!mVar.l) {
            return mVar.ix;
        }
        if (this.z.st() && (mVar.l() || mVar.st())) {
            return mVar.ix;
        }
        Rect rect = mVar.ix;
        rect.set(0, 0, 0, 0);
        int size = this.e.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.v.set(0, 0, 0, 0);
            this.e.get(i2).st(this.v, view, this, this.z);
            int i3 = rect.left;
            Rect rect2 = this.v;
            rect.left = i3 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        mVar.l = false;
        return rect;
    }

    public void mi(int i2, int i3) {
        int l2 = this.mi.l();
        for (int i4 = 0; i4 < l2; i4++) {
            p eb2 = eb(this.mi.k(i4));
            if (eb2 != null && !eb2.L_() && eb2.l >= i2) {
                eb2.st(i3, false);
                this.z.re = true;
            }
        }
        this.eb.ix(i2, i3);
        requestLayout();
    }

    public void l(int i2, int i3) {
        boolean z;
        EdgeEffect edgeEffect = this.au;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            z = false;
        } else {
            this.au.onRelease();
            z = this.au.isFinished();
        }
        EdgeEffect edgeEffect2 = this.d;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.d.onRelease();
            z |= this.d.isFinished();
        }
        EdgeEffect edgeEffect3 = this.ds;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.ds.onRelease();
            z |= this.ds.isFinished();
        }
        EdgeEffect edgeEffect4 = this.o;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.o.onRelease();
            z |= this.o.isFinished();
        }
        if (z) {
            com.byazt.es.mi.l(this);
        }
    }

    public static RecyclerView m(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView m2 = m(viewGroup.getChildAt(i2));
            if (m2 != null) {
                return m2;
            }
        }
        return null;
    }

    public void dm(int i2, int i3) {
        this.sp++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX, scrollY);
        ax axVar = this.el;
        if (axVar != null) {
            axVar.st(this, i2, i3);
        }
        List<ax> list = this.ca;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.ca.get(size).st(this, i2, i3);
            }
        }
        this.sp--;
    }

    public void eb() {
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 != 1 || this.jf) {
            return;
        }
        this.g = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean ix(int i2, int i3) {
        lg lgVar = this.ax;
        if (lgVar == null) {
            com.byazt.hd.ax.k("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.jf) {
            return false;
        }
        int l2 = lgVar.l();
        boolean k2 = this.ax.k();
        if (l2 == 0 || Math.abs(i2) < this.gh) {
            i2 = 0;
        }
        if (!k2 || Math.abs(i3) < this.gh) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        float f2 = i2;
        float f3 = i3;
        if (!dispatchNestedPreFling(f2, f3)) {
            boolean z = l2 != 0 || k2;
            dispatchNestedFling(f2, f3, z);
            sl slVar = this.uj;
            if (slVar != null && slVar.st(i2, i3)) {
                return true;
            }
            if (z) {
                if (k2) {
                    l2 = (l2 == true ? 1 : 0) | 2;
                }
                lg(l2, 1);
                int i4 = this.jn;
                int max = Math.max(-i4, Math.min(i2, i4));
                int i5 = this.jn;
                this.dw.st(max, Math.max(-i5, Math.min(i3, i5)));
                return true;
            }
        }
        return false;
    }

    public void eb(int i2, int i3) {
        setMeasuredDimension(lg.st(i2, getPaddingLeft() + getPaddingRight(), com.byazt.es.mi.k(this)), lg.st(i3, getPaddingTop() + getPaddingBottom(), com.byazt.es.mi.eb(this)));
    }

    @Deprecated
    public int re(View view) {
        return mi(view);
    }

    public void re(int i2) {
        int ix2 = this.mi.ix();
        for (int i3 = 0; i3 < ix2; i3++) {
            this.mi.ix(i3).offsetLeftAndRight(i2);
        }
    }

    public int mi(View view) {
        p eb2 = eb(view);
        if (eb2 != null) {
            return eb2.eb();
        }
        return -1;
    }

    public static p eb(View view) {
        if (view == null) {
            return null;
        }
        return ((m) view.getLayoutParams()).st;
    }

    public void eb(int i2) {
        int ix2 = this.mi.ix();
        for (int i3 = 0; i3 < ix2; i3++) {
            this.mi.ix(i3).offsetTopAndBottom(i2);
        }
    }

    public void mi(int i2) {
        lg lgVar = this.ax;
        if (lgVar != null) {
            lgVar.v(i2);
        }
        ax axVar = this.el;
        if (axVar != null) {
            axVar.st(this, i2);
        }
        List<ax> list = this.ca;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.ca.get(size).st(this, i2);
            }
        }
    }

    public void st(v vVar) {
        if (this.nh == null) {
            this.nh = new ArrayList();
        }
        this.nh.add(vVar);
    }

    public void dm(int i2) {
        getScrollingChildHelper().l(i2);
    }

    public boolean st(View view) {
        eb();
        boolean re2 = this.mi.re(view);
        if (re2) {
            p eb2 = eb(view);
            this.eb.l(eb2);
            this.eb.ix(eb2);
        }
        st(!re2);
        return re2;
    }

    public void k(int i2, int i3) {
        if (i2 < 0) {
            mi();
            this.au.onAbsorb(-i2);
        } else if (i2 > 0) {
            dm();
            this.d.onAbsorb(i2);
        }
        if (i3 < 0) {
            lg();
            this.ds.onAbsorb(-i3);
        } else if (i3 > 0) {
            m();
            this.o.onAbsorb(i3);
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        com.byazt.es.mi.l(this);
    }

    private void l(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.n) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.n = motionEvent.getPointerId(i2);
            int x = (int) (motionEvent.getX(i2) + 0.5f);
            this.vz = x;
            this.oy = x;
            int y = (int) (motionEvent.getY(i2) + 0.5f);
            this.wg = y;
            this.qm = y;
        }
    }

    public boolean lg(int i2, int i3) {
        return getScrollingChildHelper().st(i2, i3);
    }

    private boolean ix(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (this.jz != null) {
            if (action != 0) {
                if (action == 3 || action == 1) {
                    this.jz = null;
                }
                return true;
            }
            this.jz = null;
        }
        if (action != 0) {
            int size = this.oj.size();
            for (int i2 = 0; i2 < size; i2++) {
                t tVar = this.oj.get(i2);
                if (tVar.st(this, motionEvent)) {
                    this.jz = tVar;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean lg(int i2) {
        return getScrollingChildHelper().st(i2);
    }

    public void st(dm dmVar, int i2) {
        lg lgVar = this.ax;
        if (lgVar != null) {
            lgVar.st("Cannot add item decoration during a scroll  or layout");
        }
        if (this.e.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i2 < 0) {
            this.e.add(dmVar);
        } else {
            this.e.add(i2, dmVar);
        }
        iy();
        requestLayout();
    }

    public void l(boolean z) {
        this.x = z | this.x;
        this.p = true;
        g();
    }

    public p k(View view) {
        View l2 = l(view);
        if (l2 == null) {
            return null;
        }
        return ix(l2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View l(android.view.View r3) {
        /*
            r2 = this;
        L0:
            android.view.ViewParent r0 = r3.getParent()
            if (r0 == 0) goto L10
            if (r0 == r2) goto L10
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L10
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            goto L0
        L10:
            if (r0 != r2) goto L13
            return r3
        L13:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.li.RecyclerView.l(android.view.View):android.view.View");
    }

    public void ix(boolean z) {
        int i2 = this.s - 1;
        this.s = i2;
        if (i2 <= 0) {
            this.s = 0;
            if (z) {
                wy();
                p();
            }
        }
    }

    public p k(int i2) {
        p pVar = null;
        if (this.p) {
            return null;
        }
        int l2 = this.mi.l();
        for (int i3 = 0; i3 < l2; i3++) {
            p eb2 = eb(this.mi.k(i3));
            if (eb2 != null && !eb2.iy() && k(eb2) == i2) {
                if (!this.mi.l(eb2.st)) {
                    return eb2;
                }
                pVar = eb2;
            }
        }
        return pVar;
    }

    public p l(int i2) {
        return st(i2, false);
    }

    public static void l(p pVar) {
        WeakReference<RecyclerView> weakReference = pVar.ix;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == pVar.st) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            pVar.ix = null;
        }
    }

    public void st(dm dmVar) {
        st(dmVar, -1);
    }

    public void st(ax axVar) {
        if (this.ca == null) {
            this.ca = new ArrayList();
        }
        this.ca.add(axVar);
    }

    public void ix(p pVar, re.ix ixVar, re.ix ixVar2) {
        eb(pVar);
        pVar.st(false);
        if (this.c.st(pVar, ixVar, ixVar2)) {
            ek();
        }
    }

    public int k(p pVar) {
        if (pVar.st(524) || !pVar.e()) {
            return -1;
        }
        return this.re.l(pVar.l);
    }

    public void st(int i2) {
        lg lgVar = this.ax;
        if (lgVar != null) {
            lgVar.k(i2);
            awakenScrollBars();
        }
    }

    public boolean ix(p pVar) {
        re reVar = this.c;
        return reVar == null || reVar.st(pVar, pVar.jf());
    }

    public p ix(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return eb(view);
    }

    public void st(int i2, int i3, int[] iArr) {
        eb();
        sl();
        com.byazt.zb.st.st("RV Scroll");
        st(this.z);
        int st2 = i2 != 0 ? this.ax.st(i2, this.eb, this.z) : 0;
        int ix2 = i3 != 0 ? this.ax.ix(i3, this.eb, this.z) : 0;
        com.byazt.zb.st.st();
        i();
        t();
        st(false);
        if (iArr != null) {
            iArr[0] = st2;
            iArr[1] = ix2;
        }
    }

    public boolean st(int i2, int i3, MotionEvent motionEvent) {
        int i4;
        int i5;
        int i6;
        int i7;
        k();
        if (this.t != null) {
            st(i2, i3, this.vr);
            int[] iArr = this.vr;
            int i8 = iArr[0];
            int i9 = iArr[1];
            i5 = i9;
            i6 = i8;
            i7 = i2 - i8;
            i4 = i3 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.e.isEmpty()) {
            invalidate();
        }
        int i10 = i4;
        if (st(i6, i5, i7, i4, this.eu, 0)) {
            int i11 = this.vz;
            int[] iArr2 = this.eu;
            int i12 = iArr2[0];
            this.vz = i11 - i12;
            int i13 = this.wg;
            int i14 = iArr2[1];
            this.wg = i13 - i14;
            if (motionEvent != null) {
                motionEvent.offsetLocation(i12, i14);
            }
            int[] iArr3 = this.wd;
            int i15 = iArr3[0];
            int[] iArr4 = this.eu;
            iArr3[0] = i15 + iArr4[0];
            iArr3[1] = iArr3[1] + iArr4[1];
        } else if (getOverScrollMode() != 2) {
            if (motionEvent != null && !com.byazt.es.mi.st(motionEvent, 8194)) {
                st(motionEvent.getX(), i7, motionEvent.getY(), i10);
            }
            l(i2, i3);
        }
        if (i6 != 0 || i5 != 0) {
            dm(i6, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i6 == 0 && i5 == 0) ? false : true;
    }

    public void st(boolean z) {
        if (this.b <= 0) {
            this.b = 1;
        }
        if (!z && !this.jf) {
            this.g = false;
        }
        if (this.b == 1) {
            if (z && this.g && !this.jf && this.ax != null && this.t != null) {
                e();
            }
            if (!this.jf) {
                this.g = false;
            }
        }
        this.b--;
    }

    public void st(int i2, int i3) {
        st(i2, i3, (Interpolator) null);
    }

    public void st(int i2, int i3, Interpolator interpolator) {
        lg lgVar = this.ax;
        if (lgVar == null) {
            com.byazt.hd.ax.k("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.jf) {
            return;
        }
        if (!lgVar.l()) {
            i2 = 0;
        }
        if (!this.ax.k()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        this.dw.st(i2, i3, interpolator);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 0
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            if (r1 >= 0) goto L21
            r6.mi()
            android.widget.EdgeEffect r1 = r6.au
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r2 - r9
            com.byazt.es.st.st(r1, r4, r9)
        L1f:
            r9 = r3
            goto L3c
        L21:
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 <= 0) goto L3b
            r6.dm()
            android.widget.EdgeEffect r1 = r6.d
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            com.byazt.es.st.st(r1, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L56
            r6.lg()
            android.widget.EdgeEffect r9 = r6.ds
            float r1 = -r10
            int r2 = r6.getHeight()
            float r2 = (float) r2
            float r1 = r1 / r2
            int r2 = r6.getWidth()
            float r2 = (float) r2
            float r7 = r7 / r2
            com.byazt.es.st.st(r9, r1, r7)
            goto L72
        L56:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 <= 0) goto L71
            r6.m()
            android.widget.EdgeEffect r9 = r6.o
            int r1 = r6.getHeight()
            float r1 = (float) r1
            float r1 = r10 / r1
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r2 = r2 - r7
            com.byazt.es.st.st(r9, r1, r2)
            goto L72
        L71:
            r3 = r9
        L72:
            if (r3 != 0) goto L7c
            int r7 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r7 != 0) goto L7c
            int r7 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r7 == 0) goto L7f
        L7c:
            com.byazt.es.mi.l(r6)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.li.RecyclerView.st(float, float, float, float):void");
    }

    public static <T> T st(T t2) {
        t2.getClass();
        return t2;
    }

    private boolean st(View view, View view2, int i2) {
        int i3;
        if (view2 == null || view2 == this || l(view2) == null) {
            return false;
        }
        if (view == null || l(view) == null) {
            return true;
        }
        this.v.set(0, 0, view.getWidth(), view.getHeight());
        this.rt.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.v);
        offsetDescendantRectToMyCoords(view2, this.rt);
        char c = 65535;
        int i4 = this.ax.iy() == 1 ? -1 : 1;
        Rect rect = this.v;
        int i5 = rect.left;
        Rect rect2 = this.rt;
        int i6 = rect2.left;
        if ((i5 < i6 || rect.right <= i6) && rect.right < rect2.right) {
            i3 = 1;
        } else {
            int i7 = rect.right;
            int i8 = rect2.right;
            i3 = ((i7 > i8 || i5 >= i8) && i5 > i6) ? -1 : 0;
        }
        int i9 = rect.top;
        int i10 = rect2.top;
        if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
            c = 1;
        } else {
            int i11 = rect.bottom;
            int i12 = rect2.bottom;
            if ((i11 <= i12 && i9 < i12) || i9 <= i10) {
                c = 0;
            }
        }
        if (i2 == 1) {
            return c < 0 || (c == 0 && i3 * i4 <= 0);
        }
        if (i2 == 2) {
            return c > 0 || (c == 0 && i3 * i4 >= 0);
        }
        if (i2 == 17) {
            return i3 < 0;
        }
        if (i2 == 33) {
            return c < 0;
        }
        if (i2 == 66) {
            return i3 > 0;
        }
        if (i2 == 130) {
            return c > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i2 + st());
    }

    private void st(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.v.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof m) {
            m mVar = (m) layoutParams;
            if (!mVar.l) {
                Rect rect = mVar.ix;
                Rect rect2 = this.v;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.v);
            offsetRectIntoDescendantCoords(view, this.v);
        }
        this.ax.st(this, view, this.v, !this.q, view2 == null);
    }

    public void st(String str) {
        if (ax()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + st());
            }
            throw new IllegalStateException(str);
        }
        if (this.sp > 0) {
            com.byazt.hd.ax.ix("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(st()));
        }
    }

    private boolean st(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 3 || action == 0) {
            this.jz = null;
        }
        int size = this.oj.size();
        for (int i2 = 0; i2 < size; i2++) {
            t tVar = this.oj.get(i2);
            if (tVar.st(this, motionEvent) && action != 3) {
                this.jz = tVar;
                return true;
            }
        }
        return false;
    }

    public final void st(g gVar) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.dw.st;
            gVar.ek = overScroller.getFinalX() - overScroller.getCurrX();
            gVar.e = overScroller.getFinalY() - overScroller.getCurrY();
        } else {
            gVar.ek = 0;
            gVar.e = 0;
        }
    }

    private void st(long j2, p pVar, p pVar2) {
        int ix2 = this.mi.ix();
        for (int i2 = 0; i2 < ix2; i2++) {
            p eb2 = eb(this.mi.ix(i2));
            if (eb2 != pVar && st(eb2) == j2) {
                st stVar = this.t;
                if (stVar != null && stVar.ix()) {
                    throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + eb2 + " \n View Holder 2:" + pVar + st());
                }
                throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + eb2 + " \n View Holder 2:" + pVar + st());
            }
        }
        com.byazt.hd.ax.k("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + pVar2 + " cannot be found but it is necessary for " + pVar + st());
    }

    public void st(p pVar, re.ix ixVar) {
        pVar.st(0, 8192);
        if (this.z.dm && pVar.dw() && !pVar.iy() && !pVar.L_()) {
            this.dm.st(st(pVar), pVar);
        }
        this.dm.st(pVar, ixVar);
    }

    private void st(int[] iArr) {
        int ix2 = this.mi.ix();
        if (ix2 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < ix2; i4++) {
            p eb2 = eb(this.mi.ix(i4));
            if (!eb2.L_()) {
                int k2 = eb2.k();
                if (k2 < i2) {
                    i2 = k2;
                }
                if (k2 > i3) {
                    i3 = k2;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    public long st(p pVar) {
        return this.t.ix() ? pVar.mi() : pVar.l;
    }

    public void st(p pVar, re.ix ixVar, re.ix ixVar2) {
        pVar.st(false);
        if (this.c.ix(pVar, ixVar, ixVar2)) {
            ek();
        }
    }

    private void st(p pVar, p pVar2, re.ix ixVar, re.ix ixVar2, boolean z, boolean z2) {
        pVar.st(false);
        if (z) {
            eb(pVar);
        }
        if (pVar != pVar2) {
            if (z2) {
                eb(pVar2);
            }
            pVar.dm = pVar2;
            eb(pVar);
            this.eb.l(pVar);
            pVar2.st(false);
            pVar2.lg = pVar;
        }
        if (this.c.st(pVar, pVar2, ixVar, ixVar2)) {
            ek();
        }
    }

    public void st(int i2, int i3, boolean z) {
        int i4 = i2 + i3;
        int l2 = this.mi.l();
        for (int i5 = 0; i5 < l2; i5++) {
            p eb2 = eb(this.mi.k(i5));
            if (eb2 != null && !eb2.L_()) {
                int i6 = eb2.l;
                if (i6 >= i4) {
                    eb2.st(-i3, z);
                    this.z.re = true;
                } else if (i6 >= i2) {
                    eb2.st(i2 - 1, -i3, z);
                    this.z.re = true;
                }
            }
        }
        this.eb.st(i2, i3, z);
        requestLayout();
    }

    public void st(int i2, int i3, Object obj) {
        int i4;
        int l2 = this.mi.l();
        int i5 = i2 + i3;
        for (int i6 = 0; i6 < l2; i6++) {
            View k2 = this.mi.k(i6);
            p eb2 = eb(k2);
            if (eb2 != null && !eb2.L_() && (i4 = eb2.l) >= i2 && i4 < i5) {
                eb2.ix(2);
                eb2.st(obj);
                ((m) k2.getLayoutParams()).l = true;
            }
        }
        this.eb.l(i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byazt.li.RecyclerView.p st(int r6, boolean r7) {
        /*
            r5 = this;
            com.byazt.li.ix r0 = r5.mi
            int r0 = r0.l()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L38
            com.byazt.li.ix r3 = r5.mi
            android.view.View r3 = r3.k(r2)
            com.byazt.li.RecyclerView$p r3 = eb(r3)
            if (r3 == 0) goto L35
            boolean r4 = r3.iy()
            if (r4 != 0) goto L35
            if (r7 == 0) goto L23
            int r4 = r3.l
            if (r4 == r6) goto L29
            goto L35
        L23:
            int r4 = r3.k()
            if (r4 != r6) goto L35
        L29:
            com.byazt.li.ix r1 = r5.mi
            android.view.View r4 = r3.st
            boolean r1 = r1.l(r4)
            if (r1 != 0) goto L34
            return r3
        L34:
            r1 = r3
        L35:
            int r2 = r2 + 1
            goto L8
        L38:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.li.RecyclerView.st(int, boolean):com.byazt.li.RecyclerView$p");
    }

    public p st(long j2) {
        st stVar = this.t;
        p pVar = null;
        if (stVar != null && stVar.ix()) {
            int l2 = this.mi.l();
            for (int i2 = 0; i2 < l2; i2++) {
                p eb2 = eb(this.mi.k(i2));
                if (eb2 != null && !eb2.iy() && eb2.mi() == j2) {
                    if (!this.mi.l(eb2.st)) {
                        return eb2;
                    }
                    pVar = eb2;
                }
            }
        }
        return pVar;
    }

    public static void st(View view, Rect rect) {
        m mVar = (m) view.getLayoutParams();
        Rect rect2 = mVar.ix;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) mVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) mVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin);
    }

    public boolean st(p pVar, int i2) {
        if (ax()) {
            pVar.ek = i2;
            this.ut.add(pVar);
            return false;
        }
        com.byazt.es.mi.st(pVar.st, i2);
        return true;
    }

    public boolean st(int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        return getScrollingChildHelper().st(i2, i3, i4, i5, iArr, i6);
    }

    public boolean st(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().st(i2, i3, iArr, iArr2, i4);
    }
}
