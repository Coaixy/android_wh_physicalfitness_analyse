package com.byazt.ian;

import android.util.SparseArray;
import android.view.View;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1780, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements Function<SparseArray<Object>, Object> {
    public final TTNativeAd.ExpressRenderListener st;

    public l(TTNativeAd.ExpressRenderListener expressRenderListener) {
        this.st = expressRenderListener;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.st == null) {
            return null;
        }
        ValueSet ix = com.byazt.n.l.st(sparseArray).ix();
        if (ix.intValue(-99999987) == 142101) {
            this.st.onRenderSuccess((View) ix.objectValue(0, View.class), ix.floatValue(1), ix.floatValue(2), ix.booleanValue(3));
        }
        return null;
    }
}
