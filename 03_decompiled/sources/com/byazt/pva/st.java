package com.byazt.pva;

import android.view.animation.Interpolator;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.huawei.hms.ads.nativead.DetailedCreativeType;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st<K, A> {
    public final l<K> eb;
    public com.byazt.zja.l<A> l;
    public final List<InterfaceC0251st> st = new ArrayList(1);
    public boolean k = false;
    public float ix = 0.0f;
    public A re = null;
    public float mi = -1.0f;
    public float dm = -1.0f;

    @com.byazt.od.st(st = {0, 1, 1302, DetailedCreativeType.SMALL_IMG})
    public static final class eb<T> implements l<T> {
        public float ix = -1.0f;
        public final com.byazt.zja.st<T> st;

        public eb(List<? extends com.byazt.zja.st<T>> list) {
            this.st = list.get(0);
        }

        @Override // com.byazt.pva.st.l
        public com.byazt.zja.st<T> ix() {
            return this.st;
        }

        @Override // com.byazt.pva.st.l
        public float k() {
            return this.st.k();
        }

        @Override // com.byazt.pva.st.l
        public float l() {
            return this.st.l();
        }

        @Override // com.byazt.pva.st.l
        public boolean st() {
            return false;
        }

        @Override // com.byazt.pva.st.l
        public boolean ix(float f) {
            if (this.ix == f) {
                return true;
            }
            this.ix = f;
            return false;
        }

        @Override // com.byazt.pva.st.l
        public boolean st(float f) {
            return !this.st.eb();
        }
    }

    @com.byazt.od.st(st = {0, 1, 1302, 100})
    public static final class ix<T> implements l<T> {
        private ix() {
        }

        @Override // com.byazt.pva.st.l
        public com.byazt.zja.st<T> ix() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.byazt.pva.st.l
        public float k() {
            return 1.0f;
        }

        @Override // com.byazt.pva.st.l
        public float l() {
            return 0.0f;
        }

        @Override // com.byazt.pva.st.l
        public boolean st() {
            return true;
        }

        @Override // com.byazt.pva.st.l
        public boolean ix(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.byazt.pva.st.l
        public boolean st(float f) {
            return false;
        }
    }

    @com.byazt.od.st(st = {0, 1, 1302, 68})
    public static final class k<T> implements l<T> {
        public final List<? extends com.byazt.zja.st<T>> st;
        public com.byazt.zja.st<T> l = null;
        public float k = -1.0f;
        public com.byazt.zja.st<T> ix = l(0.0f);

        public k(List<? extends com.byazt.zja.st<T>> list) {
            this.st = list;
        }

        private com.byazt.zja.st<T> l(float f) {
            com.byazt.zja.st<T> stVar = this.st.get(r0.size() - 1);
            if (f >= stVar.l()) {
                return stVar;
            }
            for (int size = this.st.size() - 2; size > 0; size--) {
                com.byazt.zja.st<T> stVar2 = this.st.get(size);
                if (this.ix != stVar2 && stVar2.st(f)) {
                    return stVar2;
                }
            }
            return this.st.get(0);
        }

        @Override // com.byazt.pva.st.l
        public com.byazt.zja.st<T> ix() {
            return this.ix;
        }

        @Override // com.byazt.pva.st.l
        public float k() {
            return this.st.get(r0.size() - 1).k();
        }

        @Override // com.byazt.pva.st.l
        public boolean st() {
            return false;
        }

        @Override // com.byazt.pva.st.l
        public boolean ix(float f) {
            com.byazt.zja.st<T> stVar = this.l;
            com.byazt.zja.st<T> stVar2 = this.ix;
            if (stVar == stVar2 && this.k == f) {
                return true;
            }
            this.l = stVar2;
            this.k = f;
            return false;
        }

        @Override // com.byazt.pva.st.l
        public boolean st(float f) {
            if (this.ix.st(f)) {
                return !this.ix.eb();
            }
            this.ix = l(f);
            return true;
        }

        @Override // com.byazt.pva.st.l
        public float l() {
            return this.st.get(0).l();
        }
    }

    public interface l<T> {
        com.byazt.zja.st<T> ix();

        boolean ix(float f);

        @FloatRange(from = 0.0d, to = 1.0d)
        float k();

        @FloatRange(from = 0.0d, to = 1.0d)
        float l();

        boolean st();

        boolean st(float f);
    }

    /* renamed from: com.byazt.pva.st$st, reason: collision with other inner class name */
    public interface InterfaceC0251st {
        void st();
    }

    public st(List<? extends com.byazt.zja.st<K>> list) {
        this.eb = st(list);
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    private float lg() {
        if (this.mi == -1.0f) {
            this.mi = this.eb.l();
        }
        return this.mi;
    }

    public float dm() {
        return this.ix;
    }

    public float eb() {
        com.byazt.zja.st<K> l2 = l();
        if (l2 == null || l2.eb()) {
            return 0.0f;
        }
        return l2.l.getInterpolation(k());
    }

    public void ix() {
        for (int i = 0; i < this.st.size(); i++) {
            this.st.get(i).st();
        }
    }

    public float k() {
        if (this.k) {
            return 0.0f;
        }
        com.byazt.zja.st<K> l2 = l();
        if (l2.eb()) {
            return 0.0f;
        }
        return (this.ix - l2.l()) / (l2.k() - l2.l());
    }

    public com.byazt.zja.st<K> l() {
        com.byazt.ya.eb.st("BaseKeyframeAnimation#getCurrentKeyframe");
        com.byazt.zja.st<K> ix2 = this.eb.ix();
        com.byazt.ya.eb.ix("BaseKeyframeAnimation#getCurrentKeyframe");
        return ix2;
    }

    public A mi() {
        float k2 = k();
        if (this.l == null && this.eb.ix(k2)) {
            return this.re;
        }
        com.byazt.zja.st<K> l2 = l();
        Interpolator interpolator = l2.k;
        A st = (interpolator == null || l2.eb == null) ? st(l2, eb()) : st(l2, k2, interpolator.getInterpolation(k2), l2.eb.getInterpolation(k2));
        this.re = st;
        return st;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float re() {
        if (this.dm == -1.0f) {
            this.dm = this.eb.k();
        }
        return this.dm;
    }

    public abstract A st(com.byazt.zja.st<K> stVar, float f);

    public void st() {
        this.k = true;
    }

    public void st(InterfaceC0251st interfaceC0251st) {
        this.st.add(interfaceC0251st);
    }

    public void st(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.eb.st()) {
            return;
        }
        if (f < lg()) {
            f = lg();
        } else if (f > re()) {
            f = re();
        }
        if (f == this.ix) {
            return;
        }
        this.ix = f;
        if (this.eb.st(f)) {
            ix();
        }
    }

    public A st(com.byazt.zja.st<K> stVar, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> l<T> st(List<? extends com.byazt.zja.st<T>> list) {
        if (list.isEmpty()) {
            return new ix();
        }
        if (list.size() == 1) {
            return new eb(list);
        }
        return new k(list);
    }
}
