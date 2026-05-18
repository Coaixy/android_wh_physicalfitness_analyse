package com.byazt.vb;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdNative;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1090, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements Function<SparseArray<Object>, Object> {
    public final TTAdNative.FullScreenVideoAdListener st;

    public l(TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        this.st = fullScreenVideoAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0052, code lost:
    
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
            com.bytedance.sdk.openadsdk.TTAdNative$FullScreenVideoAdListener r0 = r4.st
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r5 = com.byazt.n.l.st(r5)
            com.bykv.vk.openvk.api.proto.ValueSet r5 = r5.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r5.intValue(r0)
            java.lang.Class<java.util.function.Function> r2 = java.util.function.Function.class
            r3 = 0
            switch(r0) {
                case 132101: goto L44;
                case 132102: goto L33;
                case 132103: goto L22;
                case 132104: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L52
        L1c:
            com.bytedance.sdk.openadsdk.TTAdNative$FullScreenVideoAdListener r5 = r4.st
            r5.onFullScreenVideoCached()
            goto L52
        L22:
            com.byazt.tck.m r0 = new com.byazt.tck.m
            java.lang.Object r5 = r5.objectValue(r3, r2)
            java.util.function.Function r5 = (java.util.function.Function) r5
            r0.<init>(r5)
            com.bytedance.sdk.openadsdk.TTAdNative$FullScreenVideoAdListener r5 = r4.st
            r5.onFullScreenVideoCached(r0)
            goto L52
        L33:
            com.byazt.tck.m r0 = new com.byazt.tck.m
            java.lang.Object r5 = r5.objectValue(r3, r2)
            java.util.function.Function r5 = (java.util.function.Function) r5
            r0.<init>(r5)
            com.bytedance.sdk.openadsdk.TTAdNative$FullScreenVideoAdListener r5 = r4.st
            r5.onFullScreenVideoAdLoad(r0)
            goto L52
        L44:
            int r0 = r5.intValue(r3)
            r2 = 1
            java.lang.String r5 = r5.stringValue(r2)
            com.bytedance.sdk.openadsdk.TTAdNative$FullScreenVideoAdListener r2 = r4.st
            r2.onError(r0, r5)
        L52:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.vb.l.apply(android.util.SparseArray):java.lang.Object");
    }
}
