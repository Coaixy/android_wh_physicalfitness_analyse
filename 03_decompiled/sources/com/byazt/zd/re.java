package com.byazt.zd;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.ad.MediationExpressRenderListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1479, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements Function<SparseArray<Object>, Object> {
    private final MediationExpressRenderListener st;

    public re(MediationExpressRenderListener mediationExpressRenderListener) {
        this.st = mediationExpressRenderListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0056, code lost:
    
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
            com.bytedance.sdk.openadsdk.mediation.ad.MediationExpressRenderListener r0 = r6.st
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r7 = com.byazt.n.l.st(r7)
            com.bykv.vk.openvk.api.proto.ValueSet r7 = r7.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r7.intValue(r0)
            r2 = 2
            r3 = 1
            java.lang.Class<android.view.View> r4 = android.view.View.class
            r5 = 0
            switch(r0) {
                case 142101: goto L3e;
                case 142102: goto L2a;
                case 142103: goto L24;
                case 142104: goto L1e;
                default: goto L1d;
            }
        L1d:
            goto L56
        L1e:
            com.bytedance.sdk.openadsdk.mediation.ad.MediationExpressRenderListener r7 = r6.st
            r7.onAdShow()
            goto L56
        L24:
            com.bytedance.sdk.openadsdk.mediation.ad.MediationExpressRenderListener r7 = r6.st
            r7.onAdClick()
            goto L56
        L2a:
            java.lang.Object r0 = r7.objectValue(r5, r4)
            android.view.View r0 = (android.view.View) r0
            java.lang.String r3 = r7.stringValue(r3)
            int r7 = r7.intValue(r2)
            com.bytedance.sdk.openadsdk.mediation.ad.MediationExpressRenderListener r2 = r6.st
            r2.onRenderFail(r0, r3, r7)
            goto L56
        L3e:
            java.lang.Object r0 = r7.objectValue(r5, r4)
            android.view.View r0 = (android.view.View) r0
            float r3 = r7.floatValue(r3)
            float r2 = r7.floatValue(r2)
            r4 = 3
            boolean r7 = r7.booleanValue(r4)
            com.bytedance.sdk.openadsdk.mediation.ad.MediationExpressRenderListener r4 = r6.st
            r4.onRenderSuccess(r0, r3, r2, r7)
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.zd.re.apply(android.util.SparseArray):java.lang.Object");
    }
}
