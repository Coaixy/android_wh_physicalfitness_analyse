package com.byazt.ia;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdNative;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1049, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements Function<SparseArray<Object>, Object> {
    public final TTAdNative.CSJSplashAdListener st;

    public ix(TTAdNative.CSJSplashAdListener cSJSplashAdListener) {
        this.st = cSJSplashAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0075, code lost:
    
        return null;
     */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r6) {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.TTAdNative$CSJSplashAdListener r0 = r5.st
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r6 = com.byazt.n.l.st(r6)
            com.bykv.vk.openvk.api.proto.ValueSet r6 = r6.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r6.intValue(r0)
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            r3 = 0
            switch(r0) {
                case 114102: goto L63;
                case 114103: goto L50;
                case 114104: goto L3d;
                case 114105: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L75
        L1c:
            com.byazt.tck.ix r0 = new com.byazt.tck.ix
            java.lang.Object r3 = r6.objectValue(r3, r2)
            java.util.function.Function r3 = com.byazt.tck.ek.st(r3)
            r0.<init>(r3)
            com.byazt.tck.st r3 = new com.byazt.tck.st
            r4 = 1
            java.lang.Object r6 = r6.objectValue(r4, r2)
            java.util.function.Function r6 = com.byazt.tck.ek.st(r6)
            r3.<init>(r6)
            com.bytedance.sdk.openadsdk.TTAdNative$CSJSplashAdListener r6 = r5.st
            r6.onSplashRenderFail(r0, r3)
            goto L75
        L3d:
            com.byazt.tck.ix r0 = new com.byazt.tck.ix
            java.lang.Class<java.util.function.Function> r2 = java.util.function.Function.class
            java.lang.Object r6 = r6.objectValue(r3, r2)
            java.util.function.Function r6 = (java.util.function.Function) r6
            r0.<init>(r6)
            com.bytedance.sdk.openadsdk.TTAdNative$CSJSplashAdListener r6 = r5.st
            r6.onSplashRenderSuccess(r0)
            goto L75
        L50:
            com.byazt.tck.st r0 = new com.byazt.tck.st
            java.lang.Object r6 = r6.objectValue(r3, r2)
            java.util.function.Function r6 = com.byazt.tck.ek.st(r6)
            r0.<init>(r6)
            com.bytedance.sdk.openadsdk.TTAdNative$CSJSplashAdListener r6 = r5.st
            r6.onSplashLoadFail(r0)
            goto L75
        L63:
            java.lang.Object r6 = r6.objectValue(r3, r2)
            java.util.function.Function r6 = com.byazt.tck.ek.st(r6)
            com.byazt.tck.ix r0 = new com.byazt.tck.ix
            r0.<init>(r6)
            com.bytedance.sdk.openadsdk.TTAdNative$CSJSplashAdListener r6 = r5.st
            r6.onSplashLoadSuccess(r0)
        L75:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ia.ix.apply(android.util.SparseArray):java.lang.Object");
    }
}
