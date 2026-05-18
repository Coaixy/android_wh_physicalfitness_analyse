package com.byazt.hg;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdInteractionListener;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1483, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ix implements Function<SparseArray<Object>, Object> {
    public final TTAdInteractionListener st;

    public ix(TTAdInteractionListener tTAdInteractionListener) {
        this.st = tTAdInteractionListener;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st == null) {
            return null;
        }
        ValueSet ix = com.byazt.n.l.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        if (intValue == -2147483647) {
            return "TTAdInteractionListener";
        }
        if (intValue == 100101) {
            this.st.onAdEvent(ix.intValue(0), (Map) ix.objectValue(1, Map.class));
        }
        return null;
    }
}
