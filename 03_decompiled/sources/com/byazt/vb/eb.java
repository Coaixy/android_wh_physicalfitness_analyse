package com.byazt.vb;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1090, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements Function<SparseArray<Object>, Object> {
    public final TTAdNative.NativeExpressAdListener st;

    public eb(TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        this.st = nativeExpressAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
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
            com.bytedance.sdk.openadsdk.TTAdNative$NativeExpressAdListener r0 = r4.st
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r5 = com.byazt.n.l.st(r5)
            com.bykv.vk.openvk.api.proto.ValueSet r5 = r5.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r5.intValue(r0)
            r2 = 0
            switch(r0) {
                case 153101: goto L4f;
                case 153102: goto L1a;
                default: goto L19;
            }
        L19:
            goto L5d
        L1a:
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r5 = r5.objectValue(r2, r0)
            java.util.List r5 = (java.util.List) r5
            if (r5 != 0) goto L29
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r2)
        L29:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L32:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L49
            java.lang.Object r2 = r5.next()
            com.byazt.tck.t r3 = new com.byazt.tck.t
            java.util.function.Function r2 = com.byazt.tck.ek.st(r2)
            r3.<init>(r2)
            r0.add(r3)
            goto L32
        L49:
            com.bytedance.sdk.openadsdk.TTAdNative$NativeExpressAdListener r5 = r4.st
            r5.onNativeExpressAdLoad(r0)
            goto L5d
        L4f:
            int r0 = r5.intValue(r2)
            r2 = 1
            java.lang.String r5 = r5.stringValue(r2)
            com.bytedance.sdk.openadsdk.TTAdNative$NativeExpressAdListener r2 = r4.st
            r2.onError(r0, r5)
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.vb.eb.apply(android.util.SparseArray):java.lang.Object");
    }
}
