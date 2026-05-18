package com.byazt.ff;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1835, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st<E> extends SparseArray<E> {
    public final PluginValueSet ix;
    public final ValueSet st;

    public st(ValueSet valueSet) {
        this.st = valueSet == null ? com.byazt.n.l.st : valueSet;
        this.ix = com.byazt.n.st.st;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [E, java.util.ArrayList, java.util.List] */
    private E st(int i) {
        List list = (E) this.st.objectValue(i, Object.class);
        if (list == null) {
            list = (E) this.ix.objectValue(i, Object.class);
        }
        if (list != null) {
            if (i == 9) {
                if (list == Bridge.class) {
                    return Function.class;
                }
                if (list == ValueSet.class) {
                    return SparseArray.class;
                }
            } else {
                if (list instanceof Bridge) {
                    return (E) new l((Bridge) list);
                }
                if (list instanceof ValueSet) {
                    return (E) new st((ValueSet) list);
                }
                if (list instanceof EventListener) {
                    return (E) new k((EventListener) list);
                }
                if (list instanceof Result) {
                    return (E) com.byazt.gzg.st.st((Result) list);
                }
                if (list instanceof List) {
                    List list2 = list;
                    if (!list2.isEmpty() && (list2.get(0) instanceof Bridge)) {
                        ?? r0 = (E) new ArrayList();
                        Iterator<E> it = list2.iterator();
                        while (it.hasNext()) {
                            r0.add(new l((Bridge) it.next()));
                        }
                        return r0;
                    }
                } else if (list instanceof Map) {
                    return (E) com.byazt.gzg.st.k(list);
                }
            }
        }
        return (E) list;
    }

    @Override // android.util.SparseArray
    public boolean contains(int i) {
        return super.contains(i) || this.st.containsKey(i) || this.ix.containsKey(i);
    }

    @Override // android.util.SparseArray
    public E get(int i, E e) {
        E e2 = (E) super.get(i, null);
        if (e2 != null) {
            return e2;
        }
        E st = st(i);
        return st != null ? st : e;
    }

    public st(PluginValueSet pluginValueSet) {
        this.ix = pluginValueSet == null ? com.byazt.n.st.st : pluginValueSet;
        this.st = com.byazt.n.l.st;
    }
}
