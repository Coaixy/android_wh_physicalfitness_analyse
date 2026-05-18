package com.byazt.vl;

import android.util.SparseArray;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 445, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements com.byazt.ze.mi, Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            return st();
        }
        if (intValue == 2) {
            return ix();
        }
        if (intValue != 3) {
            return null;
        }
        return encrypt((byte[]) sparseArray.get(1), ((Integer) sparseArray.get(2)).intValue());
    }

    @Override // com.byazt.ze.mi
    public byte[] encrypt(byte[] bArr, int i) {
        return com.byazt.nf.ix.st(bArr, i);
    }

    @Deprecated
    public String ix() {
        return com.byazt.iv.v.l(false);
    }

    @Deprecated
    public String st() {
        return com.byazt.iv.v.iy();
    }
}
