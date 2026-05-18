package com.byazt.ux;

import android.util.SparseArray;
import com.bytedance.android.live.base.api.callback.Callback;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1322, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Callback<Object> {
    public final Function<SparseArray<Object>, Object> st;

    public st(Function<SparseArray<Object>, Object> function) {
        this.st = function;
    }

    @Override // com.bytedance.android.live.base.api.callback.Callback
    public void invoke(Object obj) {
        if (this.st != null) {
            this.st.apply(com.byazt.n.l.st().st(0, obj).st(-99999987, 1).ix().sparseArray());
        }
    }
}
