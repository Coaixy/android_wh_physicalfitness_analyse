package com.byazt.em;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, 1321, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class dm extends k {
    public final transient int[] dm;
    public final transient byte[][] mi;

    public dm(st stVar, int i) {
        super(null);
        m.st(stVar.ix, 0L, i);
        re reVar = stVar.st;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = reVar.l;
            int i6 = reVar.ix;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            reVar = reVar.re;
        }
        this.mi = new byte[i4][];
        this.dm = new int[i4 * 2];
        re reVar2 = stVar.st;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.mi;
            bArr[i7] = reVar2.st;
            int i8 = reVar2.l;
            int i9 = reVar2.ix;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.dm;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            reVar2.k = true;
            i7++;
            reVar2 = reVar2.re;
        }
    }

    private k eb() {
        return new k(k());
    }

    @Override // com.byazt.em.k
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (kVar.l() == l() && st(0, kVar, 0, l())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.byazt.em.k
    public int hashCode() {
        int i = this.eb;
        if (i != 0) {
            return i;
        }
        int length = this.mi.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.mi[i2];
            int[] iArr = this.dm;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.eb = i3;
        return i3;
    }

    @Override // com.byazt.em.k
    public String ix() {
        return eb().ix();
    }

    @Override // com.byazt.em.k
    public byte[] k() {
        int[] iArr = this.dm;
        byte[][] bArr = this.mi;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.dm;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.mi[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.byazt.em.k
    public int l() {
        return this.dm[this.mi.length - 1];
    }

    @Override // com.byazt.em.k
    public String st() {
        return eb().st();
    }

    @Override // com.byazt.em.k
    public String toString() {
        return eb().toString();
    }

    private int ix(int i) {
        int binarySearch = Arrays.binarySearch(this.dm, 0, this.mi.length, i + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    @Override // com.byazt.em.k
    public k st(int i, int i2) {
        return eb().st(i, i2);
    }

    @Override // com.byazt.em.k
    public byte st(int i) {
        m.st(this.dm[this.mi.length - 1], i, 1L);
        int ix = ix(i);
        int i2 = ix == 0 ? 0 : this.dm[ix - 1];
        int[] iArr = this.dm;
        byte[][] bArr = this.mi;
        return bArr[ix][(i - i2) + iArr[bArr.length + ix]];
    }

    @Override // com.byazt.em.k
    public boolean st(int i, k kVar, int i2, int i3) {
        if (i < 0 || i > l() - i3) {
            return false;
        }
        int ix = ix(i);
        while (i3 > 0) {
            int i4 = ix == 0 ? 0 : this.dm[ix - 1];
            int min = Math.min(i3, ((this.dm[ix] - i4) + i4) - i);
            int[] iArr = this.dm;
            byte[][] bArr = this.mi;
            if (!kVar.st(i2, bArr[ix], (i - i4) + iArr[bArr.length + ix], min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            ix++;
        }
        return true;
    }

    @Override // com.byazt.em.k
    public boolean st(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > l() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int ix = ix(i);
        while (i3 > 0) {
            int i4 = ix == 0 ? 0 : this.dm[ix - 1];
            int min = Math.min(i3, ((this.dm[ix] - i4) + i4) - i);
            int[] iArr = this.dm;
            byte[][] bArr2 = this.mi;
            if (!m.st(bArr2[ix], (i - i4) + iArr[bArr2.length + ix], bArr, i2, min)) {
                return false;
            }
            i += min;
            i2 += min;
            i3 -= min;
            ix++;
        }
        return true;
    }
}
