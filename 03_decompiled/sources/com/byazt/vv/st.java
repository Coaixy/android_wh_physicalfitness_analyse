package com.byazt.vv;

import java.util.List;

@com.byazt.od.st(st = {0, 1, 1274, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public abstract List<com.byazt.ul.ix> ix(int i, com.byazt.ul.ix ixVar, boolean z, List<String> list, String str);

    public abstract boolean ix(int i, String str, com.byazt.ul.ix ixVar);

    public List<com.byazt.ul.ix> st(int i, com.byazt.ul.ix ixVar, boolean z, List<String> list, String str) {
        if (com.byazt.bw.st.st(i)) {
            return ix(i, ixVar, z, list, str);
        }
        if (st(ixVar)) {
            return ix(i, ixVar, z, list, str);
        }
        return null;
    }

    public abstract boolean st(com.byazt.ul.ix ixVar);

    public abstract boolean st(String str);

    public boolean st(int i, String str, com.byazt.ul.ix ixVar) {
        if (com.byazt.bw.st.st(i)) {
            return st(str);
        }
        if (st(ixVar)) {
            return ix(i, str, ixVar);
        }
        return false;
    }
}
