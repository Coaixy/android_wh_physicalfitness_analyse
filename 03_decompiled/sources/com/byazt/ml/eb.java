package com.byazt.ml;

import android.util.SparseArray;
import android.view.View;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1027, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends com.byazt.xr.l {
    public final Function<SparseArray<Object>, Object> st;

    public eb(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.st = function == null ? com.byazt.n.st.ix : function;
    }

    public void ix() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 142104);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st(View view, String str, int i) {
        SparseArray<Object> sparseArray = new SparseArray<>(5);
        sparseArray.put(0, view);
        sparseArray.put(1, str);
        sparseArray.put(2, Integer.valueOf(i));
        sparseArray.put(-99999987, 142102);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }

    public void st() {
        SparseArray<Object> sparseArray = new SparseArray<>(2);
        sparseArray.put(-99999987, 142103);
        sparseArray.put(-99999985, Void.class);
        this.st.apply(sparseArray);
    }
}
