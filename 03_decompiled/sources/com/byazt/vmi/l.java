package com.byazt.vmi;

import android.content.Context;
import com.baidu.mobads.sdk.internal.bn;
import com.byazt.hd.ax;
import com.byazt.ul.st;
import com.byazt.vmi.ix;
import com.byazt.ys.dw;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1186, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static final AtomicLong ix = new AtomicLong(0);
    public static volatile boolean st = false;

    public static boolean ix() {
        return st;
    }

    public static void l() {
        com.byazt.go.st.l("csj_mediation");
    }

    public static void st() {
        st = true;
    }

    public static void ix(Context context) {
        try {
            List<ix.st> ix2 = ix.st().ix();
            if (ix2 != null) {
                for (ix.st stVar : ix2) {
                    if (stVar != null) {
                        st(context, stVar.st(), stVar.ix());
                    }
                }
            }
            ix.st().l();
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    public static void st(Context context) {
        int ab = com.byazt.cm.ix.ix().ab();
        com.byazt.go.st.st(new st.C0288st().st(new lg()).ix(com.byazt.cu.st.st(ab, ab, bn.e)).ix(com.byazt.cm.st.v().t()).st(new m()).st(v.st).st("csj_mediation").st(context).st());
        com.byazt.go.st.st("csj_mediation", true);
    }

    public static void st(Context context, k kVar, Map<String, Object> map) {
        if (com.byazt.cm.ix.ix().f()) {
            Context context2 = context == null ? com.byazt.cm.ix.getContext() : context;
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                try {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                } catch (JSONException unused) {
                }
            }
            jSONObject.put("eventIndex", ix.getAndIncrement());
            jSONObject.put("is_main_process", dw.st(context));
            jSONObject.put("is_cypher_v4", com.byazt.cm.ix.st().st());
            if (com.byazt.cm.st.v().lg()) {
                jSONObject.put("e2e_test_flag", "1");
            }
            if (kVar != null) {
                kVar.st(a.v, UUID.randomUUID().toString());
            }
            if (!st) {
                ix.st().st(kVar, jSONObject);
            } else {
                st(context2, kVar, st.st(kVar, jSONObject));
            }
        }
    }

    private static void st(Context context, k kVar, JSONObject jSONObject) {
        if (com.byazt.go.st.st("csj_mediation")) {
            st(context);
        }
        mi st2 = mi.st(context, kVar, jSONObject);
        com.byazt.ct.l.st(st2, true);
        com.byazt.st.st stVar = new com.byazt.st.st(st2.st, st2);
        stVar.st((byte) 3);
        stVar.ix((byte) 2);
        com.byazt.go.st.st(stVar, "csj_mediation");
    }
}
