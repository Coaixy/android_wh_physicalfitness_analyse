package com.byazt.az;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hxk.mi;
import com.byazt.ys.qj;
import com.byazt.ys.wy;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1370, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends st {
    public static volatile eb eb;
    public final Map<String, double[]> k;
    public final Map<String, String> l;

    private eb() {
        super("label_v_v_s");
        this.l = new ConcurrentHashMap();
        this.k = new ConcurrentHashMap();
        ix();
    }

    public static String eb() {
        if (!com.byazt.cm.ix.ix().an()) {
            return null;
        }
        Set<Map.Entry<String, com.byazt.np.l>> entrySet = com.byazt.cm.ix.ix().b().entrySet();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, com.byazt.np.l> entry : entrySet) {
            String key = entry.getKey();
            com.byazt.np.l value = entry.getValue();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.putOpt("label_name", value.st());
                jSONObject2.putOpt("timestamp", value.ix());
                jSONObject2.putOpt("lower_bound", Double.valueOf(value.re()));
                jSONObject2.putOpt("upper_bound", Double.valueOf(value.eb()));
                jSONObject.putOpt(st.st(Integer.parseInt(key)), jSONObject2);
            } catch (Exception e) {
                ax.st(e);
            }
        }
        return jSONObject.toString();
    }

    public static eb k() {
        if (eb == null) {
            synchronized (eb.class) {
                try {
                    if (eb == null) {
                        eb = new eb();
                    }
                } finally {
                }
            }
        }
        return eb;
    }

    public static String l(int i) {
        com.byazt.np.l lVar;
        if (com.byazt.cm.ix.ix().an() && (lVar = com.byazt.cm.ix.ix().b().get(String.valueOf(i))) != null) {
            return lVar.st();
        }
        return null;
    }

    public Map<String, JSONObject> ix(int i) {
        if (!com.byazt.cm.ix.ix().an()) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = null;
        for (Map.Entry<String, double[]> entry : (i == 2 ? this.k : ix(this.l)).entrySet()) {
            String key = entry.getKey();
            double[] value = entry.getValue();
            try {
                if (!TextUtils.isEmpty(key)) {
                    Map<String, JSONObject> st = st(key, value);
                    JSONObject jSONObject3 = st.get("config_req_label_value");
                    JSONObject jSONObject4 = st.get("event_label_value");
                    if (jSONObject4 != null) {
                        jSONObject.putOpt(key, jSONObject4);
                    }
                    if (jSONObject3 != null) {
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        jSONObject2.putOpt(key, jSONObject3);
                    }
                }
            } catch (Exception e) {
                ax.st(e);
            }
        }
        hashMap.put("event_label_value_root", jSONObject);
        if (jSONObject2 != null) {
            hashMap.put("config_req_label_value_root", jSONObject2);
        }
        k(i);
        return hashMap;
    }

    public void st(int i, double d) {
        if (com.byazt.cm.ix.ix().an()) {
            st(2, String.valueOf(i), 1, d);
        }
    }

    private Map<String, JSONObject> st(String str, double[] dArr) {
        JSONObject jSONObject;
        JSONException e;
        HashMap hashMap = new HashMap();
        String st = st(dArr);
        JSONObject jSONObject2 = null;
        try {
        } catch (JSONException e2) {
            jSONObject = null;
            e = e2;
        }
        if (!st.equals("-1")) {
            jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("input", ix(st));
                jSONObject.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
            } catch (JSONException e3) {
                e = e3;
                ax.st(e);
                jSONObject2 = jSONObject;
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.putOpt("ecpm", st);
                jSONObject4.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
                jSONObject3.putOpt("ecpm_info", jSONObject4);
                hashMap.put("config_req_label_value", jSONObject2);
                hashMap.put("event_label_value", jSONObject3);
                return hashMap;
            }
            jSONObject2 = jSONObject;
        }
        JSONObject jSONObject32 = new JSONObject();
        JSONObject jSONObject42 = new JSONObject();
        try {
            jSONObject42.putOpt("ecpm", st);
            jSONObject42.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
            jSONObject32.putOpt("ecpm_info", jSONObject42);
        } catch (JSONException e4) {
            ax.st(e4);
        }
        hashMap.put("config_req_label_value", jSONObject2);
        hashMap.put("event_label_value", jSONObject32);
        return hashMap;
    }

    private void k(int i) {
        if (i == 2) {
            this.k.clear();
            return;
        }
        this.l.clear();
        qj qjVar = this.ix;
        if (qjVar != null) {
            qjVar.l();
        }
    }

    public void st(JSONObject jSONObject, JSONObject jSONObject2) {
        if (com.byazt.cm.ix.ix().an() && jSONObject2 != null) {
            try {
                jSONObject.putOpt("label_inputs", jSONObject2);
            } catch (JSONException e) {
                ax.st(e);
            }
        }
    }

    private Map<String, double[]> ix(Map<String, String> map) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (map != null && map.size() != 0) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    String value = it.next().getValue();
                    if (!TextUtils.isEmpty(value)) {
                        String[] split = value.split(BundleUtil.UNDERLINE_TAG);
                        String str = split[0];
                        String str2 = split[1];
                        String str3 = split[2];
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                            if (com.byazt.cm.ix.ix().st(System.currentTimeMillis() - Long.parseLong(split[2]))) {
                                double[] dArr = (double[]) concurrentHashMap.get(str);
                                if (dArr == null) {
                                    dArr = new double[2];
                                }
                                dArr[0] = dArr[0] + 1.0d;
                                dArr[1] = dArr[1] + Double.parseDouble(str2);
                                concurrentHashMap.put(str, dArr);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return concurrentHashMap;
    }

    public void st(JSONObject jSONObject) {
        if (com.byazt.cm.ix.ix().an()) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, com.byazt.np.l> entry : com.byazt.cm.ix.ix().b().entrySet()) {
                String key = entry.getKey();
                com.byazt.np.l value = entry.getValue();
                if (value != null) {
                    try {
                        jSONObject2.putOpt(key, st(value));
                    } catch (JSONException e) {
                        ax.st(e);
                    }
                }
            }
            if (jSONObject != null) {
                jSONObject2.length();
            }
            try {
                jSONObject.putOpt("last_label_outputs", jSONObject2);
            } catch (JSONException e2) {
                ax.st(e2);
            }
        }
    }

    public void st(boolean z, com.byazt.vmi.k kVar, JSONObject jSONObject, Map<String, Object> map) {
        kVar.st("reason", Integer.valueOf(!z ? 1 : 0));
        if (map != null) {
            ix(jSONObject);
            if (jSONObject != null) {
                map.put("label", jSONObject);
            }
        }
    }

    @Override // com.byazt.az.st
    public JSONObject st(com.byazt.np.l lVar) {
        if (lVar == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("label_name", lVar.st());
            jSONObject.putOpt("label_id", Integer.valueOf(lVar.l()));
            jSONObject.putOpt("label_version", lVar.k());
            jSONObject.putOpt("upper_bound", Double.valueOf(lVar.eb()));
            jSONObject.putOpt("lower_bound", Double.valueOf(lVar.re()));
            jSONObject.putOpt("timestamp", lVar.ix());
            return jSONObject;
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }

    private void ix(JSONObject jSONObject) {
        Map<String, com.byazt.np.l> b = com.byazt.cm.ix.ix().b();
        if (b.size() > 0 && jSONObject == null) {
            jSONObject = new JSONObject();
        }
        for (Map.Entry<String, com.byazt.np.l> entry : b.entrySet()) {
            String key = entry.getKey();
            com.byazt.np.l value = entry.getValue();
            if (value != null) {
                try {
                    JSONObject optJSONObject = jSONObject.optJSONObject(String.valueOf(key));
                    if (optJSONObject == null) {
                        optJSONObject = new JSONObject();
                        jSONObject.put(String.valueOf(key), optJSONObject);
                        optJSONObject.put("ecpm_info", new JSONObject());
                    }
                    optJSONObject.putOpt("label_info", st(value));
                    optJSONObject.putOpt("ecpm_ttl", Integer.valueOf(com.byazt.cm.ix.ix().nh()));
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        }
    }

    public void st(Map<String, ConcurrentHashMap<String, List<mi>>> map) {
        int i;
        ConcurrentHashMap<String, List<mi>> value;
        if (!com.byazt.cm.ix.ix().an() || map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, ConcurrentHashMap<String, List<mi>>> entry : map.entrySet()) {
            String key = entry.getKey();
            ConcurrentHashMap<String, List<mi>> value2 = entry.getValue();
            if (value2 != null) {
                Iterator<Map.Entry<String, List<mi>>> it = value2.entrySet().iterator();
                while (it.hasNext()) {
                    List<mi> value3 = it.next().getValue();
                    if (value3 != null && !value3.isEmpty() && value3.get(0) != null && value3.get(0).st != null) {
                        i = value3.get(0).st.h();
                        break;
                    }
                }
            }
            i = 0;
            com.byazt.np.ix st = com.byazt.jyd.k.st().st(key, i, 101);
            if (st != null && st.dm() == 1 && (value = entry.getValue()) != null) {
                Iterator<Map.Entry<String, List<mi>>> it2 = value.entrySet().iterator();
                while (it2.hasNext()) {
                    List<mi> value4 = it2.next().getValue();
                    if (value4 != null && !value4.isEmpty() && value4.get(0) != null && value4.get(0).st != null) {
                        wy.st(value4);
                        mi miVar = value4.get(0);
                        ix(miVar.st.h(), miVar.st.w());
                    }
                }
            }
        }
        com.byazt.og.ix.st(com.byazt.cm.ix.ix()).st(2);
    }

    @Override // com.byazt.az.st
    public boolean ix(String str, JSONObject jSONObject, Map<String, Object> map) {
        com.byazt.np.l lVar = com.byazt.cm.ix.ix().b().get(str);
        if (lVar == null) {
            return false;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(str, jSONObject2);
            jSONObject2.putOpt("label_info", st(lVar));
            jSONObject2.putOpt("ecpm_ttl", Integer.valueOf(com.byazt.cm.ix.ix().nh()));
            return true;
        } catch (JSONException e) {
            ax.st(e);
            return false;
        }
    }

    public void ix(int i, double d) {
        if (com.byazt.cm.ix.ix().an()) {
            String valueOf = String.valueOf(i);
            double[] dArr = this.k.get(valueOf);
            if (dArr == null) {
                dArr = new double[2];
            }
            dArr[0] = dArr[0] + 1.0d;
            dArr[1] = dArr[1] + d;
            this.k.put(valueOf, dArr);
        }
    }

    @Override // com.byazt.az.st
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !str.startsWith("cpm_key_")) {
            return;
        }
        this.l.put(str, str2);
    }

    @Override // com.byazt.az.st
    public Map<String, String> st() {
        return this.l;
    }

    @Override // com.byazt.az.st
    public void st(String str, int i, String str2) {
        if (i == 2) {
            this.l.put(str, str2);
        }
    }
}
