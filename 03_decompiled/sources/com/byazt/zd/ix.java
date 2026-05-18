package com.byazt.zd;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationDislikeCallback;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1479, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Function<SparseArray<Object>, Object> {
    private final IMediationDislikeCallback st;

    public ix(IMediationDislikeCallback iMediationDislikeCallback) {
        this.st = iMediationDislikeCallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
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
            com.bytedance.sdk.openadsdk.mediation.ad.IMediationDislikeCallback r0 = r3.st
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r4 = com.byazt.n.l.st(r4)
            com.bykv.vk.openvk.api.proto.ValueSet r4 = r4.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r4.intValue(r0)
            switch(r0) {
                case 268013: goto L25;
                case 268014: goto L1f;
                case 268015: goto L19;
                default: goto L18;
            }
        L18:
            goto L34
        L19:
            com.bytedance.sdk.openadsdk.mediation.ad.IMediationDislikeCallback r4 = r3.st
            r4.onShow()
            goto L34
        L1f:
            com.bytedance.sdk.openadsdk.mediation.ad.IMediationDislikeCallback r4 = r3.st
            r4.onCancel()
            goto L34
        L25:
            r0 = 0
            int r0 = r4.intValue(r0)
            r2 = 1
            java.lang.String r4 = r4.stringValue(r2)
            com.bytedance.sdk.openadsdk.mediation.ad.IMediationDislikeCallback r2 = r3.st
            r2.onSelected(r0, r4)
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zd.ix.apply(android.util.SparseArray):java.lang.Object");
    }
}
