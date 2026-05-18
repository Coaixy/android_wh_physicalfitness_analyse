package com.opos.exoplayer.core.g;

import android.graphics.Point;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.C;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.e.l;
import com.opos.exoplayer.core.e.m;
import com.opos.exoplayer.core.g.f;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.u;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c extends e {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f7797a = new int[0];
    private final f.a b;
    private final AtomicReference<a> c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f7798a = new a();
        public final String b;
        public final String c;
        public final boolean d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final int j;
        public final int k;
        public final boolean l;
        public final boolean m;
        public final boolean n;
        public final boolean o;
        public final boolean p;

        private a() {
            this(null, null, false, 0, false, false, true, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, true, true, Integer.MAX_VALUE, Integer.MAX_VALUE, true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.d == aVar.d && this.e == aVar.e && this.m == aVar.m && this.n == aVar.n && this.o == aVar.o && this.f == aVar.f && this.g == aVar.g && this.i == aVar.i && this.p == aVar.p && this.l == aVar.l && this.j == aVar.j && this.k == aVar.k && this.h == aVar.h && TextUtils.equals(this.b, aVar.b) && TextUtils.equals(this.c, aVar.c);
        }

        public int hashCode() {
            return ((((((((((((((((((((((((((((this.d ? 1 : 0) * 31) + this.e) * 31) + (this.m ? 1 : 0)) * 31) + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + this.f) * 31) + this.g) * 31) + (this.i ? 1 : 0)) * 31) + (this.p ? 1 : 0)) * 31) + (this.l ? 1 : 0)) * 31) + this.j) * 31) + this.k) * 31) + this.h) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        private a(String str, String str2, boolean z, int i, boolean z2, boolean z3, boolean z4, int i2, int i3, int i4, boolean z5, boolean z6, int i5, int i6, boolean z7) {
            this.b = y.b(str);
            this.c = y.b(str2);
            this.d = z;
            this.e = i;
            this.m = z2;
            this.n = z3;
            this.o = z4;
            this.f = i2;
            this.g = i3;
            this.h = i4;
            this.i = z5;
            this.p = z6;
            this.j = i5;
            this.k = i6;
            this.l = z7;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f7799a;
        public final int b;
        public final String c;

        public b(int i, int i2, String str) {
            this.f7799a = i;
            this.b = i2;
            this.c = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f7799a == bVar.f7799a && this.b == bVar.b && TextUtils.equals(this.c, bVar.c);
        }

        public int hashCode() {
            int i = ((this.f7799a * 31) + this.b) * 31;
            String str = this.c;
            return i + (str != null ? str.hashCode() : 0);
        }
    }

    /* renamed from: com.opos.exoplayer.core.g.c$c, reason: collision with other inner class name */
    public static final class C0902c implements Comparable<C0902c> {

        /* renamed from: a, reason: collision with root package name */
        private final a f7800a;
        private final int b;
        private final int c;
        private final int d;
        private final int e;
        private final int f;
        private final int g;

        public C0902c(Format format, a aVar, int i) {
            this.f7800a = aVar;
            this.b = c.a(i, false) ? 1 : 0;
            this.c = c.a(format, aVar.b) ? 1 : 0;
            this.d = (format.x & 1) != 0 ? 1 : 0;
            this.e = format.r;
            this.f = format.s;
            this.g = format.b;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@NonNull C0902c c0902c) {
            int i = this.b;
            int i2 = c0902c.b;
            if (i != i2) {
                return c.c(i, i2);
            }
            int i3 = this.c;
            int i4 = c0902c.c;
            if (i3 != i4) {
                return c.c(i3, i4);
            }
            int i5 = this.d;
            int i6 = c0902c.d;
            if (i5 != i6) {
                return c.c(i5, i6);
            }
            if (this.f7800a.m) {
                return c.c(c0902c.g, this.g);
            }
            int i7 = i != 1 ? -1 : 1;
            int i8 = this.e;
            int i9 = c0902c.e;
            return i7 * ((i8 == i9 && (i8 = this.f) == (i9 = c0902c.f)) ? c.c(this.g, c0902c.g) : c.c(i8, i9));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0902c.class != obj.getClass()) {
                return false;
            }
            C0902c c0902c = (C0902c) obj;
            return this.b == c0902c.b && this.c == c0902c.c && this.d == c0902c.d && this.e == c0902c.e && this.f == c0902c.f && this.g == c0902c.g;
        }

        public int hashCode() {
            return (((((((((this.b * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g;
        }
    }

    public c() {
        this(null);
    }

    private static int b(int i, int i2) {
        if (i == -1) {
            return i2 == -1 ? 0 : -1;
        }
        if (i2 == -1) {
            return 1;
        }
        return i - i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(int i, int i2) {
        if (i > i2) {
            return 1;
        }
        return i2 > i ? -1 : 0;
    }

    public c(f.a aVar) {
        this.b = aVar;
        this.c = new AtomicReference<>(a.f7798a);
    }

    private static int a(l lVar, int[] iArr, int i, String str, int i2, int i3, int i4, List<Integer> list) {
        int i5 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int intValue = list.get(i6).intValue();
            if (a(lVar.a(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                i5++;
            }
        }
        return i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0085, code lost:
    
        if (b(r2.b, r10) < 0) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.opos.exoplayer.core.g.f b(com.opos.exoplayer.core.e.m r18, int[][] r19, com.opos.exoplayer.core.g.c.a r20) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.g.c.b(com.opos.exoplayer.core.e.m, int[][], com.opos.exoplayer.core.g.c$a):com.opos.exoplayer.core.g.f");
    }

    private static int a(l lVar, int[] iArr, b bVar) {
        int i = 0;
        for (int i2 = 0; i2 < lVar.f7732a; i2++) {
            if (a(lVar.a(i2), iArr[i2], bVar)) {
                i++;
            }
        }
        return i;
    }

    private static f b(u uVar, m mVar, int[][] iArr, a aVar, f.a aVar2) {
        int i = aVar.o ? 24 : 16;
        boolean z = aVar.n && (uVar.m() & i) != 0;
        for (int i2 = 0; i2 < mVar.b; i2++) {
            l a2 = mVar.a(i2);
            int[] a3 = a(a2, iArr[i2], z, i, aVar.f, aVar.g, aVar.h, aVar.j, aVar.k, aVar.l);
            if (a3.length > 0) {
                return aVar2.b(a2, a3);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
    
        if ((r6 > r7) != (r4 > r5)) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Point a(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            if (r3 == 0) goto Lf
            r3 = 0
            r0 = 1
            if (r6 <= r7) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = r3
        L9:
            if (r4 <= r5) goto Lc
            r3 = r0
        Lc:
            if (r1 == r3) goto Lf
            goto L12
        Lf:
            r2 = r5
            r5 = r4
            r4 = r2
        L12:
            int r3 = r6 * r4
            int r0 = r7 * r5
            if (r3 < r0) goto L22
            android.graphics.Point r3 = new android.graphics.Point
            int r4 = com.opos.exoplayer.core.i.y.a(r0, r6)
            r3.<init>(r5, r4)
            return r3
        L22:
            android.graphics.Point r5 = new android.graphics.Point
            int r3 = com.opos.exoplayer.core.i.y.a(r3, r7)
            r5.<init>(r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.g.c.a(boolean, int, int, int, int):android.graphics.Point");
    }

    private static void b(l lVar, int[] iArr, int i, String str, int i2, int i3, int i4, List<Integer> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            int intValue = list.get(size).intValue();
            if (!a(lVar.a(intValue), str, iArr[intValue], i, i2, i3, i4)) {
                list.remove(size);
            }
        }
    }

    public f a(int i, m mVar, int[][] iArr, a aVar) {
        l lVar = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < mVar.b; i4++) {
            l a2 = mVar.a(i4);
            int[] iArr2 = iArr[i4];
            for (int i5 = 0; i5 < a2.f7732a; i5++) {
                if (a(iArr2[i5], aVar.p)) {
                    int i6 = (a2.a(i5).x & 1) != 0 ? 2 : 1;
                    if (a(iArr2[i5], false)) {
                        i6 += 1000;
                    }
                    if (i6 > i3) {
                        lVar = a2;
                        i2 = i5;
                        i3 = i6;
                    }
                }
            }
        }
        if (lVar == null) {
            return null;
        }
        return new d(lVar, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f a(m mVar, int[][] iArr, a aVar) {
        int i = 0;
        int i2 = 0;
        l lVar = null;
        for (int i3 = 0; i3 < mVar.b; i3++) {
            l a2 = mVar.a(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < a2.f7732a; i4++) {
                if (a(iArr2[i4], aVar.p)) {
                    Format a3 = a2.a(i4);
                    int i5 = a3.x & (~aVar.e);
                    int i6 = 1;
                    Object[] objArr = (i5 & 1) != 0;
                    Object[] objArr2 = (i5 & 2) != 0;
                    boolean a4 = a(a3, aVar.c);
                    if (a4 || (aVar.d && a(a3))) {
                        i6 = (objArr != false ? 8 : objArr2 == false ? 6 : 4) + (a4 ? 1 : 0);
                    } else if (objArr == true) {
                        i6 = 3;
                    } else if (objArr2 != false) {
                        if (a(a3, aVar.b)) {
                            i6 = 2;
                        }
                    }
                    if (a(iArr2[i4], false)) {
                        i6 += 1000;
                    }
                    if (i6 > i2) {
                        lVar = a2;
                        i = i4;
                        i2 = i6;
                    }
                }
            }
        }
        if (lVar == null) {
            return null;
        }
        return new d(lVar, i);
    }

    public f a(m mVar, int[][] iArr, a aVar, f.a aVar2) {
        int i = -1;
        int i2 = -1;
        C0902c c0902c = null;
        for (int i3 = 0; i3 < mVar.b; i3++) {
            l a2 = mVar.a(i3);
            int[] iArr2 = iArr[i3];
            for (int i4 = 0; i4 < a2.f7732a; i4++) {
                if (a(iArr2[i4], aVar.p)) {
                    C0902c c0902c2 = new C0902c(a2.a(i4), aVar, iArr2[i4]);
                    if (c0902c == null || c0902c2.compareTo(c0902c) > 0) {
                        i = i3;
                        i2 = i4;
                        c0902c = c0902c2;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        l a3 = mVar.a(i);
        if (!aVar.m && aVar2 != null) {
            int[] a4 = a(a3, iArr[i], aVar.n);
            if (a4.length > 0) {
                return aVar2.b(a3, a4);
            }
        }
        return new d(a3, i2);
    }

    public f a(u uVar, m mVar, int[][] iArr, a aVar, f.a aVar2) {
        f b2 = (aVar.m || aVar2 == null) ? null : b(uVar, mVar, iArr, aVar, aVar2);
        return b2 == null ? b(mVar, iArr, aVar) : b2;
    }

    private static List<Integer> a(l lVar, int i, int i2, boolean z) {
        int i3;
        ArrayList arrayList = new ArrayList(lVar.f7732a);
        for (int i4 = 0; i4 < lVar.f7732a; i4++) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < lVar.f7732a; i6++) {
                Format a2 = lVar.a(i6);
                int i7 = a2.j;
                if (i7 > 0 && (i3 = a2.k) > 0) {
                    Point a3 = a(z, i, i2, i7, i3);
                    int i8 = a2.j;
                    int i9 = a2.k;
                    int i10 = i8 * i9;
                    if (i8 >= ((int) (a3.x * 0.98f)) && i9 >= ((int) (a3.y * 0.98f)) && i10 < i5) {
                        i5 = i10;
                    }
                }
            }
            if (i5 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int a4 = lVar.a(((Integer) arrayList.get(size)).intValue()).a();
                    if (a4 == -1 || a4 > i5) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean a(int i, boolean z) {
        int i2 = i & 7;
        return i2 == 4 || (z && i2 == 3);
    }

    public static boolean a(Format format) {
        return TextUtils.isEmpty(format.y) || a(format, C.LANGUAGE_UNDETERMINED);
    }

    private static boolean a(Format format, int i, b bVar) {
        if (!a(i, false) || format.r != bVar.f7799a || format.s != bVar.b) {
            return false;
        }
        String str = bVar.c;
        return str == null || TextUtils.equals(str, format.f);
    }

    public static boolean a(Format format, String str) {
        return str != null && TextUtils.equals(str, y.b(format.y));
    }

    private static boolean a(Format format, String str, int i, int i2, int i3, int i4, int i5) {
        if (!a(i, false) || (i & i2) == 0) {
            return false;
        }
        if (str != null && !y.a(format.f, str)) {
            return false;
        }
        int i6 = format.j;
        if (i6 != -1 && i6 > i3) {
            return false;
        }
        int i7 = format.k;
        if (i7 != -1 && i7 > i4) {
            return false;
        }
        int i8 = format.b;
        return i8 == -1 || i8 <= i5;
    }

    private static int[] a(l lVar, int[] iArr, boolean z) {
        int a2;
        HashSet hashSet = new HashSet();
        int i = 0;
        b bVar = null;
        for (int i2 = 0; i2 < lVar.f7732a; i2++) {
            Format a3 = lVar.a(i2);
            b bVar2 = new b(a3.r, a3.s, z ? null : a3.f);
            if (hashSet.add(bVar2) && (a2 = a(lVar, iArr, bVar2)) > i) {
                i = a2;
                bVar = bVar2;
            }
        }
        if (i <= 1) {
            return f7797a;
        }
        int[] iArr2 = new int[i];
        int i3 = 0;
        for (int i4 = 0; i4 < lVar.f7732a; i4++) {
            if (a(lVar.a(i4), iArr[i4], bVar)) {
                iArr2[i3] = i4;
                i3++;
            }
        }
        return iArr2;
    }

    private static int[] a(l lVar, int[] iArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, boolean z2) {
        String str;
        int a2;
        if (lVar.f7732a < 2) {
            return f7797a;
        }
        List<Integer> a3 = a(lVar, i5, i6, z2);
        if (a3.size() < 2) {
            return f7797a;
        }
        if (z) {
            str = null;
        } else {
            HashSet hashSet = new HashSet();
            String str2 = null;
            int i7 = 0;
            for (int i8 = 0; i8 < a3.size(); i8++) {
                String str3 = lVar.a(a3.get(i8).intValue()).f;
                if (hashSet.add(str3) && (a2 = a(lVar, iArr, i, str3, i2, i3, i4, a3)) > i7) {
                    i7 = a2;
                    str2 = str3;
                }
            }
            str = str2;
        }
        b(lVar, iArr, i, str, i2, i3, i4, a3);
        return a3.size() < 2 ? f7797a : y.a(a3);
    }

    @Override // com.opos.exoplayer.core.g.e
    public f[] a(u[] uVarArr, m[] mVarArr, int[][][] iArr) {
        int length = uVarArr.length;
        f[] fVarArr = new f[length];
        a aVar = this.c.get();
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        while (true) {
            if (i >= length) {
                break;
            }
            if (2 == uVarArr[i].a()) {
                if (!z) {
                    f a2 = a(uVarArr[i], mVarArr[i], iArr[i], aVar, this.b);
                    fVarArr[i] = a2;
                    z = a2 != null;
                }
                z2 |= mVarArr[i].b > 0;
            }
            i++;
        }
        boolean z3 = false;
        boolean z4 = false;
        for (int i2 = 0; i2 < length; i2++) {
            int a3 = uVarArr[i2].a();
            if (a3 != 1) {
                if (a3 != 2) {
                    if (a3 != 3) {
                        fVarArr[i2] = a(uVarArr[i2].a(), mVarArr[i2], iArr[i2], aVar);
                    } else if (!z4) {
                        f a4 = a(mVarArr[i2], iArr[i2], aVar);
                        fVarArr[i2] = a4;
                        z4 = a4 != null;
                    }
                }
            } else if (!z3) {
                f a5 = a(mVarArr[i2], iArr[i2], aVar, z2 ? null : this.b);
                fVarArr[i2] = a5;
                z3 = a5 != null;
            }
        }
        return fVarArr;
    }
}
