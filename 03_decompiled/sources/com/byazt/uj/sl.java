package com.byazt.uj;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 471, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class sl implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet mi() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(230002, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.sl.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(sl.this.st());
            }
        }));
        st.st(230001, com.byazt.th.k.st((Supplier) new Supplier<Integer>() { // from class: com.byazt.uj.sl.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(sl.this.ix());
            }
        }));
        st.st(230003, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.uj.sl.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return sl.this.l();
            }
        }));
        st.st(230004, com.byazt.th.k.st((Supplier) new Supplier<Double>() { // from class: com.byazt.uj.sl.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Double get() {
                return Double.valueOf(sl.this.k());
            }
        }));
        st.st(230005, com.byazt.th.k.st((Supplier) new Supplier<Boolean>() { // from class: com.byazt.uj.sl.5
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(sl.this.eb());
            }
        }));
        return st.ix();
    }

    public abstract boolean eb();

    public abstract int ix();

    public abstract double k();

    public abstract String l();

    public PluginValueSet re() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet mi = mi();
        this.st = mi;
        return mi;
    }

    public abstract int st();

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray != null && com.byazt.n.st.st(sparseArray).ix().intValue(-99999987) == -99999986) {
            return re().sparseArray();
        }
        return null;
    }
}
