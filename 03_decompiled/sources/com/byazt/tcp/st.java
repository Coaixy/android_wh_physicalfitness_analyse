package com.byazt.tcp;

import android.util.SparseArray;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 500, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements com.byazt.hh.st, Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            return getAdnStatusMap();
        }
        if (intValue == 2) {
            return Boolean.valueOf(getAndUpdateInitStatus((String) sparseArray.get(1)));
        }
        if (intValue == 3) {
            com.byazt.hh.l dexPluginStrategy = getDexPluginStrategy((String) sparseArray.get(1));
            return dexPluginStrategy != null ? new com.byazt.hh.k(dexPluginStrategy) : dexPluginStrategy;
        }
        if (intValue != 4) {
            return null;
        }
        return getAdnKeySet();
    }

    @Override // com.byazt.hh.st
    public Set<String> getAdnKeySet() {
        return k.st();
    }

    @Override // com.byazt.hh.st
    public Map<String, Map<String, Object>> getAdnStatusMap() {
        return ix.st();
    }

    @Override // com.byazt.hh.st
    public boolean getAndUpdateInitStatus(String str) {
        return ix.st(str);
    }

    @Override // com.byazt.hh.st
    public com.byazt.hh.l getDexPluginStrategy(String str) {
        return k.st(str);
    }
}
