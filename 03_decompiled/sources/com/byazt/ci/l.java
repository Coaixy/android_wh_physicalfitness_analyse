package com.byazt.ci;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 967, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements Function<SparseArray<Object>, Object> {
    public final TTNativeExpressAd.ExpressVideoAdListener ix;
    public final ValueSet st = com.byazt.n.l.st;

    public l(TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener) {
        this.ix = expressVideoAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
    
        return null;
     */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r8) {
        /*
            r7 = this;
            com.bytedance.sdk.openadsdk.TTNativeExpressAd$ExpressVideoAdListener r0 = r7.ix
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r8 = com.byazt.n.l.st(r8)
            com.bykv.vk.openvk.api.proto.ValueSet r8 = r8.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r8.intValue(r0)
            r2 = 1
            r3 = 0
            switch(r0) {
                case 152101: goto L55;
                case 152102: goto L47;
                case 152103: goto L41;
                case 152104: goto L3b;
                case 152105: goto L35;
                case 152106: goto L27;
                case 152107: goto L21;
                case 152108: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L5a
        L1b:
            com.bytedance.sdk.openadsdk.TTNativeExpressAd$ExpressVideoAdListener r8 = r7.ix
            r8.onClickRetry()
            goto L5a
        L21:
            com.bytedance.sdk.openadsdk.TTNativeExpressAd$ExpressVideoAdListener r8 = r7.ix
            r8.onVideoAdComplete()
            goto L5a
        L27:
            long r3 = r8.longValue(r3)
            long r5 = r8.longValue(r2)
            com.bytedance.sdk.openadsdk.TTNativeExpressAd$ExpressVideoAdListener r8 = r7.ix
            r8.onProgressUpdate(r3, r5)
            goto L5a
        L35:
            com.bytedance.sdk.openadsdk.TTNativeExpressAd$ExpressVideoAdListener r8 = r7.ix
            r8.onVideoAdContinuePlay()
            goto L5a
        L3b:
            com.bytedance.sdk.openadsdk.TTNativeExpressAd$ExpressVideoAdListener r8 = r7.ix
            r8.onVideoAdPaused()
            goto L5a
        L41:
            com.bytedance.sdk.openadsdk.TTNativeExpressAd$ExpressVideoAdListener r8 = r7.ix
            r8.onVideoAdStartPlay()
            goto L5a
        L47:
            int r0 = r8.intValue(r3)
            int r8 = r8.intValue(r2)
            com.bytedance.sdk.openadsdk.TTNativeExpressAd$ExpressVideoAdListener r2 = r7.ix
            r2.onVideoError(r0, r8)
            goto L5a
        L55:
            com.bytedance.sdk.openadsdk.TTNativeExpressAd$ExpressVideoAdListener r8 = r7.ix
            r8.onVideoLoad()
        L5a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ci.l.apply(android.util.SparseArray):java.lang.Object");
    }
}
