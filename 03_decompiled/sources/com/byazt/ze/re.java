package com.byazt.ze;

import android.os.Bundle;
import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1709, 14})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements eb {
    public Function st;

    public re(Function function) {
        this.st = function;
    }

    @Override // com.byazt.ze.eb
    public Object getInitialInstance(Bundle bundle) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, bundle);
        return this.st.apply(sparseArray);
    }
}
