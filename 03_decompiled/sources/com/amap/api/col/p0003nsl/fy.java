package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fy {

    /* renamed from: a, reason: collision with root package name */
    Object f2630a;
    a b;

    public interface a {
        Object a(Context context, Interpolator interpolator);

        void a(Object obj, int i, int i2, int i3, int i4, int i5);

        boolean a(Object obj);

        int b(Object obj);

        int c(Object obj);

        boolean d(Object obj);

        void e(Object obj);

        int f(Object obj);

        int g(Object obj);
    }

    public static class b implements a {
        @Override // com.amap.api.col.3nsl.fy.a
        public final Object a(Context context, Interpolator interpolator) {
            return interpolator != null ? new Scroller(context, interpolator) : new Scroller(context);
        }

        @Override // com.amap.api.col.3nsl.fy.a
        public final int b(Object obj) {
            return ((Scroller) obj).getCurrX();
        }

        @Override // com.amap.api.col.3nsl.fy.a
        public final int c(Object obj) {
            return ((Scroller) obj).getCurrY();
        }

        @Override // com.amap.api.col.3nsl.fy.a
        public final boolean d(Object obj) {
            return ((Scroller) obj).computeScrollOffset();
        }

        @Override // com.amap.api.col.3nsl.fy.a
        public final void e(Object obj) {
            ((Scroller) obj).abortAnimation();
        }

        @Override // com.amap.api.col.3nsl.fy.a
        public final int f(Object obj) {
            return ((Scroller) obj).getFinalX();
        }

        @Override // com.amap.api.col.3nsl.fy.a
        public final int g(Object obj) {
            return ((Scroller) obj).getFinalY();
        }

        @Override // com.amap.api.col.3nsl.fy.a
        public final boolean a(Object obj) {
            return ((Scroller) obj).isFinished();
        }

        @Override // com.amap.api.col.3nsl.fy.a
        public final void a(Object obj, int i, int i2, int i3, int i4, int i5) {
            ((Scroller) obj).startScroll(i, i2, i3, i4, i5);
        }
    }

    private fy(Context context, Interpolator interpolator) {
        this(context, interpolator, (byte) 0);
    }

    public static fy a(Context context, Interpolator interpolator) {
        return new fy(context, interpolator);
    }

    public final int b() {
        return this.b.b(this.f2630a);
    }

    public final int c() {
        return this.b.c(this.f2630a);
    }

    public final int d() {
        return this.b.f(this.f2630a);
    }

    public final int e() {
        return this.b.g(this.f2630a);
    }

    public final boolean f() {
        return this.b.d(this.f2630a);
    }

    public final void g() {
        this.b.e(this.f2630a);
    }

    private fy(Context context, Interpolator interpolator, byte b2) {
        b bVar = new b();
        this.b = bVar;
        this.f2630a = bVar.a(context, interpolator);
    }

    public final boolean a() {
        return this.b.a(this.f2630a);
    }

    public final void a(int i, int i2, int i3, int i4, int i5) {
        this.b.a(this.f2630a, i, i2, i3, i4, i5);
    }
}
