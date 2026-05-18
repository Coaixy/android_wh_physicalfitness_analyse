package com.byazt.yq;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 153, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class eb extends l {
    public PluginValueSet st;

    private PluginValueSet sl() {
        com.byazt.n.st st = com.byazt.n.st.st(super.v());
        st.st(270008, com.byazt.th.k.st((Supplier) new Supplier<Boolean>() { // from class: com.byazt.yq.eb.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(eb.this.st());
            }
        }));
        st.st(270011, com.byazt.th.k.st((Supplier) new Supplier<Boolean>() { // from class: com.byazt.yq.eb.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(eb.this.k());
            }
        }));
        return st.ix();
    }

    public abstract void ix();

    public abstract boolean k();

    public abstract void l();

    @Override // com.byazt.yq.l, java.util.function.Function
    /* renamed from: st */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        switch (intValue) {
            case -99999986:
                PluginValueSet pluginValueSet = this.st;
                if (pluginValueSet != null) {
                    return pluginValueSet.sparseArray();
                }
                PluginValueSet sl = sl();
                this.st = sl;
                return sl.sparseArray();
            case 270009:
                st(ix.booleanValue(0));
                return null;
            case 270010:
                st(new com.byazt.ml.re((Function) ix.objectValue(0, Function.class)));
                return null;
            case 271048:
                ix();
                return null;
            case 271049:
                l();
                return null;
            default:
                return super.apply(sparseArray);
        }
    }

    public abstract void st(com.byazt.ml.re reVar);

    public abstract void st(boolean z);

    public abstract boolean st();
}
