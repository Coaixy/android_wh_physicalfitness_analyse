package com.byazt.ngh;

import android.util.SparseArray;
import com.byazt.kz.l;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 746, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.tuv.st {
    public st(Function<SparseArray<Object>, Object> function) {
        PluginValueSet ix;
        if (function == null || (ix = l.ix(function)) == null) {
            return;
        }
        k(ix.stringValue(8505));
        eb(ix.stringValue(8506));
        st(ix.longValue(8507));
        re(ix.stringValue(8508));
        st((Map<String, String>) ix.objectValue(8509, Map.class));
        mi(ix.stringValue(8510));
        dm(ix.stringValue(8511));
        ix((Map<String, Object>) ix.objectValue(8512, Map.class));
        l(ix.stringValue(8551));
        st(ix.stringValue(8559));
    }
}
