package com.byazt.qa;

import com.byazt.bi.ix;
import com.byazt.bi.l;
import com.byazt.ds.k;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st ix;
    public Map<String, com.byazt.bi.st> st = new HashMap();

    private st() {
    }

    public static st st() {
        if (ix != null) {
            return ix;
        }
        synchronized (st.class) {
            try {
                if (ix != null) {
                    return ix;
                }
                st stVar = new st();
                ix = stVar;
                return stVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void st(String str, com.byazt.bi.st stVar) {
        this.st.put(str, stVar);
    }

    public void st(String str, com.byazt.rd.st stVar, com.byazt.ds.st stVar2) {
        com.byazt.bi.st stVar3 = this.st.get(str);
        if (stVar3 == null || stVar == null) {
            return;
        }
        Map<String, Object> st = stVar.st();
        k eb = stVar.eb();
        if (eb != null) {
            Map<String, Object> st2 = com.byazt.prg.st.st().st(String.valueOf(eb.hashCode()));
            st.putAll(st2);
            st2.clear();
        }
        com.byazt.mm.st st3 = com.byazt.mm.st.st();
        com.byazt.bi.st st4 = st3.st(stVar3);
        HashMap hashMap = new HashMap();
        hashMap.putAll(stVar.ix());
        hashMap.putAll(st);
        st3.st(st4, hashMap);
        if (st4 instanceof l) {
            ((l) st4).st(stVar.ix(), stVar.st(), stVar);
        } else if (st4 instanceof ix) {
            ((ix) st4).st(stVar.ix(), stVar.st(), stVar);
        }
    }
}
