package com.byazt.ra;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.cy.ix;
import com.byazt.hd.ax;
import com.byazt.hv.wy;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 101, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements Function<SparseArray<Object>, Object> {
    public Context ix;
    public Function<SparseArray<Object>, Object> st;

    public mi(Context context, Function<SparseArray<Object>, Object> function) {
        this.st = function;
        this.ix = context;
    }

    private void ix(final SparseArray<Object> sparseArray) {
        final PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        final int intValue = ix.intValue(-99999982);
        final String stringValue = ix.stringValue(260004);
        final Function<SparseArray<Object>, Object> function = (Function) ix.objectValue(1, Function.class);
        if (com.byazt.dg.st.st().l()) {
            st.st().st(new com.byazt.bru.k() { // from class: com.byazt.ra.mi.1
                @Override // com.byazt.bru.k
                public String ix() {
                    return stringValue;
                }

                @Override // com.byazt.bru.k
                public void st(boolean z, Map<String, Object> map) {
                    mi.this.st(intValue, sparseArray, ix, function, map, z);
                }

                @Override // com.byazt.bru.k
                public int st() {
                    return intValue;
                }
            });
        } else if (this.st instanceof wy) {
            com.byazt.orw.ix.ix("TMe", "load csj 代码位未开启聚合开关");
            ((wy) this.st).st(intValue, ix, function);
        }
    }

    private PluginValueSet st(PluginValueSet pluginValueSet) {
        JSONArray jSONArray;
        if (pluginValueSet == null) {
            return null;
        }
        String i = new com.byazt.cy.ix(pluginValueSet.sparseArray()).i();
        try {
            if (TextUtils.isEmpty(i)) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray(i);
            }
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                if (optJSONObject != null && TextUtils.equals("personal_ads_type", optJSONObject.optString("name"))) {
                    return pluginValueSet;
                }
            }
            JSONObject jSONObject = new JSONObject();
            com.byazt.gs.l ix = com.byazt.cm.st.v().ix();
            if (ix != null) {
                String str = ix.mi() ? "0" : "1";
                jSONObject.put("name", "personal_ads_type");
                jSONObject.put("value", str);
                jSONArray.put(jSONObject);
                return com.byazt.nk.st.st(pluginValueSet, jSONArray.toString());
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return pluginValueSet;
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        ix(sparseArray);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(int r17, android.util.SparseArray<java.lang.Object> r18, com.bykv.vk.openvk.api.proto.PluginValueSet r19, java.util.function.Function<android.util.SparseArray<java.lang.Object>, java.lang.Object> r20, java.util.Map<java.lang.String, java.lang.Object> r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 1165
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.ra.mi.st(int, android.util.SparseArray, com.bykv.vk.openvk.api.proto.PluginValueSet, java.util.function.Function, java.util.Map, boolean):void");
    }

    private void st(int i, PluginValueSet pluginValueSet) {
        if (this.st instanceof wy) {
            Object objectValue = st(pluginValueSet).objectValue(1, Object.class);
            if (objectValue == null) {
                ax.l("apply->load with null callback");
            } else {
                ((wy) this.st).st(i, pluginValueSet, com.byazt.pj.l.st(objectValue));
            }
        }
    }

    private void st(com.byazt.di.st stVar, ix.st stVar2) {
        stVar2.k(stVar.eb());
        stVar2.st(stVar.l());
        stVar2.ix(stVar.k());
        stVar2.ix(stVar.ix());
        stVar2.st(stVar.st());
    }

    private PluginValueSet st(PluginValueSet pluginValueSet, com.byazt.cy.ix ixVar) {
        com.byazt.n.st st = com.byazt.n.st.st(pluginValueSet);
        st.st(260009, ixVar.lg());
        st.st(260008, ixVar.dm());
        st.st(260007, ixVar.mi());
        st.st(260006, ixVar.re());
        st.st(260004, ixVar.k());
        return st.ix();
    }
}
