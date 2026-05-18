package com.byazt.kq;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.nt.lg;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 2100, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st implements Function<SparseArray<Object>, Object> {
    public static volatile st st;

    private void ix() {
        if (Zeus.hasInit()) {
            return;
        }
        lg.st(TTAppContextHolder.getContext());
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    private Plugin st(ValueSet valueSet) {
        if (valueSet == null) {
            return null;
        }
        String stringValue = valueSet.stringValue(0);
        if (TextUtils.isEmpty(stringValue)) {
            return null;
        }
        return Zeus.getPlugin(stringValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(android.util.SparseArray<java.lang.Object> r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            com.byazt.n.l r4 = com.byazt.n.l.st(r4)
            com.bykv.vk.openvk.api.proto.ValueSet r4 = r4.ix()
            r1 = -99999987(0xfffffffffa0a1f0d, float:-1.7929169E35)
            int r1 = r4.intValue(r1)
            r2 = -99999986(0xfffffffffa0a1f0e, float:-1.792917E35)
            if (r1 == r2) goto Le4
            r2 = 13
            if (r1 == r2) goto Ld9
            r2 = 109(0x6d, float:1.53E-43)
            if (r1 == r2) goto Ld5
            r2 = 0
            switch(r1) {
                case 4: goto Lca;
                case 5: goto Lbd;
                case 6: goto Lb0;
                case 7: goto La3;
                case 8: goto L7e;
                default: goto L24;
            }
        L24:
            switch(r1) {
                case 100: goto L76;
                case 101: goto L5f;
                case 102: goto L4f;
                case 103: goto L3f;
                case 104: goto La3;
                case 105: goto Lb0;
                case 106: goto L29;
                default: goto L27;
            }
        L27:
            goto Ld8
        L29:
            java.lang.Class<com.bytedance.sdk.openadsdk.TTPluginListener> r1 = com.bytedance.sdk.openadsdk.TTPluginListener.class
            java.lang.Object r4 = r4.objectValue(r2, r1)
            com.bytedance.sdk.openadsdk.TTPluginListener r4 = (com.bytedance.sdk.openadsdk.TTPluginListener) r4
            if (r4 == 0) goto L3e
            android.content.Context r1 = com.bytedance.sdk.openadsdk.TTAppContextHolder.getContext()
            com.byazt.nt.lg r1 = com.byazt.nt.lg.st(r1)
            r1.ix(r4)
        L3e:
            return r0
        L3f:
            com.bytedance.pangle.plugin.Plugin r4 = r3.st(r4)
            if (r4 == 0) goto L4e
            int r4 = r4.getVersion()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L4e:
            return r0
        L4f:
            com.bytedance.pangle.plugin.Plugin r4 = r3.st(r4)
            if (r4 == 0) goto L5e
            int r4 = r4.getInternalVersionCode()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L5e:
            return r0
        L5f:
            android.content.Context r1 = com.bytedance.sdk.openadsdk.TTAppContextHolder.getContext()
            com.byazt.nt.lg.st(r1)
            com.bytedance.pangle.plugin.Plugin r4 = r3.st(r4)
            if (r4 == 0) goto L75
            int r4 = r4.getApiVersionCode()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L75:
            return r0
        L76:
            java.lang.String r4 = r4.stringValue(r2)
            com.bytedance.pangle.Zeus.unInstallPlugin(r4)
            return r0
        L7e:
            java.lang.String r4 = r4.stringValue(r2)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L97
            java.lang.String r0 = com.byazt.nt.lg.st(r4)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L99
            java.lang.String r0 = com.byazt.nt.lg.ix(r4)
            goto L99
        L97:
            java.lang.String r0 = ""
        L99:
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 == 0) goto La2
            java.lang.String r4 = "0.0.0.0"
            return r4
        La2:
            return r0
        La3:
            java.lang.String r4 = r4.stringValue(r2)
            boolean r4 = com.bytedance.pangle.Zeus.isPluginLoaded(r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        Lb0:
            java.lang.String r4 = r4.stringValue(r2)
            boolean r4 = com.bytedance.pangle.Zeus.isPluginInstalled(r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        Lbd:
            java.lang.String r4 = r4.stringValue(r2)
            boolean r4 = com.bytedance.pangle.Zeus.loadPlugin(r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        Lca:
            java.lang.String r4 = r4.stringValue(r2)
            com.bytedance.pangle.plugin.Plugin r4 = com.bytedance.pangle.Zeus.getPlugin(r4)
            com.bytedance.pangle.PluginClassLoader r4 = r4.mClassLoader
            return r4
        Ld5:
            r3.ix()
        Ld8:
            return r0
        Ld9:
            com.bytedance.pangle.plugin.Plugin r4 = r3.st(r4)
            if (r4 == 0) goto Le4
            org.json.JSONObject r4 = r4.getJsonConfig()
            return r4
        Le4:
            com.byazt.n.l r4 = com.byazt.n.l.st()
            r0 = 10000(0x2710, float:1.4013E-41)
            r1 = 4
            com.byazt.n.l r4 = r4.st(r0, r1)
            com.bykv.vk.openvk.api.proto.ValueSet r4 = r4.ix()
            android.util.SparseArray r4 = r4.sparseArray()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.kq.st.apply(android.util.SparseArray):java.lang.Object");
    }
}
