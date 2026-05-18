package com.byazt.nb;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 110, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Function<SparseArray<Object>, Object> {
    public final CSJSplashAd.SplashCardListener st;

    public ix(CSJSplashAd.SplashCardListener splashCardListener) {
        this.st = splashCardListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        return null;
     */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r5) {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.CSJSplashAd$SplashCardListener r0 = r4.st
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r5 = com.byazt.n.l.st(r5)
            com.bykv.vk.openvk.api.proto.ValueSet r5 = r5.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r5.intValue(r0)
            switch(r0) {
                case 112102: goto L35;
                case 112103: goto L2f;
                case 121201: goto L19;
                default: goto L18;
            }
        L18:
            goto L3a
        L19:
            com.byazt.tck.ix r0 = new com.byazt.tck.ix
            r2 = 0
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            java.lang.Object r5 = r5.objectValue(r2, r3)
            java.util.function.Function r5 = com.byazt.tck.ek.st(r5)
            r0.<init>(r5)
            com.bytedance.sdk.openadsdk.CSJSplashAd$SplashCardListener r5 = r4.st
            r5.onSplashCardReadyToShow(r0)
            goto L3a
        L2f:
            com.bytedance.sdk.openadsdk.CSJSplashAd$SplashCardListener r5 = r4.st
            r5.onSplashCardClose()
            goto L3a
        L35:
            com.bytedance.sdk.openadsdk.CSJSplashAd$SplashCardListener r5 = r4.st
            r5.onSplashCardClick()
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.nb.ix.apply(android.util.SparseArray):java.lang.Object");
    }
}
