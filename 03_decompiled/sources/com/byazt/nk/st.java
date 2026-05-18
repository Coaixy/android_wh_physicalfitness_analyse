package com.byazt.nk;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.ad.IMediationAdSlot;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 774, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.cy.ix {
    public final PluginValueSet ix;

    public st(SparseArray<Object> sparseArray) {
        super(sparseArray);
        this.ix = com.byazt.n.st.st(sparseArray).ix();
    }

    private static Function<SparseArray<Object>, Object> st(PluginValueSet pluginValueSet) {
        Object obj;
        if (pluginValueSet != null) {
            obj = pluginValueSet.objectValue(8260028, Object.class);
            if (obj == null) {
                try {
                    obj = pluginValueSet.objectValue(260026, Function.class);
                } catch (Throwable unused) {
                }
            }
        } else {
            obj = null;
        }
        return com.byazt.pj.l.st(obj);
    }

    public Map ab() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet == null) {
            return null;
        }
        return (Map) pluginValueSet.objectValue(8260032, Map.class);
    }

    public boolean gi() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet == null) {
            return false;
        }
        return pluginValueSet.booleanValue(8260030);
    }

    public ix qj() {
        Function<SparseArray<Object>, Object> st = st(this.ix);
        if (st != null) {
            return new ix(st);
        }
        return null;
    }

    public PluginValueSet wy() {
        return this.ix;
    }

    public String z() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet == null) {
            return null;
        }
        return (String) pluginValueSet.objectValue(8260029, String.class);
    }

    public static final PluginValueSet st(com.byazt.cy.ix ixVar) {
        return st(ixVar, null, false);
    }

    public static final PluginValueSet st(com.byazt.cy.ix ixVar, String str, boolean z) {
        com.byazt.n.st st = com.byazt.n.st.st();
        if (ixVar == null) {
            return st.ix();
        }
        st.st(260001, ixVar.st());
        st.st(260002, ixVar.ix());
        st.st(260003, ixVar.l());
        st.st(260004, ixVar.k());
        st.st(260005, ixVar.eb());
        st.st(260006, ixVar.re());
        st.st(260007, ixVar.mi());
        st.st(7, ixVar.re());
        st.st(8, ixVar.mi());
        st.st(260008, ixVar.dm());
        st.st(260009, ixVar.lg());
        st.st(10, ixVar.dm());
        st.st(9, ixVar.lg());
        st.st(260010, ixVar.m());
        st.st(260011, ixVar.v());
        st.st(2600012, ixVar.sl());
        st.st(260013, ixVar.t());
        st.st(260014, ixVar.ax());
        st.st(260015, ixVar.ek());
        st.st(260016, ixVar.e());
        st.st(260017, ixVar.iy());
        st.st(260018, ixVar.f());
        st.st(260019, ixVar.q());
        st.st(260020, ixVar.g());
        st.st(260021, ixVar.jf());
        st.st(260022, ixVar.i());
        st.st(260023, ixVar.p());
        st.st(8260032, ixVar.mp());
        PluginValueSet pluginValueSet = null;
        try {
            for (Field field : ixVar.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if (field.get(ixVar) instanceof PluginValueSet) {
                    pluginValueSet = (PluginValueSet) field.get(ixVar);
                }
                field.setAccessible(false);
            }
        } catch (Exception unused) {
        }
        if (pluginValueSet != null) {
            st.st(8260028, st(pluginValueSet));
            if (com.byazt.m.st.st().ix() < 7400) {
                st.st(260027, pluginValueSet.objectValue(260027, IMediationAdSlot.class));
            }
        }
        st.st(260024, ixVar.x());
        st.st(260025, ixVar.c());
        st.st(260008, ixVar.dm());
        if (!TextUtils.isEmpty(str)) {
            st.st(8260029, str);
            st.st(8260030, z);
        }
        return st.ix();
    }

    public static PluginValueSet st(PluginValueSet pluginValueSet, String str) {
        com.byazt.n.st st = com.byazt.n.st.st(pluginValueSet);
        st.st(260022, str);
        return st.ix();
    }
}
