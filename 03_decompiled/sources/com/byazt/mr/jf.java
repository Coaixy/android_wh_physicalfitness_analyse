package com.byazt.mr;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1695, 145})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class jf implements g, Function {
    public g ix;
    public Function st;

    public jf(g gVar) {
        this.ix = gVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        Object obj2 = sparseArray.get(1);
        this.ix.onStep(((Integer) obj2).intValue(), sparseArray.get(2));
        return null;
    }

    @Override // com.byazt.mr.g
    public void onStep(int i, Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, obj);
        this.st.apply(sparseArray);
    }

    public jf(Function function) {
        this.st = function;
    }
}
