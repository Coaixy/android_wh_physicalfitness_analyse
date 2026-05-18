package com.byazt.hi;

import com.byazt.uj.ax;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 142, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final class st {
    public static final Map<Integer, WeakReference<ax>> st = new HashMap();

    public static void st(Integer num, ax axVar) {
        st.put(num, new WeakReference<>(axVar));
    }

    public static ax st(Integer num) {
        WeakReference<ax> weakReference = st.get(num);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}
