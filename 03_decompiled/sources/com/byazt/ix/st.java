package com.byazt.ix;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 13, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Function<SparseArray<Object>, Object> {
    public final TTDrawFeedAd.DrawVideoListener st;

    public st(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        this.st = drawVideoListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        return null;
     */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r3) {
        /*
            r2 = this;
            com.bytedance.sdk.openadsdk.TTDrawFeedAd$DrawVideoListener r0 = r2.st
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r3 = com.byazt.n.l.st(r3)
            com.bykv.vk.openvk.api.proto.ValueSet r3 = r3.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r3 = r3.intValue(r0)
            switch(r3) {
                case 171101: goto L1f;
                case 171102: goto L19;
                default: goto L18;
            }
        L18:
            goto L24
        L19:
            com.bytedance.sdk.openadsdk.TTDrawFeedAd$DrawVideoListener r3 = r2.st
            r3.onClickRetry()
            goto L24
        L1f:
            com.bytedance.sdk.openadsdk.TTDrawFeedAd$DrawVideoListener r3 = r2.st
            r3.onClick()
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ix.st.apply(android.util.SparseArray):java.lang.Object");
    }
}
