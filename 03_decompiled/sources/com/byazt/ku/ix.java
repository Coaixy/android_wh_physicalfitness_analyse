package com.byazt.ku;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

@com.byazt.od.st(st = {0, 1, 158, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public Map<l, List<st>> st = new HashMap();
    public Map<String, String> ix = new HashMap();
    public final List<Object> l = new CopyOnWriteArrayList();
    public final List<Object> k = new CopyOnWriteArrayList();
    public final List<Object> eb = new CopyOnWriteArrayList();
    public final List<Object> re = new CopyOnWriteArrayList();
    public re mi = null;

    @NonNull
    public List<Object> ix() {
        return this.k;
    }

    @Nullable
    public re k() {
        return this.mi;
    }

    @NonNull
    public List<Object> l() {
        return this.re;
    }

    @Nullable
    public List<st> st(l lVar) {
        return this.st.get(lVar);
    }

    public void st(Map<? extends String, ? extends String> map) {
        this.ix.putAll(map);
    }

    public Map<String, String> st() {
        return this.ix;
    }

    public void st(re reVar) {
        this.mi = reVar;
    }
}
