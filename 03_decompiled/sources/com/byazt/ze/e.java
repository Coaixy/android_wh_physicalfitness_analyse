package com.byazt.ze;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1709, 106})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class e implements ek {
    public Function st;

    public e(Function function) {
        this.st = function;
    }

    @Override // com.byazt.ze.ek
    public boolean assertAndSetState(int i, int i2, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, Integer.valueOf(i2));
        sparseArray.put(3, Boolean.valueOf(z));
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    public int getState(int i, int i2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, Integer.valueOf(i2));
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    public void resetSize(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.ek
    public void setState(int i, int i2, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, Integer.valueOf(i2));
        sparseArray.put(3, Boolean.valueOf(z));
        this.st.apply(sparseArray);
    }
}
