package com.byazt.px;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1199, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Function<SparseArray<Object>, Object> {
    private final IMediationInterstitialFullAdListener st;

    public ix(IMediationInterstitialFullAdListener iMediationInterstitialFullAdListener) {
        this.st = iMediationInterstitialFullAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        return null;
     */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r4) {
        /*
            r3 = this;
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r0 = r3.st
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r4 = com.byazt.n.l.st(r4)
            com.bykv.vk.openvk.api.proto.ValueSet r4 = r4.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r4.intValue(r0)
            r2 = 0
            switch(r0) {
                case 131101: goto L61;
                case 131102: goto L5b;
                case 131103: goto L55;
                case 131104: goto L4f;
                case 131105: goto L49;
                case 131106: goto L3a;
                case 131107: goto L34;
                case 131108: goto L2e;
                case 131109: goto L28;
                case 131110: goto L1a;
                default: goto L19;
            }
        L19:
            goto L66
        L1a:
            java.lang.Class<android.os.Bundle> r0 = android.os.Bundle.class
            java.lang.Object r4 = r4.objectValue(r2, r0)
            android.os.Bundle r4 = (android.os.Bundle) r4
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r0 = r3.st
            r0.onRewardVerify(r4)
            goto L66
        L28:
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r4 = r3.st
            r4.onAdLeftApplication()
            goto L66
        L2e:
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r4 = r3.st
            r4.onAdOpened()
            goto L66
        L34:
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r4 = r3.st
            r4.onVideoError()
            goto L66
        L3a:
            int r0 = r4.intValue(r2)
            r2 = 1
            java.lang.String r4 = r4.stringValue(r2)
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r2 = r3.st
            r2.onInterstitialFullShowFail(r0, r4)
            goto L66
        L49:
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r4 = r3.st
            r4.onSkippedVideo()
            goto L66
        L4f:
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r4 = r3.st
            r4.onVideoComplete()
            goto L66
        L55:
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r4 = r3.st
            r4.onAdClose()
            goto L66
        L5b:
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r4 = r3.st
            r4.onAdVideoBarClick()
            goto L66
        L61:
            com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener r4 = r3.st
            r4.onAdShow()
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.px.ix.apply(android.util.SparseArray):java.lang.Object");
    }
}
