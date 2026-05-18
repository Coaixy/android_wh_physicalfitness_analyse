package com.byazt.mr;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1695, 57})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg implements dm, Function {
    public dm ix;
    public Function st;

    public lg(dm dmVar) {
        this.ix = dmVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        int intValue = ((Integer) ((SparseArray) obj).get(0)).intValue();
        if (intValue == 1) {
            return Long.valueOf(this.ix.getStartRequestTime());
        }
        if (intValue == 2) {
            return Long.valueOf(this.ix.getFirstFrameTime());
        }
        if (intValue != 3) {
            return null;
        }
        return Long.valueOf(this.ix.getEndRequestTime());
    }

    @Override // com.byazt.mr.dm
    public long getEndRequestTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.mr.dm
    public long getFirstFrameTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.mr.dm
    public long getStartRequestTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    public lg(Function function) {
        this.st = function;
    }
}
