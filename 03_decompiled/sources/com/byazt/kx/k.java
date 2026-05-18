package com.byazt.kx;

import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, 97, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public final int[] ix;
    public final float[] st;

    public k(float[] fArr, int[] iArr) {
        this.st = fArr;
        this.ix = iArr;
    }

    public int[] ix() {
        return this.ix;
    }

    public int l() {
        return this.ix.length;
    }

    public float[] st() {
        return this.st;
    }

    public void st(k kVar, k kVar2, float f) {
        if (kVar.ix.length == kVar2.ix.length) {
            for (int i = 0; i < kVar.ix.length; i++) {
                this.st[i] = com.byazt.fn.dm.st(kVar.st[i], kVar2.st[i], f);
                this.ix[i] = com.byazt.fn.l.st(f, kVar.ix[i], kVar2.ix[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + kVar.ix.length + " vs " + kVar2.ix.length + ")");
    }

    public k st(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = st(fArr[i]);
        }
        return new k(fArr, iArr);
    }

    private int st(float f) {
        int binarySearch = Arrays.binarySearch(this.st, f);
        if (binarySearch >= 0) {
            return this.ix[binarySearch];
        }
        int i = -(binarySearch + 1);
        if (i == 0) {
            return this.ix[0];
        }
        int[] iArr = this.ix;
        if (i == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.st;
        int i2 = i - 1;
        float f2 = fArr[i2];
        return com.byazt.fn.l.st((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }
}
