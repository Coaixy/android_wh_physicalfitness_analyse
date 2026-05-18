package com.byazt.mr;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.io.File;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1695, 18})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements ix, Function {
    public ix ix;
    public Function st;

    public l(ix ixVar) {
        this.ix = ixVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (((Integer) ((SparseArray) obj).get(0)).intValue()) {
            case 1:
                return Long.valueOf(this.ix.getFileCacheSize());
            case 2:
                return Integer.valueOf(this.ix.getMemoryCacheSize());
            case 3:
                return Boolean.valueOf(this.ix.isMemoryCache());
            case 4:
                return Boolean.valueOf(this.ix.isDiskCache());
            case 5:
                return this.ix.getCacheDir();
            case 6:
                return Boolean.valueOf(this.ix.isQueryAll());
            case 7:
                return Integer.valueOf(this.ix.getRawMemoryCacheSize());
            case 8:
                return Boolean.valueOf(this.ix.isRawMemoryCache());
            default:
                return null;
        }
    }

    @Override // com.byazt.mr.ix
    public File getCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (File) this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.ix
    public long getFileCacheSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.mr.ix
    public int getMemoryCacheSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.mr.ix
    public int getRawMemoryCacheSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.mr.ix
    public boolean isDiskCache() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.mr.ix
    public boolean isMemoryCache() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.mr.ix
    public boolean isQueryAll() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.mr.ix
    public boolean isRawMemoryCache() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    public l(Function function) {
        this.st = function;
    }
}
