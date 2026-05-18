package com.byazt.iv;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

@com.byazt.od.st(st = {0, 1, 111, 172})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class j {
    public static final Set<Integer> st = new CopyOnWriteArraySet();
    public static final com.byazt.hd.c ix = new com.byazt.hd.c() { // from class: com.byazt.iv.j.1
        @Override // com.byazt.hd.c
        public boolean st(int i) {
            if (com.byazt.hv.jf.ix().lu()) {
                return j.st.contains(Integer.valueOf(i));
            }
            return true;
        }
    };

    public static com.byazt.lc.st st(com.byazt.tmb.zw zwVar) {
        if (zwVar == null) {
            return null;
        }
        com.byazt.lc.st stVar = new com.byazt.lc.st();
        stVar.st(zwVar.dm());
        stVar.st(zwVar.oe());
        stVar.ix(zwVar.yj());
        return stVar;
    }

    public static void ix(int i) {
        st.remove(Integer.valueOf(i));
        ix.ix(i);
    }

    public static void st() {
        if (com.byazt.hv.jf.ix().lu()) {
            com.byazt.hd.x.st(ix);
        } else {
            st.clear();
        }
    }

    public static void st(int i) {
        if (com.byazt.hv.jf.ix().lu()) {
            st.add(Integer.valueOf(i));
        }
        ix.l(i);
    }
}
