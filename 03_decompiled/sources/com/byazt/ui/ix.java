package com.byazt.ui;

import android.util.SparseArray;
import com.byazt.n.l;
import com.bytedance.android.live.base.api.ILiveHostActionParam;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1348, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements ILiveHostActionParam {
    public Function<SparseArray<Object>, Object> st;

    public ix(Function<SparseArray<Object>, Object> function) {
        this.st = function;
    }

    @Override // com.bytedance.android.live.base.api.ILiveHostActionParam
    public void logEvent(boolean z, String str, String str2, Map<String, String> map) {
        if (this.st != null) {
            this.st.apply(l.st().st(0, z).st(1, str).st(2, str2).st(3, map).st(-99999987, 1).ix().sparseArray());
        }
    }
}
