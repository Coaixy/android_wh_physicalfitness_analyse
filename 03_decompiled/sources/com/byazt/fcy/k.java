package com.byazt.fcy;

import android.text.TextUtils;
import com.byazt.cy.ix;
import com.byazt.hv.dm;
import com.byazt.ys.wy;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.cdo.oaps.ad.OapsKey;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 211, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static Map<String, List<com.byazt.np.eb>> st = new ConcurrentHashMap();
    public static Map<String, String> ix = new ConcurrentHashMap();

    private static String ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (st.size() == 0) {
            ix();
        }
        for (String str2 : st.keySet()) {
            List<com.byazt.np.eb> list = st.get(str2);
            if (list != null) {
                Iterator<com.byazt.np.eb> it = list.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().st())) {
                        return str2;
                    }
                }
            }
        }
        return null;
    }

    private static String l(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (ix.size() == 0) {
            l();
        }
        return ix.get(str);
    }

    public static PluginValueSet st(String str, ix.st stVar, int i) {
        long j;
        String str2;
        int i2;
        if (TextUtils.isEmpty(str)) {
            return com.byazt.nk.st.st(stVar.st());
        }
        if (com.byazt.dg.st.st().st(str)) {
            return com.byazt.nk.st.st(stVar.st());
        }
        String ix2 = ix(str);
        if (TextUtils.isEmpty(ix2)) {
            long currentTimeMillis = System.currentTimeMillis();
            str2 = l(str);
            j = System.currentTimeMillis() - currentTimeMillis;
            i2 = !TextUtils.isEmpty(str2) ? 2 : 3;
        } else {
            j = 0;
            str2 = ix2;
            i2 = 1;
        }
        com.byazt.vmi.re.st(i, i2, j, str, str2);
        if (TextUtils.isEmpty(str2)) {
            return com.byazt.nk.st.st(stVar.st());
        }
        stVar.k(str2);
        return com.byazt.nk.st.st(stVar.st(), str, i2 == 2);
    }

    private static void l() {
        String ix2 = com.byazt.wp.st.l().ix("mediation_adn_map");
        if (TextUtils.isEmpty(ix2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(ix2);
            Iterator<String> keys = jSONObject.keys();
            if (keys != null) {
                while (keys.hasNext()) {
                    String next = keys.next();
                    String string = jSONObject.getString(next);
                    if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string)) {
                        ix.put(next, string);
                    }
                }
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    private static void ix() {
        String ix2 = com.byazt.wp.st.l().ix("mediation_csj_map");
        if (TextUtils.isEmpty(ix2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(ix2);
            Iterator<String> keys = jSONObject.keys();
            if (keys != null) {
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONArray jSONArray = jSONObject.getJSONArray(next);
                    if (jSONArray.length() > 0) {
                        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject optJSONObject = jSONArray.optJSONObject(i);
                            String optString = optJSONObject.optString("csj_code_id");
                            if (TextUtils.isEmpty(optString)) {
                                optString = optJSONObject.optString("csj_rit_id");
                            }
                            double optDouble = optJSONObject.optDouble(OapsKey.KEY_PRICE);
                            if (optDouble <= 0.0d) {
                                optDouble = optJSONObject.optDouble("ecpm");
                            }
                            copyOnWriteArrayList.add(new com.byazt.np.eb(optString, optDouble, optJSONObject.optInt("load_sort"), optJSONObject.optInt("show_sort")));
                        }
                        st.put(next, copyOnWriteArrayList);
                    }
                }
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean st(String str) {
        return dm.iy().y() && !TextUtils.isEmpty(ix(str));
    }

    public static void st(final JSONObject jSONObject) {
        JSONArray optJSONArray;
        double d;
        if (jSONObject == null) {
            return;
        }
        st.clear();
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!TextUtils.isEmpty(next) && (optJSONArray = jSONObject.optJSONArray(next)) != null) {
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                        String optString = jSONObject2.optString(OapsKey.KEY_PRICE);
                        long optLong = jSONObject2.optLong("csj_code_id");
                        try {
                            d = Double.valueOf(optString).doubleValue();
                        } catch (Throwable unused) {
                            d = 0.0d;
                        }
                        copyOnWriteArrayList.add(new com.byazt.np.eb(String.valueOf(optLong), d, 0, 0));
                    }
                    st.put(next, copyOnWriteArrayList);
                }
            }
        } catch (Throwable unused2) {
        }
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.fcy.k.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.wp.st.l().st("mediation_csj_map", jSONObject.toString());
            }
        });
    }

    public static void st() {
        if (ix.size() == 0) {
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : ix.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        com.byazt.orw.eb.k(new Runnable() { // from class: com.byazt.fcy.k.2
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.wp.st.l().st("mediation_adn_map", jSONObject.toString());
            }
        });
    }

    public static boolean st(String str, String str2) {
        List<com.byazt.np.eb> list;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (list = st.get(str)) == null || list.size() == 0) {
            return true;
        }
        wy.st(list);
        return str2.equals(list.get(0).st());
    }
}
