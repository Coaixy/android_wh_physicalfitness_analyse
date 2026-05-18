package com.byazt.ze;

import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1709, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax implements t {
    public Function st;

    public ax(Function function) {
        this.st = function;
    }

    @Override // com.byazt.ze.t
    public Object getDispatchAdSdkInitializer(Bundle bundle, Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, bundle);
        sparseArray.put(2, obj);
        return this.st.apply(sparseArray);
    }
}
