package com.byazt.vy;

import android.util.SparseArray;
import com.byazt.hv.z;
import com.byazt.qjk.DownloadController;
import com.byazt.qjk.DownloadEventConfig;
import com.byazt.qjk.DownloadModel;
import com.byazt.suh.OnItemClickListener;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;
import java.util.function.LongSupplier;

@com.byazt.od.st(st = {0, 1, 778, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class eb extends com.byazt.ls.k implements OnItemClickListener, LongSupplier {
    private void onItemClick(Function<SparseArray<Object>, Object> function, Function<SparseArray<Object>, Object> function2, Function<SparseArray<Object>, Object> function3) {
        onItemClick();
    }

    @Override // com.byazt.ls.k
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet == null) {
            return null;
        }
        if (!com.byazt.th.k.st(z.k)) {
            pluginValueSet = com.byazt.n.st.st((SparseArray<Object>) pluginValueSet.objectValue(-99999979, SparseArray.class)).ix();
        }
        if (i == 223200 && pluginValueSet != null) {
            PluginValueSet ix = com.byazt.n.st.st((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).ix();
            onItemClick((Function<SparseArray<Object>, Object>) ix.objectValue(223201, Function.class), (Function<SparseArray<Object>, Object>) ix.objectValue(223202, Function.class), (Function<SparseArray<Object>, Object>) ix.objectValue(223203, Function.class));
        }
        return null;
    }

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public abstract void onItemClick();

    @Override // com.byazt.suh.OnItemClickListener
    public void onItemClick(DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        onItemClick();
    }
}
