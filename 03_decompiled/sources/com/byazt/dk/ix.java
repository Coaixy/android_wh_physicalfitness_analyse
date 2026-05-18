package com.byazt.dk;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.mediation.ad.MediationAdDislike;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 891, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements Function<SparseArray<Object>, Object> {
    private final MediationAdDislike st;

    public ix(MediationAdDislike mediationAdDislike) {
        this.st = mediationAdDislike;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0034, code lost:
    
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
            com.bytedance.sdk.openadsdk.mediation.ad.MediationAdDislike r0 = r4.st
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.byazt.n.l r5 = com.byazt.n.l.st(r5)
            com.bykv.vk.openvk.api.proto.ValueSet r5 = r5.ix()
            r0 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r0 = r5.intValue(r0)
            switch(r0) {
                case 270032: goto L2f;
                case 270033: goto L19;
                default: goto L18;
            }
        L18:
            goto L34
        L19:
            com.byazt.dk.st r0 = new com.byazt.dk.st
            r2 = 0
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            java.lang.Object r5 = r5.objectValue(r2, r3)
            java.util.function.Function r5 = com.byazt.tck.ek.st(r5)
            r0.<init>(r5)
            com.bytedance.sdk.openadsdk.mediation.ad.MediationAdDislike r5 = r4.st
            r5.setDislikeCallback(r0)
            goto L34
        L2f:
            com.bytedance.sdk.openadsdk.mediation.ad.MediationAdDislike r5 = r4.st
            r5.showDislikeDialog()
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.dk.ix.apply(android.util.SparseArray):java.lang.Object");
    }
}
