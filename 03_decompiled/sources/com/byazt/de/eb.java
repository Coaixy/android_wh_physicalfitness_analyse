package com.byazt.de;

import android.util.SparseArray;
import com.byazt.hv.z;
import com.byazt.mjm.m;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 162, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {

    @com.byazt.od.st(st = {0, 1, 162, 163})
    public static class st extends mi {
        public st(com.byazt.ek.ix ixVar) {
            super(ixVar);
        }

        @Override // com.byazt.de.mi
        public boolean ix() {
            int ds = com.byazt.cm.ix.ix().ds();
            if (ds > 0) {
                return false;
            }
            if (ds < 0) {
                return true;
            }
            return super.ix();
        }

        @Override // com.byazt.de.mi
        public boolean st() {
            int au = com.byazt.cm.ix.ix().au();
            if (au > 0) {
                return true;
            }
            if (au < 0) {
                return false;
            }
            return super.st();
        }
    }

    public static JSONObject ix() {
        try {
            JSONObject jSONObject = new JSONObject();
            Map<String, com.byazt.sa.k> ix = ix.st().ix();
            if (ix != null && ix.size() > 0) {
                for (Map.Entry<String, com.byazt.sa.k> entry : ix.entrySet()) {
                    String key = entry.getKey();
                    com.byazt.sa.k value = entry.getValue();
                    long eb = value.eb();
                    int re = value.re();
                    if (eb != 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("status", re);
                        jSONObject2.put("duration", eb);
                        jSONObject.put(key, jSONObject2);
                        value.mi();
                    }
                }
            }
            if (com.byazt.ra.re.re > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("status", 1);
                jSONObject3.put("duration", com.byazt.ra.re.re);
                jSONObject3.put("plugin", z.ix() ? 1 : 0);
                jSONObject.put(MediationConstant.ADN_PANGLE, jSONObject3);
                com.byazt.ra.re.re = 0L;
            }
            if (com.byazt.ra.re.mi > 0) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("status", 1);
                jSONObject4.put("duration", com.byazt.ra.re.mi);
                jSONObject4.put("plugin", z.ix() ? 1 : 0);
                jSONObject.put("fusion", jSONObject4);
                com.byazt.ra.re.mi = 0L;
            }
            if (com.byazt.de.st.k() != null && com.byazt.de.st.k().st() != null && com.byazt.de.st.k().st().size() > 0) {
                for (Map.Entry<String, com.byazt.bx.st> entry2 : com.byazt.de.st.k().st().entrySet()) {
                    String key2 = entry2.getKey();
                    com.byazt.bx.st value2 = entry2.getValue();
                    long eb2 = value2.eb();
                    int re2 = value2.re();
                    if (eb2 != 0) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("status", re2);
                        jSONObject5.put("duration", eb2);
                        jSONObject.put(key2, jSONObject5);
                        value2.mi();
                    }
                }
            }
            if (jSONObject.length() == 0) {
                return null;
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void st(com.byazt.kz.k kVar) {
        com.byazt.cy.st stVar = new com.byazt.cy.st(com.byazt.cm.st.v().y().sparseArray());
        kVar.st(8475, com.byazt.th.k.st(st(stVar.v())));
        kVar.st(8457, com.byazt.th.k.st(st(stVar.ek())));
        kVar.st(1, Boolean.valueOf(com.byazt.jyd.ix.st().mi()));
    }

    public static void st(com.byazt.kz.k kVar, com.byazt.kz.k kVar2) {
        kVar.st(8424, com.byazt.th.k.st(kVar2.ix()));
    }

    public static SparseArray<Object> st(com.byazt.ek.st stVar) {
        if (stVar == null) {
            return null;
        }
        com.byazt.kz.k st2 = com.byazt.kz.k.st();
        st2.st(8458, Boolean.valueOf(stVar.eb()));
        st2.st(8459, stVar.v());
        st2.st(8460, stVar.st());
        st2.st(8461, Boolean.valueOf(stVar.ix()));
        st2.st(8310, new dm(stVar.l()));
        st2.st(8462, stVar.k());
        st2.st(8463, stVar.re());
        st2.st(8464, stVar.mi());
        st2.st(8465, Boolean.valueOf(stVar.dm()));
        st2.st(8466, Boolean.valueOf(stVar.lg()));
        st2.st(8467, Boolean.valueOf(stVar.m()));
        return st2.ix();
    }

    public static SparseArray<Object> st(com.byazt.cy.k kVar) {
        com.byazt.kz.k st2 = com.byazt.kz.k.st();
        if (kVar != null) {
            st2.st(8311, new st(kVar.e()));
            st2.st(8023, Boolean.valueOf(kVar.l()));
            st2.st(8024, Boolean.valueOf(kVar.st()));
            st2.st(8025, Boolean.valueOf(kVar.eb()));
            st2.st(8026, Boolean.valueOf(kVar.ix()));
            st2.st(8480, Boolean.valueOf(kVar.k()));
            st2.st(8479, Boolean.valueOf(kVar.re()));
            st2.st(8312, kVar.lg() != null ? new re(kVar.lg()) : null);
            st2.st(8483, kVar.lg());
            st2.st(8484, kVar.m());
            st2.st(8485, kVar.ax());
            st2.st(8486, kVar.sl());
            st2.st(8487, kVar.v());
            st2.st(8554, kVar.ek());
            st2.st(8549, Boolean.valueOf(kVar.mi()));
        } else {
            st2.st(8311, new st(null));
            Boolean bool = Boolean.TRUE;
            st2.st(8023, bool);
            st2.st(8024, bool);
            st2.st(8025, bool);
            st2.st(8026, bool);
            st2.st(8480, bool);
            st2.st(8479, bool);
            st2.st(8312, new re(null));
            st2.st(8483, null);
            st2.st(8484, "");
            st2.st(8485, "");
            st2.st(8486, "");
            st2.st(8487, "");
            st2.st(8549, bool);
        }
        return st2.ix();
    }

    public static void st() {
        m.st(new com.byazt.cy.st(com.byazt.cm.st.v().y().sparseArray()).v());
    }
}
