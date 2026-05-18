package com.byazt.mr;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1695, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ab implements z, Function {
    public z ix;
    public Function st;

    public ab(z zVar) {
        this.ix = zVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            Object obj2 = sparseArray.get(1);
            Object obj3 = sparseArray.get(2);
            if (obj3 != null) {
                obj3 = new t((Function) obj3);
            }
            this.ix.onStepStart((String) obj2, (sl) obj3);
            return null;
        }
        if (intValue != 2) {
            return null;
        }
        Object obj4 = sparseArray.get(1);
        Object obj5 = sparseArray.get(2);
        if (obj5 != null) {
            obj5 = new t((Function) obj5);
        }
        this.ix.onStepEnd((String) obj4, (sl) obj5);
        return null;
    }

    @Override // com.byazt.mr.z
    public void onStepEnd(String str, sl slVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        if (slVar != null) {
            slVar = new t(slVar);
        }
        sparseArray.put(2, slVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.z
    public void onStepStart(String str, sl slVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        if (slVar != null) {
            slVar = new t(slVar);
        }
        sparseArray.put(2, slVar);
        this.st.apply(sparseArray);
    }

    public ab(Function function) {
        this.st = function;
    }
}
