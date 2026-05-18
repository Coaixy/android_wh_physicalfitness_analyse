package com.byazt.kl;

import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1300, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public static com.byazt.hv.l ix;
    public static PluginValueSet l;
    public static final AtomicInteger st = new AtomicInteger(com.byazt.nt.ix.ix(jf.getContext(), "sync_switch", 0).getInt("status", 1));

    public static boolean st() {
        return st.get() == 1;
    }

    public static void st(int i) {
        com.byazt.hv.l lVar;
        if (i == 1 || i == 2) {
            com.byazt.nt.ix.ix(jf.getContext(), "sync_switch", 0).edit().putInt("status", i).apply();
            AtomicInteger atomicInteger = st;
            int i2 = atomicInteger.get();
            atomicInteger.set(i);
            if (i2 != 2 || i != 1 || (lVar = ix) == null || lVar.st()) {
                return;
            }
            try {
                ix.st(jf.getContext(), l, new com.byazt.ls.l((Function) l.objectValue(15, Function.class)));
                ix = null;
                l = null;
            } catch (Throwable th) {
                ax.l("SdkSwitch", "init sdk error", th);
            }
        }
    }
}
