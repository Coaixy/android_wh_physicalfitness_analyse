package com.acse.ottn;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AndroidRuntimeException;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.acse.ottn.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class r4 extends j {
    public static ThreadLocal<f> A = new ThreadLocal<>();
    public static final ThreadLocal<ArrayList<r4>> B = new a();
    public static final ThreadLocal<ArrayList<r4>> C = new b();
    public static final ThreadLocal<ArrayList<r4>> D = new c();
    public static final ThreadLocal<ArrayList<r4>> E = new d();
    public static final ThreadLocal<ArrayList<r4>> F = new e();
    public static final Interpolator G = new AccelerateDecelerateInterpolator();
    public static final q4 H = new x1();
    public static final q4 I = new h1();
    public static long J = 10;
    public static final int K = 1;
    public static final int L = 2;
    public static final int M = -1;
    public static final long u = 10;
    public static final int v = 0;
    public static final int w = 1;
    public static final int x = 0;
    public static final int y = 1;
    public static final int z = 2;
    public long b;
    public long h;
    public l3[] s;
    public HashMap<String, l3> t;
    public long c = -1;
    public boolean d = false;
    public int e = 0;
    public float f = 0.0f;
    public boolean g = false;
    public int i = 0;
    public boolean j = false;
    public boolean k = false;
    public boolean l = false;
    public long m = 300;
    public long n = 0;
    public int o = 0;
    public int p = 1;
    public Interpolator q = G;
    public ArrayList<g> r = null;

    public class a extends ThreadLocal<ArrayList<r4>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<r4> initialValue() {
            return new ArrayList<>();
        }
    }

    public class b extends ThreadLocal<ArrayList<r4>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<r4> initialValue() {
            return new ArrayList<>();
        }
    }

    public class c extends ThreadLocal<ArrayList<r4>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<r4> initialValue() {
            return new ArrayList<>();
        }
    }

    public class d extends ThreadLocal<ArrayList<r4>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<r4> initialValue() {
            return new ArrayList<>();
        }
    }

    public class e extends ThreadLocal<ArrayList<r4>> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<r4> initialValue() {
            return new ArrayList<>();
        }
    }

    public static class f extends Handler {
        public f() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z;
            ArrayList arrayList = (ArrayList) r4.B.get();
            ArrayList arrayList2 = (ArrayList) r4.D.get();
            int i = message.what;
            if (i == 0) {
                ArrayList arrayList3 = (ArrayList) r4.C.get();
                z = arrayList.size() <= 0 && arrayList2.size() <= 0;
                while (arrayList3.size() > 0) {
                    ArrayList arrayList4 = (ArrayList) arrayList3.clone();
                    arrayList3.clear();
                    int size = arrayList4.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        r4 r4Var = (r4) arrayList4.get(i2);
                        if (r4Var.n == 0) {
                            r4Var.G();
                        } else {
                            arrayList2.add(r4Var);
                        }
                    }
                }
            } else if (i != 1) {
                return;
            } else {
                z = true;
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            ArrayList arrayList5 = (ArrayList) r4.F.get();
            ArrayList arrayList6 = (ArrayList) r4.E.get();
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                r4 r4Var2 = (r4) arrayList2.get(i3);
                if (r4Var2.d(currentAnimationTimeMillis)) {
                    arrayList5.add(r4Var2);
                }
            }
            int size3 = arrayList5.size();
            if (size3 > 0) {
                for (int i4 = 0; i4 < size3; i4++) {
                    r4 r4Var3 = (r4) arrayList5.get(i4);
                    r4Var3.G();
                    r4Var3.j = true;
                    arrayList2.remove(r4Var3);
                }
                arrayList5.clear();
            }
            int size4 = arrayList.size();
            int i5 = 0;
            while (i5 < size4) {
                r4 r4Var4 = (r4) arrayList.get(i5);
                if (r4Var4.c(currentAnimationTimeMillis)) {
                    arrayList6.add(r4Var4);
                }
                if (arrayList.size() == size4) {
                    i5++;
                } else {
                    size4--;
                    arrayList6.remove(r4Var4);
                }
            }
            if (arrayList6.size() > 0) {
                for (int i6 = 0; i6 < arrayList6.size(); i6++) {
                    ((r4) arrayList6.get(i6)).t();
                }
                arrayList6.clear();
            }
            if (z) {
                if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                    return;
                }
                sendEmptyMessageDelayed(1, Math.max(0L, r4.J - (AnimationUtils.currentAnimationTimeMillis() - currentAnimationTimeMillis)));
            }
        }

        public /* synthetic */ f(a aVar) {
            this();
        }
    }

    public interface g {
        void a(r4 r4Var);
    }

    public static void g(long j) {
        J = j;
    }

    public static void r() {
        B.get().clear();
        C.get().clear();
        D.get().clear();
    }

    public static int w() {
        return B.get().size();
    }

    public static long y() {
        return J;
    }

    public int A() {
        return this.o;
    }

    public int B() {
        return this.p;
    }

    public l3[] C() {
        return this.s;
    }

    public void D() {
        if (this.l) {
            return;
        }
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            this.s[i].d();
        }
        this.l = true;
    }

    public void E() {
        ArrayList<g> arrayList = this.r;
        if (arrayList == null) {
            return;
        }
        arrayList.clear();
        this.r = null;
    }

    public void F() {
        this.d = !this.d;
        if (this.i != 1) {
            a(true);
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.b = currentAnimationTimeMillis - (this.m - (currentAnimationTimeMillis - this.b));
    }

    public final void G() {
        ArrayList<j.a> arrayList;
        D();
        B.get().add(this);
        if (this.n <= 0 || (arrayList = this.f2036a) == null) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) arrayList.clone();
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            ((j.a) arrayList2.get(i)).a(this);
        }
    }

    @Override // com.acse.ottn.j
    public void cancel() {
        ArrayList<j.a> arrayList;
        if (this.i != 0 || C.get().contains(this) || D.get().contains(this)) {
            if (this.j && (arrayList = this.f2036a) != null) {
                Iterator it = ((ArrayList) arrayList.clone()).iterator();
                while (it.hasNext()) {
                    ((j.a) it.next()).d(this);
                }
            }
            t();
        }
    }

    public final boolean d(long j) {
        if (!this.g) {
            this.g = true;
            this.h = j;
            return false;
        }
        long j2 = j - this.h;
        long j3 = this.n;
        if (j2 <= j3) {
            return false;
        }
        this.b = j - (j2 - j3);
        this.i = 1;
        return true;
    }

    public void e(long j) {
        D();
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.i != 1) {
            this.c = j;
            this.i = 2;
        }
        this.b = currentAnimationTimeMillis - j;
        c(currentAnimationTimeMillis);
    }

    @Override // com.acse.ottn.j
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public r4 a(long j) {
        if (j >= 0) {
            this.m = j;
            return this;
        }
        throw new IllegalArgumentException("Animators cannot have negative duration: " + j);
    }

    @Override // com.acse.ottn.j
    public void k() {
        a(false);
    }

    @Override // com.acse.ottn.j
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public r4 clone() {
        r4 r4Var = (r4) super.clone();
        ArrayList<g> arrayList = this.r;
        if (arrayList != null) {
            r4Var.r = new ArrayList<>();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                r4Var.r.add(arrayList.get(i));
            }
        }
        r4Var.c = -1L;
        r4Var.d = false;
        r4Var.e = 0;
        r4Var.l = false;
        r4Var.i = 0;
        r4Var.g = false;
        l3[] l3VarArr = this.s;
        if (l3VarArr != null) {
            int length = l3VarArr.length;
            r4Var.s = new l3[length];
            r4Var.t = new HashMap<>(length);
            for (int i2 = 0; i2 < length; i2++) {
                l3 clone = l3VarArr[i2].clone();
                r4Var.s[i2] = clone;
                r4Var.t.put(clone.c(), clone);
            }
        }
        return r4Var;
    }

    public final void t() {
        ArrayList<j.a> arrayList;
        B.get().remove(this);
        C.get().remove(this);
        D.get().remove(this);
        this.i = 0;
        if (this.j && (arrayList = this.f2036a) != null) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ((j.a) arrayList2.get(i)).b(this);
            }
        }
        this.j = false;
        this.k = false;
    }

    public String toString() {
        String str = "ValueAnimator@" + Integer.toHexString(hashCode());
        if (this.s != null) {
            for (int i = 0; i < this.s.length; i++) {
                str = str + "\n    " + this.s[i].toString();
            }
        }
        return str;
    }

    public float u() {
        return this.f;
    }

    public Object v() {
        l3[] l3VarArr = this.s;
        if (l3VarArr == null || l3VarArr.length <= 0) {
            return null;
        }
        return l3VarArr[0].b();
    }

    public long x() {
        if (!this.l || this.i == 0) {
            return 0L;
        }
        return AnimationUtils.currentAnimationTimeMillis() - this.b;
    }

    public Interpolator z() {
        return this.q;
    }

    public void b(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        l3[] l3VarArr = this.s;
        if (l3VarArr == null || l3VarArr.length == 0) {
            b(l3.a("", iArr));
        } else {
            l3VarArr[0].a(iArr);
        }
        this.l = false;
    }

    @Override // com.acse.ottn.j
    public long c() {
        return this.m;
    }

    @Override // com.acse.ottn.j
    public boolean g() {
        return this.k;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(long r11) {
        /*
            r10 = this;
            int r0 = r10.i
            r1 = 0
            r3 = 1
            if (r0 != 0) goto L1a
            r10.i = r3
            long r4 = r10.c
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L12
            r10.b = r11
            goto L1a
        L12:
            long r4 = r11 - r4
            r10.b = r4
            r4 = -1
            r10.c = r4
        L1a:
            int r0 = r10.i
            r4 = 2
            r5 = 0
            if (r0 == r3) goto L23
            if (r0 == r4) goto L23
            goto L81
        L23:
            long r6 = r10.m
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 <= 0) goto L32
            long r8 = r10.b
            long r11 = r11 - r8
            float r11 = (float) r11
            float r12 = (float) r6
            float r11 = r11 / r12
            goto L33
        L32:
            r11 = r1
        L33:
            int r12 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r12 < 0) goto L76
            int r12 = r10.e
            int r0 = r10.o
            if (r12 < r0) goto L46
            r12 = -1
            if (r0 != r12) goto L41
            goto L46
        L41:
            float r11 = java.lang.Math.min(r11, r1)
            goto L77
        L46:
            java.util.ArrayList<com.acse.ottn.j$a> r12 = r10.f2036a
            if (r12 == 0) goto L5f
            int r12 = r12.size()
            r0 = r5
        L4f:
            if (r0 >= r12) goto L5f
            java.util.ArrayList<com.acse.ottn.j$a> r2 = r10.f2036a
            java.lang.Object r2 = r2.get(r0)
            com.acse.ottn.j$a r2 = (com.acse.ottn.j.a) r2
            r2.c(r10)
            int r0 = r0 + 1
            goto L4f
        L5f:
            int r12 = r10.p
            if (r12 != r4) goto L68
            boolean r12 = r10.d
            r12 = r12 ^ r3
            r10.d = r12
        L68:
            int r12 = r10.e
            int r0 = (int) r11
            int r12 = r12 + r0
            r10.e = r12
            float r11 = r11 % r1
            long r2 = r10.b
            long r6 = r10.m
            long r2 = r2 + r6
            r10.b = r2
        L76:
            r3 = r5
        L77:
            boolean r12 = r10.d
            if (r12 == 0) goto L7d
            float r11 = r1 - r11
        L7d:
            r10.a(r11)
            r5 = r3
        L81:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.acse.ottn.r4.c(long):boolean");
    }

    @Override // com.acse.ottn.j
    public boolean f() {
        return this.i == 1 || this.j;
    }

    public static r4 a(int... iArr) {
        r4 r4Var = new r4();
        r4Var.b(iArr);
        return r4Var;
    }

    public static r4 a(float... fArr) {
        r4 r4Var = new r4();
        r4Var.b(fArr);
        return r4Var;
    }

    public void b(float... fArr) {
        if (fArr == null || fArr.length == 0) {
            return;
        }
        l3[] l3VarArr = this.s;
        if (l3VarArr != null && l3VarArr.length != 0) {
            l3VarArr[0].a(fArr);
        } else {
            b(l3.a("", fArr));
        }
        this.l = false;
    }

    @Override // com.acse.ottn.j
    public long e() {
        return this.n;
    }

    public static r4 a(l3... l3VarArr) {
        r4 r4Var = new r4();
        r4Var.b(l3VarArr);
        return r4Var;
    }

    public static r4 a(q4 q4Var, Object... objArr) {
        r4 r4Var = new r4();
        r4Var.a(objArr);
        r4Var.a(q4Var);
        return r4Var;
    }

    public void b(l3... l3VarArr) {
        int length = l3VarArr.length;
        this.s = l3VarArr;
        this.t = new HashMap<>(length);
        for (l3 l3Var : l3VarArr) {
            this.t.put(l3Var.c(), l3Var);
        }
        this.l = false;
    }

    public void a(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        l3[] l3VarArr = this.s;
        if (l3VarArr != null && l3VarArr.length != 0) {
            l3VarArr[0].a(objArr);
        } else {
            b(l3.a("", (q4) null, objArr));
        }
        this.l = false;
    }

    @Override // com.acse.ottn.j
    public void b(long j) {
        this.n = j;
    }

    public Object a(String str) {
        l3 l3Var = this.t.get(str);
        if (l3Var != null) {
            return l3Var.b();
        }
        return null;
    }

    public void b(int i) {
        this.p = i;
    }

    public void b(g gVar) {
        ArrayList<g> arrayList = this.r;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(gVar);
        if (this.r.size() == 0) {
            this.r = null;
        }
    }

    public void a(int i) {
        this.o = i;
    }

    public void a(g gVar) {
        if (this.r == null) {
            this.r = new ArrayList<>();
        }
        this.r.add(gVar);
    }

    @Override // com.acse.ottn.j
    public void b() {
        if (!B.get().contains(this) && !C.get().contains(this)) {
            this.g = false;
            G();
        } else if (!this.l) {
            D();
        }
        int i = this.o;
        if (i > 0 && (i & 1) == 1) {
            a(0.0f);
        } else {
            a(1.0f);
        }
        t();
    }

    @Override // com.acse.ottn.j
    public void a(Interpolator interpolator) {
        if (interpolator != null) {
            this.q = interpolator;
        } else {
            this.q = new LinearInterpolator();
        }
    }

    public void a(q4 q4Var) {
        l3[] l3VarArr;
        if (q4Var == null || (l3VarArr = this.s) == null || l3VarArr.length <= 0) {
            return;
        }
        l3VarArr[0].a(q4Var);
    }

    public final void a(boolean z2) {
        if (Looper.myLooper() != null) {
            this.d = z2;
            this.e = 0;
            this.i = 0;
            this.k = true;
            this.g = false;
            C.get().add(this);
            if (this.n == 0) {
                e(x());
                this.i = 0;
                this.j = true;
                ArrayList<j.a> arrayList = this.f2036a;
                if (arrayList != null) {
                    ArrayList arrayList2 = (ArrayList) arrayList.clone();
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        ((j.a) arrayList2.get(i)).a(this);
                    }
                }
            }
            f fVar = A.get();
            if (fVar == null) {
                fVar = new f(null);
                A.set(fVar);
            }
            fVar.sendEmptyMessage(0);
            return;
        }
        throw new AndroidRuntimeException("Animators may only be run on Looper threads");
    }

    public void a(float f2) {
        float interpolation = this.q.getInterpolation(f2);
        this.f = interpolation;
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            this.s[i].a(interpolation);
        }
        ArrayList<g> arrayList = this.r;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.r.get(i2).a(this);
            }
        }
    }
}
