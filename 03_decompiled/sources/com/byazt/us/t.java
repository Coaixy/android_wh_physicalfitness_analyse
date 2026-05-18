package com.byazt.us;

import android.util.SparseArray;
import com.byazt.us.sl;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 176, 71})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t implements sl.st, Function {
    public sl.st ix;
    public Function st;

    public t(sl.st stVar) {
        this.ix = stVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            Object obj2 = sparseArray.get(1);
            Object obj3 = sparseArray.get(2);
            if (obj2 != null) {
                obj2 = new e((Function) obj2);
            }
            this.ix.onVideoPreloadSuccess((ek) obj2, ((Integer) obj3).intValue());
            return null;
        }
        if (intValue == 2) {
            Object obj4 = sparseArray.get(1);
            Object obj5 = sparseArray.get(2);
            Object obj6 = sparseArray.get(3);
            if (obj4 != null) {
                obj4 = new e((Function) obj4);
            }
            this.ix.onVideoPreloadFail((ek) obj4, ((Integer) obj5).intValue(), (String) obj6);
            return null;
        }
        if (intValue != 3) {
            return null;
        }
        Object obj7 = sparseArray.get(1);
        Object obj8 = sparseArray.get(2);
        if (obj7 != null) {
            obj7 = new e((Function) obj7);
        }
        this.ix.cancel((ek) obj7, ((Integer) obj8).intValue());
        return null;
    }

    @Override // com.byazt.us.sl.st
    public void cancel(ek ekVar, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        if (ekVar != null) {
            ekVar = new e(ekVar);
        }
        sparseArray.put(1, ekVar);
        sparseArray.put(2, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.sl.st
    public void onVideoPreloadFail(ek ekVar, int i, String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        if (ekVar != null) {
            ekVar = new e(ekVar);
        }
        sparseArray.put(1, ekVar);
        sparseArray.put(2, Integer.valueOf(i));
        sparseArray.put(3, str);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.sl.st
    public void onVideoPreloadSuccess(ek ekVar, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (ekVar != null) {
            ekVar = new e(ekVar);
        }
        sparseArray.put(1, ekVar);
        sparseArray.put(2, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    public t(Function function) {
        this.st = function;
    }
}
