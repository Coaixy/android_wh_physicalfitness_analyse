package com.byazt.tmb;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, 167, 11})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class qj {
    public List<uj> st;

    public qj(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        this.st = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            this.st.add(new uj(jSONArray.optJSONObject(i), 4));
        }
    }

    public static boolean ix(zw zwVar) {
        qj gy;
        List<uj> list;
        return (zwVar == null || (gy = zwVar.gy()) == null || (list = gy.st) == null || list.isEmpty()) ? false : true;
    }

    public static boolean k(zw zwVar) {
        return (zwVar == null || zw.ix(zwVar) || com.byazt.hv.jf.ix().fq() || !ix(zwVar) || l(zwVar) == null) ? false : true;
    }

    public static uj l(zw zwVar) {
        List<uj> st;
        if (ix(zwVar) && (st = st(zwVar)) != null && !st.isEmpty()) {
            for (uj ujVar : st) {
                if (ujVar != null && ujVar.sl()) {
                    boolean z = ujVar.k() == 1;
                    if (1 == ujVar.mi() && z) {
                        return ujVar;
                    }
                }
            }
        }
        return null;
    }

    public static List<uj> st(zw zwVar) {
        qj gy;
        if (zwVar == null || (gy = zwVar.gy()) == null) {
            return null;
        }
        return gy.st;
    }
}
