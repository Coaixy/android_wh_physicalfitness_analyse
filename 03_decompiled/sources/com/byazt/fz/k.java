package com.byazt.fz;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 662, 44})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements l, Function {
    public l ix;
    public Function st;

    public k(l lVar) {
        this.ix = lVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        int intValue = ((Integer) ((SparseArray) obj).get(0)).intValue();
        if (intValue == 1) {
            return Float.valueOf(this.ix.getLatitude());
        }
        if (intValue == 2) {
            return Float.valueOf(this.ix.getLongitude());
        }
        if (intValue != 3) {
            return null;
        }
        return Long.valueOf(this.ix.getLastTime());
    }

    @Override // com.byazt.fz.l
    public long getLastTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.fz.l
    public float getLatitude() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Float) this.st.apply(sparseArray)).floatValue();
    }

    @Override // com.byazt.fz.l
    public float getLongitude() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Float) this.st.apply(sparseArray)).floatValue();
    }

    public k(Function function) {
        this.st = function;
    }
}
