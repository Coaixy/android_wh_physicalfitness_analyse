package com.byazt.ff;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.EventListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1835, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements Function<SparseArray<Object>, Object> {
    public EventListener st;

    public k(EventListener eventListener) {
        this.st = eventListener;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null || this.st == null) {
            return null;
        }
        return this.st.onEvent(((Integer) sparseArray.get(-99999987)).intValue(), com.byazt.gzg.st.st((SparseArray<Object>) sparseArray.get(-99999979)));
    }
}
