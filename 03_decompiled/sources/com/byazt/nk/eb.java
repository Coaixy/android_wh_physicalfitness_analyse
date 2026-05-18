package com.byazt.nk;

import android.util.SparseArray;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 774, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public Function<SparseArray<Object>, Object> st;

    public eb(Function<SparseArray<Object>, Object> function) {
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public st ix() {
        Object apply = this.st.apply(com.byazt.kz.k.st().st(271045).st(SparseArray.class).ix());
        if (apply instanceof SparseArray) {
            return new st((SparseArray) apply);
        }
        return null;
    }

    public List<String> l() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 271046);
        sparseArray.put(-99999985, List.class);
        return (List) this.st.apply(sparseArray);
    }

    public int st() {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, 271044);
        sparseArray.put(-99999985, Integer.TYPE);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }
}
