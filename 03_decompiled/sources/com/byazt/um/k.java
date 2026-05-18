package com.byazt.um;

import com.byazt.mr.dm;
import com.byazt.mr.mi;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 43, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k<T> implements mi {
    public dm eb;
    public int ix;
    public String k;
    public T l;
    public Map<String, String> st;

    public k(int i, T t, String str) {
        this.ix = i;
        this.l = t;
        this.k = str;
    }

    @Override // com.byazt.mr.mi
    public Map<String, String> eb() {
        return this.st;
    }

    @Override // com.byazt.mr.mi
    public int ix() {
        return this.ix;
    }

    @Override // com.byazt.mr.mi
    public String k() {
        return this.k;
    }

    @Override // com.byazt.mr.mi
    public T l() {
        return this.l;
    }

    @Override // com.byazt.mr.mi
    public dm st() {
        return this.eb;
    }

    public void st(dm dmVar) {
        this.eb = dmVar;
    }

    public k(int i, T t, String str, Map<String, String> map) {
        this(i, t, str);
        this.st = map;
    }
}
