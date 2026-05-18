package com.byazt.mr;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1695, 169})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c implements x, Function {
    public x ix;
    public Function st;

    public c(x xVar) {
        this.ix = xVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            Object obj2 = sparseArray.get(1);
            if (obj2 != null) {
                obj2 = new iy((Function) obj2);
            }
            this.ix.onSuccess((e) obj2);
            return null;
        }
        if (intValue != 2) {
            return null;
        }
        this.ix.onFailed(((Integer) sparseArray.get(1)).intValue(), (String) sparseArray.get(2), (Throwable) sparseArray.get(3));
        return null;
    }

    @Override // com.byazt.mr.x
    public void onFailed(int i, String str, Throwable th) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(2, str);
        sparseArray.put(3, th);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.x
    public void onSuccess(e eVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (eVar != null) {
            eVar = new iy(eVar);
        }
        sparseArray.put(1, eVar);
        this.st.apply(sparseArray);
    }

    public c(Function function) {
        this.st = function;
    }
}
