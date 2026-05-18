package com.opos.exoplayer.core.g;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.opos.exoplayer.core.e.l;
import com.opos.exoplayer.core.e.m;
import com.opos.exoplayer.core.g.f;
import com.opos.exoplayer.core.u;
import com.opos.exoplayer.core.v;
import java.util.Arrays;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class e extends h {

    /* renamed from: a, reason: collision with root package name */
    private final SparseArray<Map<m, b>> f7801a = new SparseArray<>();
    private final SparseBooleanArray b = new SparseBooleanArray();
    private int c = 0;
    private a d;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f7802a;
        private final int[] b;
        private final m[] c;
        private final int[] d;
        private final int[][][] e;
        private final m f;

        public a(int[] iArr, m[] mVarArr, int[] iArr2, int[][][] iArr3, m mVar) {
            this.b = iArr;
            this.c = mVarArr;
            this.e = iArr3;
            this.d = iArr2;
            this.f = mVar;
            this.f7802a = mVarArr.length;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final f.a f7803a;
        public final int b;
        public final int[] c;

        public f a(m mVar) {
            return this.f7803a.b(mVar.a(this.b), this.c);
        }
    }

    private static int a(u[] uVarArr, l lVar) {
        int length = uVarArr.length;
        int i = 0;
        for (int i2 = 0; i2 < uVarArr.length; i2++) {
            u uVar = uVarArr[i2];
            for (int i3 = 0; i3 < lVar.f7732a; i3++) {
                int a2 = uVar.a(lVar.a(i3)) & 7;
                if (a2 > i) {
                    if (a2 == 4) {
                        return i2;
                    }
                    length = i2;
                    i = a2;
                }
            }
        }
        return length;
    }

    public abstract f[] a(u[] uVarArr, m[] mVarArr, int[][][] iArr);

    @Override // com.opos.exoplayer.core.g.h
    public final i a(u[] uVarArr, m mVar) {
        int[] iArr = new int[uVarArr.length + 1];
        int length = uVarArr.length + 1;
        l[][] lVarArr = new l[length][];
        int[][][] iArr2 = new int[uVarArr.length + 1][][];
        for (int i = 0; i < length; i++) {
            int i2 = mVar.b;
            lVarArr[i] = new l[i2];
            iArr2[i] = new int[i2][];
        }
        int[] a2 = a(uVarArr);
        for (int i3 = 0; i3 < mVar.b; i3++) {
            l a3 = mVar.a(i3);
            int a4 = a(uVarArr, a3);
            int[] a5 = a4 == uVarArr.length ? new int[a3.f7732a] : a(uVarArr[a4], a3);
            int i4 = iArr[a4];
            lVarArr[a4][i4] = a3;
            iArr2[a4][i4] = a5;
            iArr[a4] = i4 + 1;
        }
        m[] mVarArr = new m[uVarArr.length];
        int[] iArr3 = new int[uVarArr.length];
        for (int i5 = 0; i5 < uVarArr.length; i5++) {
            int i6 = iArr[i5];
            mVarArr[i5] = new m((l[]) Arrays.copyOf(lVarArr[i5], i6));
            iArr2[i5] = (int[][]) Arrays.copyOf(iArr2[i5], i6);
            iArr3[i5] = uVarArr[i5].a();
        }
        m mVar2 = new m((l[]) Arrays.copyOf(lVarArr[uVarArr.length], iArr[uVarArr.length]));
        f[] a6 = a(uVarArr, mVarArr, iArr2);
        int i7 = 0;
        while (true) {
            if (i7 >= uVarArr.length) {
                break;
            }
            if (this.b.get(i7)) {
                a6[i7] = null;
            } else {
                m mVar3 = mVarArr[i7];
                if (a(i7, mVar3)) {
                    b bVar = this.f7801a.get(i7).get(mVar3);
                    a6[i7] = bVar != null ? bVar.a(mVar3) : null;
                }
            }
            i7++;
        }
        boolean[] a7 = a(uVarArr, a6);
        a aVar = new a(iArr3, mVarArr, a2, iArr2, mVar2);
        v[] vVarArr = new v[uVarArr.length];
        for (int i8 = 0; i8 < uVarArr.length; i8++) {
            vVarArr[i8] = a7[i8] ? v.f7877a : null;
        }
        a(uVarArr, mVarArr, iArr2, vVarArr, a6, this.c);
        return new i(mVar, a7, new g(a6), aVar, vVarArr);
    }

    @Override // com.opos.exoplayer.core.g.h
    public final void a(Object obj) {
        this.d = (a) obj;
    }

    private static void a(u[] uVarArr, m[] mVarArr, int[][][] iArr, v[] vVarArr, f[] fVarArr, int i) {
        boolean z;
        if (i == 0) {
            return;
        }
        boolean z2 = false;
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < uVarArr.length; i4++) {
            int a2 = uVarArr[i4].a();
            f fVar = fVarArr[i4];
            if ((a2 == 1 || a2 == 2) && fVar != null && a(iArr[i4], mVarArr[i4], fVar)) {
                if (a2 == 1) {
                    if (i3 != -1) {
                        z = false;
                        break;
                    }
                    i3 = i4;
                } else {
                    if (i2 != -1) {
                        z = false;
                        break;
                    }
                    i2 = i4;
                }
            }
        }
        z = true;
        if (i3 != -1 && i2 != -1) {
            z2 = true;
        }
        if (z && z2) {
            v vVar = new v(i);
            vVarArr[i3] = vVar;
            vVarArr[i2] = vVar;
        }
    }

    public final boolean a(int i, m mVar) {
        Map<m, b> map = this.f7801a.get(i);
        return map != null && map.containsKey(mVar);
    }

    private static boolean a(int[][] iArr, m mVar, f fVar) {
        if (fVar == null) {
            return false;
        }
        int a2 = mVar.a(fVar.d());
        for (int i = 0; i < fVar.e(); i++) {
            if ((iArr[a2][fVar.b(i)] & 32) != 32) {
                return false;
            }
        }
        return true;
    }

    private static int[] a(u uVar, l lVar) {
        int[] iArr = new int[lVar.f7732a];
        for (int i = 0; i < lVar.f7732a; i++) {
            iArr[i] = uVar.a(lVar.a(i));
        }
        return iArr;
    }

    private static int[] a(u[] uVarArr) {
        int length = uVarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = uVarArr[i].m();
        }
        return iArr;
    }

    private boolean[] a(u[] uVarArr, f[] fVarArr) {
        int length = fVarArr.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = !this.b.get(i) && (uVarArr[i].a() == 5 || fVarArr[i] != null);
        }
        return zArr;
    }
}
