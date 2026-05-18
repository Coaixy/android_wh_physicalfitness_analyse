package com.byazt.uj;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 471, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l implements Function<SparseArray<Object>, Object> {
    public PluginValueSet st;

    private PluginValueSet v() {
        com.byazt.n.st st = com.byazt.n.st.st();
        st.st(250001, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.uj.l.1
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return l.this.st();
            }
        }));
        st.st(250002, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.uj.l.2
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return l.this.ix();
            }
        }));
        st.st(250003, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.uj.l.3
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return l.this.l();
            }
        }));
        st.st(250004, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.uj.l.4
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return l.this.k();
            }
        }));
        st.st(250006, com.byazt.th.k.st((Supplier) new Supplier<Map<String, String>>() { // from class: com.byazt.uj.l.5
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public Map<String, String> get() {
                return l.this.eb();
            }
        }));
        st.st(250005, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.uj.l.6
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return l.this.re();
            }
        }));
        st.st(250007, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.uj.l.7
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return l.this.mi();
            }
        }));
        st.st(250008, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.uj.l.8
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return l.this.lg();
            }
        }));
        st.st(250009, com.byazt.th.k.st((Supplier) new Supplier<String>() { // from class: com.byazt.uj.l.9
            @Override // java.util.function.Supplier
            /* renamed from: st, reason: merged with bridge method [inline-methods] */
            public String get() {
                return l.this.dm();
            }
        }));
        return st.ix();
    }

    public abstract String dm();

    public abstract Map<String, String> eb();

    public abstract String ix();

    public abstract String k();

    public abstract String l();

    public abstract String lg();

    public PluginValueSet m() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet v = v();
        this.st = v;
        return v;
    }

    public abstract String mi();

    public abstract String re();

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        int intValue = ix.intValue(-99999987);
        ix.objectValue(-99999985, Class.class);
        if (intValue != -99999986) {
            return null;
        }
        return m().sparseArray();
    }

    public abstract String st();
}
