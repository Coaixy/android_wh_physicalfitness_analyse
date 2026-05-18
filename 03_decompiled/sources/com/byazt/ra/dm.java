package com.byazt.ra;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hv.ab;
import com.byazt.hv.z;
import com.byazt.lf.k;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 101, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends com.byazt.ls.k {
    public lg ix;
    public final ab st;

    public dm(ab abVar) {
        this.st = abVar;
    }

    @DungeonFlag
    private void st(Object obj) {
        if (obj instanceof Function) {
            Function<SparseArray<Object>, Object> function = (Function) obj;
            if (st(function, "mediation_qa_common")) {
                com.byazt.fh.ix.st().st(function);
                com.byazt.kz.k st = com.byazt.kz.k.st();
                st.st(10009).st(Void.class);
                st.st(20009, com.byazt.fh.ix.st());
                function.apply(st.ix());
            }
        }
    }

    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        Object apply;
        if (i == -99999986) {
            ab abVar = this.st;
            if (abVar != null) {
                return (T) abVar.st();
            }
        } else if (i == 6) {
            Bundle bundle = pluginValueSet != null ? (Bundle) pluginValueSet.objectValue(10, Bundle.class) : null;
            Class cls2 = pluginValueSet != null ? (Class) pluginValueSet.objectValue(9, Class.class) : null;
            if (bundle != null && TextUtils.equals(bundle.getString("mediation_manager"), "mediation_manager")) {
                if (this.ix == null) {
                    this.ix = new lg();
                }
                return (T) this.ix;
            }
            if (com.byazt.lf.k.st(cls2, bundle)) {
                ab abVar2 = this.st;
                if (abVar2 != null) {
                    Object apply2 = abVar2.apply(pluginValueSet.sparseArray());
                    if (apply2 instanceof k.st) {
                        return (T) com.byazt.lf.k.st(new m((k.st) apply2), cls2, bundle);
                    }
                }
                return null;
            }
            ab abVar3 = this.st;
            if (abVar3 != null) {
                return (T) abVar3.apply(pluginValueSet.sparseArray());
            }
        } else if (i == 4) {
            Object objectValue = pluginValueSet != null ? pluginValueSet.objectValue(8, Object.class) : null;
            if (z.dm() && (objectValue instanceof Function)) {
                Function function = (Function) objectValue;
                PluginValueSet ix = com.byazt.n.st.st(com.byazt.kz.l.st((Function<SparseArray<Object>, Object>) function)).ix();
                if (ix != null && ix.intValue(10000) == 1 && (apply = function.apply(com.byazt.kz.k.st().st(5).st(Object.class).ix())) != null) {
                    com.byazt.cm.st.v().st(apply);
                }
            }
            if (com.byazt.hv.dm.iy().jz()) {
                st(objectValue);
            }
            ab abVar4 = this.st;
            if (abVar4 != null) {
                return (T) abVar4.apply(pluginValueSet.sparseArray());
            }
        } else {
            ab abVar5 = this.st;
            if (abVar5 != null) {
                return (T) abVar5.apply(pluginValueSet.sparseArray());
            }
        }
        return null;
    }

    private boolean st(Function function, String str) {
        com.byazt.kz.k st = com.byazt.kz.k.st();
        st.st(10008).st(String.class);
        return str.equals(function.apply(st.ix()));
    }
}
