package com.byazt.mr;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.io.InputStream;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1695, 180})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class p implements i {
    public Function st;

    public p(Function function) {
        this.st = function;
    }

    public void clearAllCache() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        this.st.apply(sparseArray);
    }

    public void clearCache(double d) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Double.valueOf(d));
        this.st.apply(sparseArray);
    }

    public void clearDiskCache(double d) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Double.valueOf(d));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.i
    public void clearMemoryCache(double d) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, Double.valueOf(d));
        this.st.apply(sparseArray);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.mr.i
    public ax from(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        ?? apply = this.st.apply(sparseArray);
        ek ekVar = apply;
        if (apply != 0) {
            ekVar = new ek((Function) apply);
        }
        return ekVar;
    }

    @Override // com.byazt.mr.i
    public InputStream getCacheStream(String str, String str2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        return (InputStream) this.st.apply(sparseArray);
    }

    public InputStream getDiskCacheStream(String str, String str2, String str3) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        sparseArray.put(3, str3);
        return (InputStream) this.st.apply(sparseArray);
    }

    public boolean hasDiskCache(String str, String str2, String str3) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        sparseArray.put(3, str3);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }
}
