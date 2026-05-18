package com.byazt.ze;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1709, 107})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f implements iy {
    public Function st;

    public f(Function function) {
        this.st = function;
    }

    @Override // com.byazt.ze.iy
    public String get(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.ze.iy
    public boolean getBoolean(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, str);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.ze.iy
    public int getInt(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.ze.iy
    public long getLong(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, str);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.ze.iy
    public void set(String str, String str2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        this.st.apply(sparseArray);
    }
}
