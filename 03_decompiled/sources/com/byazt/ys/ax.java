package com.byazt.ys;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.hihonor.adsdk.base.g.j.e.a;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 999, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ax {
    private static String ix(com.byazt.wf.ix ixVar) {
        if (ixVar == null) {
            return null;
        }
        switch (ixVar.f()) {
        }
        return null;
    }

    public static com.byazt.rc.l st(com.byazt.wf.ix ixVar, com.byazt.esl.l lVar, boolean z) {
        if (lVar == null || ixVar == null) {
            return null;
        }
        com.byazt.rc.l lVar2 = new com.byazt.rc.l();
        lVar2.st(lVar.tf());
        lVar2.dm(lVar.px());
        lVar2.lg(lVar.au());
        lVar2.m(lVar.oy());
        lVar2.sl(lVar.a());
        if (z) {
            if (st() || !(lVar.co() || lVar.wd() || lVar.hu())) {
                lVar2.v(lVar.yi());
            } else {
                lVar2.v("-3");
            }
        } else if (ix() || !lVar.co()) {
            lVar2.v(lVar.zh());
        } else {
            lVar2.v("-3");
        }
        lVar2.ax(lVar.fq());
        lVar2.ix(lVar.od());
        lVar2.t(lVar.b());
        lVar2.st(ix(ixVar));
        lVar2.ix(st(lVar));
        lVar2.mi(ixVar.g());
        lVar2.re(st(ixVar));
        StringBuilder sb = new StringBuilder();
        sb.append(ixVar.jz());
        lVar2.l(sb.toString());
        com.byazt.mjm.re g = com.byazt.cm.st.v().g();
        lVar2.k(g != null ? g.l() : null);
        lVar2.eb(g != null ? g.k() : null);
        Map<String, Object> y = ixVar.y();
        if (y != null && !y.isEmpty()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, Object> entry : y.entrySet()) {
                Object value = entry.getValue();
                hashMap.put(entry.getKey(), value == null ? null : value.toString());
            }
            lVar2.st(hashMap);
        }
        return lVar2;
    }

    private static boolean ix() {
        return com.byazt.cm.ix.ix().z();
    }

    private static String st(com.byazt.wf.ix ixVar) {
        com.byazt.np.ix st;
        if (ixVar == null || com.byazt.jyd.ix.st().dm() != 1 || (st = com.byazt.jyd.k.st().st(ixVar.q(), ixVar.f(), 102)) == null || st.ix() == 1) {
            return null;
        }
        String oj = ixVar.oj();
        if (TextUtils.isEmpty(oj)) {
            return null;
        }
        try {
            return new JSONObject(oj).optString("experiment_detail_id");
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    private static String st(com.byazt.esl.l lVar) {
        if (lVar == null) {
            return null;
        }
        switch (lVar.tp()) {
            case 1:
            case 8:
                break;
            case 2:
            case 7:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            default:
                int h = lVar.h();
                if (h != 1) {
                    if (h != 5) {
                        if (h != 7) {
                        }
                    }
                }
                break;
        }
        return null;
    }

    private static boolean st() {
        return com.byazt.cm.ix.ix().gi();
    }

    public static boolean st(List<com.byazt.esl.l> list, List<com.byazt.esl.l> list2, List<com.byazt.esl.l> list3, com.byazt.wf.ix ixVar, boolean z, String str, int i, List<com.byazt.np.m> list4) {
        int ix = com.byazt.cft.ix.ix(str);
        com.byazt.vmi.re.st(list, list2, list3, ixVar, ix);
        if (z || ix != 0) {
            return false;
        }
        if (list.size() > 0) {
            for (com.byazt.esl.l lVar : list) {
                if (lVar != null) {
                    com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.ix(str, lVar.oy()) + "isReady-》广告类型：" + com.byazt.esl.st.st(lVar.tf()) + ",是否已准备好？isReady()：" + lVar.vr(str));
                    if (lVar.vr(str) && !lVar.ja()) {
                        return true;
                    }
                }
            }
        }
        if (list3 != null && list3.size() > 0) {
            for (com.byazt.esl.l lVar2 : list3) {
                if (lVar2 != null) {
                    com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.ix(str, lVar2.oy()) + "isReady-》广告类型：" + com.byazt.esl.st.st(lVar2.tf()) + ",是否已准备好？isReady()：" + lVar2.vr(str));
                    if (lVar2.vr(str) && !lVar2.ja()) {
                        return true;
                    }
                }
            }
        }
        if (list2 != null && list2.size() > 0) {
            for (com.byazt.esl.l lVar3 : list2) {
                if (lVar3 != null) {
                    com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.ix(str, lVar3.oy()) + "isReady--->biding-->广告类型：" + com.byazt.esl.st.st(lVar3.tf()) + ",是否已准备好？isReady()：" + lVar3.vr(str));
                    if (lVar3.vr(str) && !lVar3.ja()) {
                        return true;
                    }
                }
            }
        }
        if (list4 != null && list4.size() > 0) {
            for (com.byazt.np.m mVar : list4) {
                String f = mVar.f();
                if (mVar.g() && com.byazt.jkx.st.st().k(str, f, i) && com.byazt.jkx.st.st().st(f, ixVar, false) == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean st(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        Object obj = map.get("show_adn_load_error_detail");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    public static com.byazt.rc.st st(com.byazt.wf.ix ixVar, com.byazt.rc.st stVar, List<com.byazt.rc.ix> list) {
        if (stVar == null || ixVar == null || list == null || list.size() == 0 || !st(ixVar.y())) {
            return stVar;
        }
        JSONArray jSONArray = new JSONArray();
        for (com.byazt.rc.ix ixVar2 : list) {
            if (ixVar2 != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(MediationConstant.EXTRA_ADN_NAME, TextUtils.isEmpty(ixVar2.l()) ? ixVar2.k() : ixVar2.l());
                    jSONObject.put("mediation_rit", ixVar2.ix());
                    jSONObject.put(a.hnadsc, ixVar2.st());
                    jSONObject.put("error_code", ixVar2.eb());
                    jSONObject.put(a.hnadst, ixVar2.re());
                    jSONArray.put(jSONObject);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        stVar.ix = jSONArray.toString();
        return stVar;
    }
}
