package com.byazt.zx;

import com.byazt.hv.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1042, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l implements Function<Object, Object> {
    public int l = z.ix;
    public static List<Function> st = new ArrayList();
    public static final st ix = new st();

    public static <T> T st(String str) {
        T t = (T) ix.st(str);
        if (t == null && st.size() > 0) {
            Iterator<Function> it = st.iterator();
            while (it.hasNext()) {
                Object apply = it.next().apply(str);
                if (apply != null) {
                    return (T) ix.st(str, apply);
                }
            }
        }
        return t;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (obj == null) {
            return Collections.unmodifiableMap(ix.st());
        }
        if (obj instanceof Function) {
            st((Function) obj);
            return null;
        }
        if (obj instanceof String) {
            return ix.st(String.valueOf(obj));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(this.l);
        }
        return null;
    }

    private void st(Function function) {
        st.add(function);
        Object apply = function.apply(null);
        if (apply instanceof Map) {
            Object apply2 = function.apply(0);
            int intValue = apply2 instanceof Integer ? ((Integer) apply2).intValue() : 0;
            for (Map.Entry entry : ((Map) apply).entrySet()) {
                ix.st((String) entry.getKey(), entry.getValue(), intValue);
            }
        }
    }
}
