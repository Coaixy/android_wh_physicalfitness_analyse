package com.byazt.zr;

import android.content.Context;
import android.util.SparseArray;
import com.byazt.tmb.zw;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface k {
    int b_(zw zwVar);

    JSONObject dm();

    int eb();

    int ix();

    int ix(Context context, zw zwVar, Map<String, Object> map);

    void k();

    void k(zw zwVar);

    long l();

    String mi();

    boolean re();

    int st(Context context, zw zwVar, Map<String, Object> map);

    int st(com.byazt.qyb.ix ixVar, boolean z);

    int st(zw zwVar, l lVar, String str);

    int st(String str);

    void st();

    void st(com.byazt.hmk.k kVar);

    void st(String str, zw zwVar, long j);

    void st(String str, boolean z);

    void st(Function<SparseArray<Object>, Object> function);

    boolean st(zw zwVar);

    boolean st(String str, int i);
}
