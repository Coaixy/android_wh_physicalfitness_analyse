package com.byazt.uj;

import android.util.SparseArray;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 471, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class dm implements Function<SparseArray<Object>, Object> {
    public abstract void ix(Double d);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0069, code lost:
    
        return null;
     */
    @Override // java.util.function.Function
    /* renamed from: st */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r6) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            com.byazt.n.st r6 = com.byazt.n.st.st(r6)
            com.bykv.vk.openvk.api.proto.PluginValueSet r6 = r6.ix()
            r1 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r1 = r6.intValue(r1)
            r2 = -99999985(0xfffffffffa0a1f0f, float:-1.7929173E35)
            java.lang.Class<java.lang.Class> r3 = java.lang.Class.class
            r6.objectValue(r2, r3)
            r2 = -99999986(0xfffffffffa0a1f0e, float:-1.792917E35)
            if (r1 == r2) goto L6a
            r2 = 0
            switch(r1) {
                case 210101: goto L5e;
                case 210102: goto L42;
                case 210103: goto L36;
                case 210104: goto L25;
                default: goto L24;
            }
        L24:
            goto L69
        L25:
            com.byazt.pll.ix r1 = new com.byazt.pll.ix
            java.lang.Class<java.util.function.Function> r3 = java.util.function.Function.class
            java.lang.Object r6 = r6.objectValue(r2, r3)
            java.util.function.Function r6 = (java.util.function.Function) r6
            r1.<init>(r6)
            r5.st(r1)
            goto L69
        L36:
            double r1 = r6.doubleValue(r2)
            java.lang.Double r6 = java.lang.Double.valueOf(r1)
            r5.ix(r6)
            goto L69
        L42:
            double r1 = r6.doubleValue(r2)
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r2 = 1
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Object r2 = r6.objectValue(r2, r3)
            java.lang.String r2 = (java.lang.String) r2
            r4 = 2
            java.lang.Object r6 = r6.objectValue(r4, r3)
            java.lang.String r6 = (java.lang.String) r6
            r5.st(r1, r2, r6)
            goto L69
        L5e:
            double r1 = r6.doubleValue(r2)
            java.lang.Double r6 = java.lang.Double.valueOf(r1)
            r5.st(r6)
        L69:
            return r0
        L6a:
            android.util.SparseArray r6 = new android.util.SparseArray
            r6.<init>()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.uj.dm.apply(android.util.SparseArray):java.lang.Object");
    }

    public abstract void st(com.byazt.pll.ix ixVar);

    public abstract void st(Double d);

    public abstract void st(Double d, String str, String str2);
}
