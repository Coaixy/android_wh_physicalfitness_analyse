package com.byazt.az;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.np.m;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1370, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static final Map<String, com.byazt.np.ix> st = new ConcurrentHashMap();

    public static void st(int i, String str, int i2, double d) {
        com.byazt.np.ix st2;
        com.byazt.np.k eb;
        if (com.byazt.cm.ix.ix().an() && (st2 = com.byazt.cm.ix.ix().st(str, i2, 101)) != null) {
            if (st2.dm() == 1 && i == 1) {
                eb.k().st(i2, d);
                return;
            }
            if (st2.dm() != 2 || (eb = com.byazt.cm.ix.ix().eb(str)) == null) {
                return;
            }
            if (i == 2 && eb.l() == 2) {
                ix.k().st(str, 2, d);
            } else {
                if (i != 1 || eb.l() == 2) {
                    return;
                }
                ix.k().st(str, eb.l(), d);
            }
        }
    }

    public static void st(com.byazt.np.ix ixVar, double d, String str, int i) {
        if (!com.byazt.cm.ix.ix().an() || ixVar == null) {
            return;
        }
        if (ixVar.dm() == 2) {
            st(2, str, i, d);
        } else if (ixVar.dm() == 3 || ixVar.dm() == 4) {
            ix.k().st(ixVar.ut(), "_last_load_cpm_", ixVar.y(), d);
        }
    }

    public static void st(String str, String str2, int i, JSONObject jSONObject) {
        com.byazt.np.ix st2;
        if (com.byazt.cm.ix.ix().an() && (st2 = com.byazt.jyd.k.st().st(str, i, 101)) != null) {
            if ("mediation_request".equals(str2)) {
                if (st2.dm() == 1) {
                    eb.k().st(String.valueOf(i), jSONObject, st2.mi());
                    return;
                } else {
                    if (st2.dm() == 2) {
                        ix.k().st(String.valueOf(i), jSONObject, st2.mi());
                        return;
                    }
                    return;
                }
            }
            if (st2.dm() != 2 || "sdk_init".equals(str2) || "sdk_init_end".equals(str2) || "get_config_start".equals(str2) || "get_config_final".equals(str2)) {
                return;
            }
            ix.k().l(String.valueOf(i), jSONObject, st2.mi());
        }
    }

    public static com.byazt.np.ix st(com.byazt.np.ix ixVar, int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (ixVar != null && com.byazt.cm.ix.ix().an()) {
            if (i == 101) {
                return st.get(ixVar.ut());
            }
            if (i == 100 && (ixVar.dm() == 2 || ixVar.dm() == 3 || ixVar.dm() == 4)) {
                List<m> st2 = l.st(ixVar, ixVar.ut());
                Object obj = ixVar.mi().get("rule_in_use");
                int intValue = obj != null ? ((Integer) obj).intValue() : -1;
                ixVar.mi().put("cost_time", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                if (st2 == null || intValue == 0) {
                    return ixVar;
                }
                com.byazt.np.ix clone = ixVar.clone();
                if (clone.t()) {
                    clone.ix(st2);
                } else {
                    clone.st(st2);
                }
                Object obj2 = clone.mi().get("max_ecpm");
                Object obj3 = clone.mi().get("min_ecpm");
                if (obj2 != null) {
                    clone.k(((Double) obj2).doubleValue());
                }
                if (obj3 != null) {
                    clone.eb(((Double) obj3).doubleValue());
                }
                st.put(ixVar.ut(), clone);
                clone.mi().put("cost_time", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                return clone;
            }
        }
        return null;
    }

    public static int st(String str, int i, Map<String, Object> map) {
        com.byazt.np.k eb;
        int i2;
        if (!TextUtils.isEmpty(str) && i == 1 && (eb = com.byazt.cm.ix.ix().eb(str)) != null) {
            int l = eb.l();
            String k = eb.k();
            if (l > 0 && !TextUtils.isEmpty(k)) {
                double st2 = ix.k().st(3, str, l);
                List<com.byazt.np.l> re = com.byazt.cm.ix.ix().re(String.valueOf(i));
                if (re != null && re.size() > 0) {
                    for (com.byazt.np.l lVar : re) {
                        if (st2 > lVar.re() && st2 <= lVar.eb()) {
                            i2 = eb.st(String.valueOf(lVar.l()));
                            map.put("refresh_time", Integer.valueOf(i2));
                            break;
                        }
                    }
                }
                i2 = 0;
                if (i2 >= 10000 && i2 <= 180000) {
                    return i2;
                }
            }
        }
        return 0;
    }

    public static void st(int i, String str, JSONObject jSONObject) {
        com.byazt.np.k eb;
        if (com.byazt.cm.ix.ix().an() && i == 2 && (eb = com.byazt.cm.ix.ix().eb(str)) != null) {
            try {
                jSONObject.putOpt("dynamic_rule_id", eb.k());
            } catch (JSONException e) {
                ax.st(e);
            }
        }
    }

    public static void st(List<com.byazt.esl.l> list, com.byazt.np.ix ixVar) {
        Object obj;
        if (!com.byazt.cm.ix.ix().an() || list == null || ixVar == null) {
            return;
        }
        for (com.byazt.esl.l lVar : list) {
            if (lVar != null) {
                if (ixVar.dm() == 1) {
                    lVar.z().put(MediationConstant.KEY_GM_USB, eb.l(ixVar.by()));
                } else if (ixVar.dm() == 2 && (obj = ixVar.mi().get("user_label_value")) != null) {
                    lVar.z().put(MediationConstant.KEY_GM_USB, ((com.byazt.np.l) obj).st());
                }
            }
        }
    }

    public static void st(boolean z, com.byazt.vmi.k kVar, JSONObject jSONObject, Map<String, Object> map) {
        if (kVar == null || !com.byazt.cm.ix.ix().an()) {
            return;
        }
        eb.k().st(z, kVar, jSONObject, map);
    }

    public static void st(int i, List<m> list, Map<String, Object> map) {
        if (list == null || list.size() == 0) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (m mVar : list) {
            if (mVar != null && mVar.q() == 0) {
                jSONArray.put(mVar.f());
            }
        }
        if (map != null) {
            map.put("rit_ids", jSONArray);
        }
    }
}
