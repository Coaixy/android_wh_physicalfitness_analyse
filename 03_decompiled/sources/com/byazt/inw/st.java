package com.byazt.inw;

import android.util.SparseArray;
import com.byazt.n.l;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 215, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Function<SparseArray<Object>, Object> {
    public final TTFullScreenVideoAd.FullScreenVideoAdInteractionListener ix;
    public ValueSet st = l.st;

    public st(TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener) {
        this.ix = fullScreenVideoAdInteractionListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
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
            com.bytedance.sdk.openadsdk.TTFullScreenVideoAd$FullScreenVideoAdInteractionListener r0 = r2.ix
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r3 = com.byazt.n.l.st(r3)
            com.bykv.vk.openvk.api.proto.ValueSet r3 = r3.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r3 = r3.intValue(r0)
            switch(r3) {
                case 131101: goto L31;
                case 131102: goto L2b;
                case 131103: goto L25;
                case 131104: goto L1f;
                case 131105: goto L19;
                default: goto L18;
            }
        L18:
            goto L36
        L19:
            com.bytedance.sdk.openadsdk.TTFullScreenVideoAd$FullScreenVideoAdInteractionListener r3 = r2.ix
            r3.onSkippedVideo()
            goto L36
        L1f:
            com.bytedance.sdk.openadsdk.TTFullScreenVideoAd$FullScreenVideoAdInteractionListener r3 = r2.ix
            r3.onVideoComplete()
            goto L36
        L25:
            com.bytedance.sdk.openadsdk.TTFullScreenVideoAd$FullScreenVideoAdInteractionListener r3 = r2.ix
            r3.onAdClose()
            goto L36
        L2b:
            com.bytedance.sdk.openadsdk.TTFullScreenVideoAd$FullScreenVideoAdInteractionListener r3 = r2.ix
            r3.onAdVideoBarClick()
            goto L36
        L31:
            com.bytedance.sdk.openadsdk.TTFullScreenVideoAd$FullScreenVideoAdInteractionListener r3 = r2.ix
            r3.onAdShow()
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.inw.st.apply(android.util.SparseArray):java.lang.Object");
    }
}
