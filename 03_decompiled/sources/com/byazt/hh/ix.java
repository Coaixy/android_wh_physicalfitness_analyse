package com.byazt.hh;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1050, 13})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ix implements st {
    public Function st;

    public ix(Function function) {
        this.st = function;
    }

    @Override // com.byazt.hh.st
    public Set getAdnKeySet() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (Set) this.st.apply(sparseArray);
    }

    @Override // com.byazt.hh.st
    public Map getAdnStatusMap() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (Map) this.st.apply(sparseArray);
    }

    @Override // com.byazt.hh.st
    public boolean getAndUpdateInitStatus(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.hh.st
    public l getDexPluginStrategy(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, str);
        ?? apply = this.st.apply(sparseArray);
        k kVar = apply;
        if (apply != 0) {
            kVar = new k((Function) apply);
        }
        return kVar;
    }
}
