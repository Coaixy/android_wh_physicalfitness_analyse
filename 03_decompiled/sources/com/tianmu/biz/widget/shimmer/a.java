package com.tianmu.biz.widget.shimmer;

import android.content.res.TypedArray;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import com.tianmu.c.g.j1;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    final float[] f10467a = new float[4];
    final int[] b = new int[4];
    int c;

    @ColorInt
    int d;

    @ColorInt
    int e;
    int f;
    int g;
    int h;
    float i;
    float j;
    float k;
    float l;
    float m;
    boolean n;
    boolean o;
    boolean p;
    int q;
    int r;
    long s;
    long t;

    /* renamed from: com.tianmu.biz.widget.shimmer.a$a, reason: collision with other inner class name */
    public static class C1058a extends b<C1058a> {
        public C1058a() {
            this.f10468a.p = true;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tianmu.biz.widget.shimmer.a.b
        public C1058a b() {
            return this;
        }
    }

    public static abstract class b<T extends b<T>> {

        /* renamed from: a, reason: collision with root package name */
        final a f10468a = new a();

        private static float a(float f, float f2, float f3) {
            return Math.min(f2, Math.max(f, f3));
        }

        public abstract T b();

        public T b(float f) {
            if (f >= 0.0f) {
                this.f10468a.l = f;
                return b();
            }
            throw new IllegalArgumentException("Given invalid dropoff value: " + f);
        }

        public T c(float f) {
            if (f >= 0.0f) {
                this.f10468a.j = f;
                return b();
            }
            throw new IllegalArgumentException("Given invalid height ratio: " + f);
        }

        public T d(@FloatRange(from = 0.0d, to = 1.0d) float f) {
            int a2 = (int) (a(0.0f, 1.0f, f) * 255.0f);
            a aVar = this.f10468a;
            aVar.d = (a2 << 24) | (aVar.d & ViewCompat.MEASURED_SIZE_MASK);
            return b();
        }

        public T e(float f) {
            if (f >= 0.0f) {
                this.f10468a.k = f;
                return b();
            }
            throw new IllegalArgumentException("Given invalid intensity value: " + f);
        }

        public T f(float f) {
            this.f10468a.m = f;
            return b();
        }

        public T g(float f) {
            if (f >= 0.0f) {
                this.f10468a.i = f;
                return b();
            }
            throw new IllegalArgumentException("Given invalid width ratio: " + f);
        }

        public T a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
            int a2 = (int) (a(0.0f, 1.0f, f) * 255.0f);
            a aVar = this.f10468a;
            aVar.e = (a2 << 24) | (aVar.e & ViewCompat.MEASURED_SIZE_MASK);
            return b();
        }

        public T b(@Px int i) {
            if (i >= 0) {
                this.f10468a.h = i;
                return b();
            }
            throw new IllegalArgumentException("Given invalid height: " + i);
        }

        public T c(@Px int i) {
            if (i >= 0) {
                this.f10468a.g = i;
                return b();
            }
            throw new IllegalArgumentException("Given invalid width: " + i);
        }

        public T d(int i) {
            this.f10468a.q = i;
            return b();
        }

        public T e(int i) {
            this.f10468a.r = i;
            return b();
        }

        public T f(int i) {
            this.f10468a.f = i;
            return b();
        }

        public T a(int i) {
            this.f10468a.c = i;
            return b();
        }

        public T b(long j) {
            if (j >= 0) {
                this.f10468a.t = j;
                return b();
            }
            throw new IllegalArgumentException("Given a negative repeat delay: " + j);
        }

        public T a(long j) {
            if (j >= 0) {
                this.f10468a.s = j;
                return b();
            }
            throw new IllegalArgumentException("Given a negative duration: " + j);
        }

        public T b(boolean z) {
            this.f10468a.n = z;
            return b();
        }

        public T a(TypedArray typedArray) {
            int i = j1.b.b;
            if (typedArray.hasValue(i)) {
                b(typedArray.getBoolean(i, this.f10468a.n));
            }
            int i2 = j1.b.c;
            if (typedArray.hasValue(i2)) {
                a(typedArray.getBoolean(i2, this.f10468a.o));
            }
            int i3 = j1.b.d;
            if (typedArray.hasValue(i3)) {
                a(typedArray.getFloat(i3, 0.3f));
            }
            int i4 = j1.b.e;
            if (typedArray.hasValue(i4)) {
                d(typedArray.getFloat(i4, 1.0f));
            }
            if (typedArray.hasValue(j1.b.f)) {
                a(typedArray.getInt(r0, (int) this.f10468a.s));
            }
            int i5 = j1.b.g;
            if (typedArray.hasValue(i5)) {
                d(typedArray.getInt(i5, this.f10468a.q));
            }
            if (typedArray.hasValue(j1.b.h)) {
                b(typedArray.getInt(r0, (int) this.f10468a.t));
            }
            int i6 = j1.b.i;
            if (typedArray.hasValue(i6)) {
                e(typedArray.getInt(i6, this.f10468a.r));
            }
            int i7 = j1.b.j;
            if (typedArray.hasValue(i7)) {
                int i8 = typedArray.getInt(i7, this.f10468a.c);
                if (i8 != 1) {
                    int i9 = 2;
                    if (i8 != 2) {
                        i9 = 3;
                        if (i8 != 3) {
                            a(0);
                        }
                    }
                    a(i9);
                } else {
                    a(1);
                }
            }
            int i10 = j1.b.k;
            if (typedArray.hasValue(i10)) {
                if (typedArray.getInt(i10, this.f10468a.f) != 1) {
                    f(0);
                } else {
                    f(1);
                }
            }
            int i11 = j1.b.l;
            if (typedArray.hasValue(i11)) {
                b(typedArray.getFloat(i11, this.f10468a.l));
            }
            int i12 = j1.b.m;
            if (typedArray.hasValue(i12)) {
                c(typedArray.getDimensionPixelSize(i12, this.f10468a.g));
            }
            int i13 = j1.b.n;
            if (typedArray.hasValue(i13)) {
                b(typedArray.getDimensionPixelSize(i13, this.f10468a.h));
            }
            int i14 = j1.b.o;
            if (typedArray.hasValue(i14)) {
                e(typedArray.getFloat(i14, this.f10468a.k));
            }
            int i15 = j1.b.p;
            if (typedArray.hasValue(i15)) {
                g(typedArray.getFloat(i15, this.f10468a.i));
            }
            int i16 = j1.b.q;
            if (typedArray.hasValue(i16)) {
                c(typedArray.getFloat(i16, this.f10468a.j));
            }
            int i17 = j1.b.r;
            if (typedArray.hasValue(i17)) {
                f(typedArray.getFloat(i17, this.f10468a.m));
            }
            return b();
        }

        public T a(boolean z) {
            this.f10468a.o = z;
            return b();
        }

        public a a() {
            this.f10468a.a();
            this.f10468a.b();
            return this.f10468a;
        }
    }

    public static class c extends b<c> {
        public c() {
            this.f10468a.p = false;
        }

        public c g(@ColorInt int i) {
            a aVar = this.f10468a;
            aVar.e = (i & ViewCompat.MEASURED_SIZE_MASK) | (aVar.e & (-16777216));
            return b();
        }

        public c h(@ColorInt int i) {
            this.f10468a.d = i;
            return b();
        }

        @Override // com.tianmu.biz.widget.shimmer.a.b
        public c a(TypedArray typedArray) {
            super.a(typedArray);
            int i = j1.b.s;
            if (typedArray.hasValue(i)) {
                g(typedArray.getColor(i, this.f10468a.e));
            }
            int i2 = j1.b.t;
            if (typedArray.hasValue(i2)) {
                h(typedArray.getColor(i2, this.f10468a.d));
            }
            return b();
        }

        @Override // com.tianmu.biz.widget.shimmer.a.b
        public c b() {
            return this;
        }
    }

    public a() {
        new RectF();
        this.c = 0;
        this.d = -1;
        this.e = 1291845631;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 1.0f;
        this.j = 1.0f;
        this.k = 0.0f;
        this.l = 0.5f;
        this.m = 20.0f;
        this.n = true;
        this.o = true;
        this.p = true;
        this.q = -1;
        this.r = 1;
        this.s = 1000L;
    }

    public int a(int i) {
        int i2 = this.h;
        return i2 > 0 ? i2 : Math.round(this.j * i);
    }

    public int b(int i) {
        int i2 = this.g;
        return i2 > 0 ? i2 : Math.round(this.i * i);
    }

    public void a() {
        if (this.f != 1) {
            int[] iArr = this.b;
            int i = this.e;
            iArr[0] = i;
            int i2 = this.d;
            iArr[1] = i2;
            iArr[2] = i2;
            iArr[3] = i;
            return;
        }
        int[] iArr2 = this.b;
        int i3 = this.d;
        iArr2[0] = i3;
        iArr2[1] = i3;
        int i4 = this.e;
        iArr2[2] = i4;
        iArr2[3] = i4;
    }

    public void b() {
        if (this.f != 1) {
            this.f10467a[0] = Math.max(((1.0f - this.k) - this.l) / 2.0f, 0.0f);
            this.f10467a[1] = Math.max(((1.0f - this.k) - 0.001f) / 2.0f, 0.0f);
            this.f10467a[2] = Math.min(((this.k + 1.0f) + 0.001f) / 2.0f, 1.0f);
            this.f10467a[3] = Math.min(((this.k + 1.0f) + this.l) / 2.0f, 1.0f);
            return;
        }
        float[] fArr = this.f10467a;
        fArr[0] = 0.0f;
        fArr[1] = Math.min(this.k, 1.0f);
        this.f10467a[2] = Math.min(this.k + this.l, 1.0f);
        this.f10467a[3] = 1.0f;
    }
}
