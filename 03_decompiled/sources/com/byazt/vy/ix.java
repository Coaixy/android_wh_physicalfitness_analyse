package com.byazt.vy;

import android.util.SparseArray;
import com.byazt.hv.z;
import com.byazt.suh.IDownloadButtonClickListener;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.LongSupplier;

@com.byazt.od.st(st = {0, 1, 778, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class ix extends com.byazt.ls.k implements IDownloadButtonClickListener, LongSupplier {
    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet == null) {
            return null;
        }
        if (i == 223100) {
            if (!com.byazt.th.k.st(z.k)) {
                pluginValueSet = com.byazt.n.st.st((SparseArray<Object>) pluginValueSet.objectValue(-99999979, SparseArray.class)).ix();
            }
            handleComplianceDialog(com.byazt.n.st.st((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).ix().booleanValue(223101));
        } else if (i == 223110) {
            handleMarketFailedComplianceDialog();
        }
        return null;
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }
}
