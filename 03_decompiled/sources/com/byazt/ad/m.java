package com.byazt.ad;

import android.content.Context;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 730, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class m {
    public abstract JSONObject ix(Context context);

    public abstract void st(int i, lg lgVar);

    public void st(Context context) {
        l lVar;
        if (st() && (lVar = (l) com.byazt.zx.l.st("pitaya")) != null && lVar.isPitayaEnvAvailable()) {
            final JSONObject ix = ix(context);
            lVar.runTask("common", ix, new com.byazt.ls.k() { // from class: com.byazt.ad.m.1
                @Override // com.byazt.ls.k
                public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
                    SparseArray sparseArray = (SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class);
                    com.byazt.vl.ax.st();
                    com.byazt.vl.ax.st((SparseArray<Object>) sparseArray, ix);
                    m.this.st(i, new lg(sparseArray, i));
                    return null;
                }
            });
        }
    }

    public abstract boolean st();
}
