package com.byazt.mr;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1695, 98})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v implements m, Function {
    public m ix;
    public Function st;

    public v(m mVar) {
        this.ix = mVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        return this.ix.coverterTo((Bitmap) sparseArray.get(1));
    }

    @Override // com.byazt.mr.m
    public Bitmap coverterTo(Bitmap bitmap) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, bitmap);
        return (Bitmap) this.st.apply(sparseArray);
    }

    public v(Function function) {
        this.st = function;
    }
}
