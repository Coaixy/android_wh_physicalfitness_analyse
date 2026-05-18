package com.byazt.hv;

import android.util.SparseArray;
import com.byazt.hv.c;
import com.byazt.tmb.id;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface x<T> {

    public interface eb {
        void st(int i, String str);

        void st(c.k kVar);
    }

    public interface ix {
        void st(int i, String str, com.byazt.tmb.ix ixVar);

        void st(com.byazt.tmb.st stVar, com.byazt.tmb.ix ixVar);
    }

    public interface k {
        void st(int i, String str);

        void st(c.l lVar);
    }

    public interface l<T> {
        void st(int i, String str);

        void st(T t);
    }

    public interface st {
        void st(boolean z, long j, long j2);
    }

    void ix(com.byazt.cy.ix ixVar, rt rtVar, int i, ix ixVar2);

    void l(com.byazt.cy.ix ixVar, rt rtVar, int i, ix ixVar2);

    com.byazt.oq.st st(int i);

    com.byazt.tmb.k st(zw zwVar, String str);

    String st(com.byazt.cy.ix ixVar);

    String st(com.byazt.cy.ix ixVar, boolean z, int i);

    void st(com.byazt.cy.ix ixVar, rt rtVar, int i, ix ixVar2);

    void st(com.byazt.su.ix ixVar, List<com.byazt.uj.re> list);

    void st(id idVar, String str, String str2, l lVar, int i, long j);

    void st(String str);

    void st(String str, String str2, st stVar);

    void st(Map<String, Object> map, Function<SparseArray<Object>, Object> function);

    void st(Function<SparseArray<Object>, Object> function);

    void st(JSONObject jSONObject, com.byazt.ak.ix ixVar);

    void st(JSONObject jSONObject, eb ebVar);

    void st(JSONObject jSONObject, k kVar);

    void st(JSONObject jSONObject, l<com.byazt.kf.ix> lVar);
}
