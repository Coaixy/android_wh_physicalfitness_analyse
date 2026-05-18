package com.byazt.nk;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 774, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet k() {
        return com.byazt.n.st.st().ix();
    }

    public abstract void ix();

    public PluginValueSet l() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet k = k();
        this.st = k;
        return k;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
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
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            com.byazt.n.st r5 = com.byazt.n.st.st(r5)
            com.bykv.vk.openvk.api.proto.PluginValueSet r5 = r5.ix()
            r1 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r1 = r5.intValue(r1)
            r2 = -99999985(0xfffffffffa0a1f0f, float:-1.7929173E35)
            java.lang.Class<java.lang.Class> r3 = java.lang.Class.class
            r5.objectValue(r2, r3)
            r2 = -99999986(0xfffffffffa0a1f0e, float:-1.792917E35)
            if (r1 == r2) goto L3e
            switch(r1) {
                case 268013: goto L2c;
                case 268014: goto L28;
                case 268015: goto L24;
                default: goto L23;
            }
        L23:
            goto L3d
        L24:
            r4.ix()
            goto L3d
        L28:
            r4.st()
            goto L3d
        L2c:
            r1 = 0
            int r1 = r5.intValue(r1)
            r2 = 1
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Object r5 = r5.objectValue(r2, r3)
            java.lang.String r5 = (java.lang.String) r5
            r4.st(r1, r5)
        L3d:
            return r0
        L3e:
            com.bykv.vk.openvk.api.proto.PluginValueSet r5 = r4.l()
            android.util.SparseArray r5 = r5.sparseArray()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.nk.l.apply(android.util.SparseArray):java.lang.Object");
    }

    public abstract void st();

    public abstract void st(int i, String str);
}
