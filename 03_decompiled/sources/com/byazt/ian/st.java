package com.byazt.ian;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1780, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Function<SparseArray<Object>, Object> {
    public final TTNativeAd.AdInteractionListener ix;
    public final ValueSet st = com.byazt.n.l.st;

    public st(TTNativeAd.AdInteractionListener adInteractionListener) {
        this.ix = adInteractionListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0063, code lost:
    
        return null;
     */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r7) {
        /*
            r6 = this;
            com.bytedance.sdk.openadsdk.TTNativeAd$AdInteractionListener r0 = r6.ix
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r7 = com.byazt.n.l.st(r7)
            com.bykv.vk.openvk.api.proto.ValueSet r7 = r7.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r7.intValue(r0)
            r2 = 1
            java.lang.Class<android.view.View> r3 = android.view.View.class
            java.lang.Class<java.lang.Object> r4 = java.lang.Object.class
            r5 = 0
            switch(r0) {
                case 141101: goto L4b;
                case 141102: goto L32;
                case 141103: goto L1f;
                default: goto L1e;
            }
        L1e:
            goto L63
        L1f:
            com.byazt.tck.sl r0 = new com.byazt.tck.sl
            java.lang.Object r7 = r7.objectValue(r5, r4)
            java.util.function.Function r7 = com.byazt.tck.ek.st(r7)
            r0.<init>(r7)
            com.bytedance.sdk.openadsdk.TTNativeAd$AdInteractionListener r7 = r6.ix
            r7.onAdShow(r0)
            goto L63
        L32:
            java.lang.Object r0 = r7.objectValue(r5, r3)
            android.view.View r0 = (android.view.View) r0
            com.byazt.tck.sl r3 = new com.byazt.tck.sl
            java.lang.Object r7 = r7.objectValue(r2, r4)
            java.util.function.Function r7 = com.byazt.tck.ek.st(r7)
            r3.<init>(r7)
            com.bytedance.sdk.openadsdk.TTNativeAd$AdInteractionListener r7 = r6.ix
            r7.onAdCreativeClick(r0, r3)
            goto L63
        L4b:
            java.lang.Object r0 = r7.objectValue(r5, r3)
            android.view.View r0 = (android.view.View) r0
            com.byazt.tck.sl r3 = new com.byazt.tck.sl
            java.lang.Object r7 = r7.objectValue(r2, r4)
            java.util.function.Function r7 = com.byazt.tck.ek.st(r7)
            r3.<init>(r7)
            com.bytedance.sdk.openadsdk.TTNativeAd$AdInteractionListener r7 = r6.ix
            r7.onAdClicked(r0, r3)
        L63:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ian.st.apply(android.util.SparseArray):java.lang.Object");
    }
}
