package com.byazt.bsy;

import android.text.TextUtils;
import com.byazt.np.m;
import com.huawei.openalliance.ad.constant.br;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1465, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    private static boolean ix(int i) {
        return i == 3 || i == 4 || i == 5 || i == 6 || i == 7 || i == 8 || i == 9;
    }

    public static void l(String str, String str2, String str3) {
        if (com.byazt.cm.ix.ix().rt() != null) {
            com.byazt.im.l.st().insert(str, str2, str3, "fill");
        }
    }

    private static boolean st(int i) {
        return i == 0 || i == 1 || i == 2;
    }

    public static void ix(String str, String str2, String str3) {
        if (com.byazt.cm.ix.ix().rt() != null) {
            com.byazt.im.l.st().insert(str, str2, str3, "send");
        }
    }

    public static void st(String str, String str2, String str3) {
        if (com.byazt.cm.ix.ix().rt() != null) {
            com.byazt.im.l.st().insert(str, str2, str3, br.b.V);
        }
    }

    public static void st(String str, int i) {
        if (com.byazt.cm.ix.ix().rt() == null || TextUtils.isEmpty(str)) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - (i * 3600000);
        com.byazt.orw.ix.ix("TMe", "---预缓存优化删除存储的过期数据 primeRit = " + str + " startTime = " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(currentTimeMillis)));
        com.byazt.im.l.st().st(str, currentTimeMillis);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.byazt.np.ix st(com.byazt.wf.ix r29, com.byazt.np.ix r30) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bsy.l.st(com.byazt.wf.ix, com.byazt.np.ix):com.byazt.np.ix");
    }

    private static int st(com.byazt.np.ix ixVar, ix ixVar2, int i) {
        if (!com.byazt.cm.ix.ix().zw()) {
            return 0;
        }
        if (ixVar2 == null || ixVar2.eb() == null) {
            return 1;
        }
        if (!ixVar2.st(i)) {
            return 2;
        }
        if (ixVar2.ix() == 0) {
            return 3;
        }
        if (ixVar2.st() == 0) {
            return 4;
        }
        if (!ixVar2.mi()) {
            return 5;
        }
        if (ixVar == null || !ixVar2.st(ixVar.ut())) {
            return 6;
        }
        if (ixVar.ja() == 0) {
            return 7;
        }
        if (st(ixVar, ixVar2)) {
            return st(ixVar) ? 9 : 200;
        }
        return 8;
    }

    private static boolean st(com.byazt.np.ix ixVar, ix ixVar2) {
        if (ixVar == null || ixVar.oj() == null || ixVar2 == null) {
            return false;
        }
        for (m mVar : ixVar.oj()) {
            double st = ixVar2.st(mVar.iy(), ixVar.ut());
            double ix = ixVar2.ix(mVar.iy(), ixVar.ut());
            if (st != 0.0d || ix != 0.0d) {
                return true;
            }
        }
        return false;
    }

    private static boolean st(com.byazt.np.ix ixVar) {
        if (ixVar == null) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        List<com.byazt.im.ix> query = com.byazt.im.l.st().query("", ixVar.ut(), currentTimeMillis - (ixVar.ja() * 3600000), currentTimeMillis);
        return query == null || query.isEmpty();
    }

    private static void st(com.byazt.wf.ix ixVar, com.byazt.np.ix ixVar2, ix ixVar3, int i, Set<String> set, Map<String, st> map) {
        if (ixVar.lg() != null) {
            com.byazt.orw.ix.ix("TMe", "预缓存优化存在埋点数据 无需重新存储");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i);
            if (st(i)) {
                ixVar.st(jSONObject);
                return;
            }
            jSONObject.put("perform", st(i, ixVar3, map));
            if (ix(i)) {
                ixVar.st(jSONObject);
                return;
            }
            jSONObject.put("behavior_state", st(ixVar3));
            jSONObject.put("condition", ixVar3.ix());
            if (ixVar2 != null) {
                try {
                    jSONObject.put("behavior_ttl", ixVar2.ja());
                } catch (JSONException unused) {
                }
            }
            if (set != null && set.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("filtered_adn", jSONArray);
            }
            ixVar.st(jSONObject);
        } catch (JSONException unused2) {
        }
    }

    private static JSONArray st(ix ixVar) {
        List<Integer> list;
        JSONArray jSONArray = new JSONArray();
        if (ixVar != null && (list = ixVar.st) != null) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
        }
        return jSONArray;
    }

    private static JSONObject st(int i, ix ixVar, Map<String, st> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rule_id", ixVar.l());
        jSONObject.put("rule_timestamp", ixVar.k());
        if (ix(i)) {
            return jSONObject;
        }
        jSONObject.put("condition", ixVar.st());
        jSONObject.put("rule_inuse", (i == 10 || i == 11) ? 1 : 0);
        if (map != null) {
            try {
                DecimalFormat decimalFormat = new DecimalFormat("#0.000");
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                for (Map.Entry<String, st> entry : map.entrySet()) {
                    st value = entry.getValue();
                    if (value != null) {
                        jSONObject3.put(entry.getKey(), decimalFormat.format(value.ix()));
                        jSONObject4.put(entry.getKey(), decimalFormat.format(value.l()));
                    }
                }
                jSONObject2.put("ssr", jSONObject3);
                jSONObject2.put("srr", jSONObject4);
                jSONObject.put("res", jSONObject2);
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }
}
