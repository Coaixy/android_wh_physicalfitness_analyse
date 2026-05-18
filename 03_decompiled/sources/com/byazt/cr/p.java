package com.byazt.cr;

import com.byazt.tmb.s;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 180})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class p extends com.byazt.se.eb<JSONObject, JSONObject> {
    public final String ix;
    public final WeakReference<com.byazt.hv.mp> st;

    public p(com.byazt.hv.mp mpVar, String str) {
        this.st = new WeakReference<>(mpVar);
        this.ix = str;
    }

    public static void st(com.byazt.se.iy iyVar, com.byazt.hv.mp mpVar) {
        iyVar.st("interactiveStart", (com.byazt.se.eb<?, ?>) new p(mpVar, "interactiveStart"));
        iyVar.st("interactiveFinish", (com.byazt.se.eb<?, ?>) new p(mpVar, "interactiveFinish"));
        iyVar.st("interactiveEnd", (com.byazt.se.eb<?, ?>) new p(mpVar, "interactiveEnd"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        char c;
        boolean z = true;
        int i = 0;
        JSONObject jSONObject2 = new JSONObject();
        if (this.st.get() != null) {
            com.byazt.hv.mp mpVar = this.st.get();
            com.byazt.tmb.zw dm = mpVar.dm();
            String str = this.ix;
            str.hashCode();
            switch (str.hashCode()) {
                case -1055587680:
                    if (str.equals("interactiveStart")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 803356313:
                    if (str.equals("interactiveEnd")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1254561301:
                    if (str.equals("interactiveFinish")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    mpVar.f();
                    break;
                case 1:
                    mpVar.q();
                    break;
                case 2:
                    try {
                        if (jSONObject.optInt("finish", 1) != 1) {
                            z = false;
                        }
                        int st = st(dm, jSONObject.optInt("reduce_duration", -1));
                        if (z) {
                            mpVar.k(st);
                        } else {
                            i = -1;
                        }
                        jSONObject2.put("code", i);
                        jSONObject2.put("reduce_duration", st);
                        break;
                    } catch (JSONException e) {
                        com.byazt.hd.ax.st(e);
                        break;
                    }
            }
        } else {
            return jSONObject2;
        }
        return jSONObject2;
    }

    public static int st(com.byazt.tmb.zw zwVar, int i) {
        int td = zwVar != null ? zwVar.td() : 0;
        if (i >= 0 && td >= 0) {
            i = Math.min(i, td);
        } else if (i < 0) {
            i = td >= 0 ? td : 0;
        }
        if (s.eb(zwVar)) {
            return 0;
        }
        return i;
    }
}
