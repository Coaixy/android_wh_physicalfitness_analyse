package com.byazt.us;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.us.sl;
import com.byazt.zx.ATSKeep;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 176, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax implements sl, Function {
    public sl ix;
    public Function st;

    public ax(sl slVar) {
        this.ix = slVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        Object obj2 = sparseArray.get(1);
        Object obj3 = sparseArray.get(2);
        Object obj4 = sparseArray.get(3);
        if (obj3 != null) {
            obj3 = new e((Function) obj3);
        }
        if (obj4 != null) {
            obj4 = new t((Function) obj4);
        }
        this.ix.execVideoPreload((Context) obj2, (ek) obj3, (sl.st) obj4);
        return null;
    }

    @Override // com.byazt.us.sl
    public void execVideoPreload(Context context, ek ekVar, sl.st stVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, context);
        if (ekVar != null) {
            ekVar = new e(ekVar);
        }
        sparseArray.put(2, ekVar);
        if (stVar != null) {
            stVar = new t(stVar);
        }
        sparseArray.put(3, stVar);
        this.st.apply(sparseArray);
    }

    public ax(Function function) {
        this.st = function;
    }
}
