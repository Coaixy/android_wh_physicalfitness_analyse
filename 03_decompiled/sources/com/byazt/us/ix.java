package com.byazt.us;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 176, 13})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements st, Function {
    public st ix;
    public Function st;

    public ix(st stVar) {
        this.ix = stVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                this.ix.setRootDir((String) sparseArray.get(1));
                return null;
            case 2:
                return this.ix.getRewardFullCacheDir();
            case 3:
                return this.ix.getBrandCacheDir();
            case 4:
                return this.ix.getSplashCacheDir();
            case 5:
                return this.ix.getOtherCacheDir();
            case 6:
                this.ix.clearCache();
                return null;
            case 7:
                Object obj2 = sparseArray.get(1);
                if (obj2 != null) {
                    obj2 = new e((Function) obj2);
                }
                return Boolean.valueOf(this.ix.isVideoCached((ek) obj2));
            case 8:
                Object obj3 = sparseArray.get(1);
                if (obj3 != null) {
                    obj3 = new e((Function) obj3);
                }
                return Long.valueOf(this.ix.getCachedSize((ek) obj3));
            default:
                return null;
        }
    }

    @Override // com.byazt.us.st
    public void clearCache() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.st
    public String getBrandCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.st
    public long getCachedSize(ek ekVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        if (ekVar != null) {
            ekVar = new e(ekVar);
        }
        sparseArray.put(1, ekVar);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.us.st
    public String getOtherCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.st
    public String getRewardFullCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.st
    public String getSplashCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.st
    public boolean isVideoCached(ek ekVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        if (ekVar != null) {
            ekVar = new e(ekVar);
        }
        sparseArray.put(1, ekVar);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.st
    public void setRootDir(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    public ix(Function function) {
        this.st = function;
    }
}
