package com.byazt.uj;

import android.graphics.Bitmap;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 471, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class lg extends m {
    public PluginValueSet st;

    private PluginValueSet gi() {
        return super.u_();
    }

    @Override // com.byazt.uj.m, com.byazt.uj.t, com.byazt.uj.dm, java.util.function.Function
    /* renamed from: st */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        if (intValue == -99999986) {
            return u_().sparseArray();
        }
        if (intValue != 140111) {
            switch (intValue) {
                case 170101:
                    st(ix.booleanValue(0));
                    break;
                case 170102:
                    st((Bitmap) ix.objectValue(0, Bitmap.class), ix.intValue(1));
                    break;
                case 170103:
                    st(new com.byazt.ai.st((Function) ix.objectValue(0, Function.class)));
                    break;
                default:
                    return super.apply(sparseArray);
            }
        } else {
            Function function = (Function) ix.objectValue(0, Function.class);
            st(ix.intValue(1) == 1 ? new com.byazt.ml.eb(function) : new com.byazt.xr.l(function));
        }
        return null;
    }

    public abstract void st(Bitmap bitmap, int i);

    public abstract void st(com.byazt.ai.st stVar);

    public abstract void st(boolean z);

    @Override // com.byazt.uj.m, com.byazt.uj.t
    public PluginValueSet u_() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet gi = gi();
        this.st = gi;
        return gi;
    }
}
