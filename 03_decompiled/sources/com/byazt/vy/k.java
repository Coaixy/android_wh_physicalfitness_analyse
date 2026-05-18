package com.byazt.vy;

import android.util.SparseArray;
import com.byazt.hv.z;
import com.byazt.suh.DownloadMarketInterceptor;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.LongSupplier;

@com.byazt.od.st(st = {0, 1, 778, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class k extends com.byazt.ls.k implements DownloadMarketInterceptor, LongSupplier {
    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet != null && i == 223901) {
            if (!com.byazt.th.k.st(z.k)) {
                pluginValueSet = com.byazt.n.st.st((SparseArray<Object>) pluginValueSet.objectValue(-99999979, SparseArray.class)).ix();
            }
            if (pluginValueSet != null) {
                return (T) com.byazt.kz.k.st().st(223902, interceptObmMarket((Map) com.byazt.n.st.st((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).ix().objectValue(223902, Map.class))).ix();
            }
        }
        return null;
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }
}
