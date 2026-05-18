package com.byazt.ad;

import android.util.SparseArray;
import com.byazt.hv.jf;
import com.byazt.hv.y;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 730, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v {
    public static boolean ix() {
        JSONObject eu = jf.ix().eu();
        return eu != null && eu.optInt("pre_drop", 0) == 1;
    }

    public static boolean l() {
        return com.byazt.eb.eb.st().ek() == 1;
    }

    public static boolean st() {
        JSONObject eu = jf.ix().eu();
        return eu != null && eu.optInt("video_cache", 0) == 1;
    }

    public static void st(final Function<SparseArray<Object>, Object> function) {
        l lVar;
        Function<SparseArray<Object>, Object> an = com.byazt.hv.dm.iy().an();
        if (jf.ix().vr()) {
            Object apply = an.apply(com.byazt.kz.k.st().st(6).st(Boolean.class).st(0, "com.byted.csj.ext").ix());
            if (apply != null ? ((Boolean) apply).booleanValue() : false) {
                Object apply2 = an.apply(com.byazt.kz.k.st().st(7).st(Boolean.class).st(0, "com.byted.csj.ext").ix());
                if (((apply2 != null ? ((Boolean) apply2).booleanValue() : false) || y.st().st(an, false)) && (lVar = (l) com.byazt.zx.l.st("pitaya")) != null) {
                    lVar.init(jf.getContext(), new com.byazt.ls.k() { // from class: com.byazt.ad.v.1
                        @Override // com.byazt.ls.k
                        public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
                            if (function == null) {
                                return null;
                            }
                            function.apply(com.byazt.kz.k.st().st(i).st(Void.class).st(-99999979, (SparseArray) pluginValueSet.objectValue(-99999979, SparseArray.class)).ix());
                            return null;
                        }
                    });
                }
            }
        }
    }
}
