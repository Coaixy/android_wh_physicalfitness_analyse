package com.byazt.az;

import android.text.TextUtils;
import com.byazt.hd.ax;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1370, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends st {
    public static volatile ix k;
    public final Map<String, String> l;

    private ix() {
        super("label_v_v_s_3");
        this.l = new ConcurrentHashMap();
        ix();
    }

    public static ix k() {
        if (k == null) {
            synchronized (ix.class) {
                try {
                    if (k == null) {
                        k = new ix();
                    }
                } finally {
                }
            }
        }
        return k;
    }

    @Override // com.byazt.az.st
    public boolean ix(String str, JSONObject jSONObject, Map<String, Object> map) {
        try {
            Object obj = map.get("user_label_value");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(str, jSONObject2);
            jSONObject2.putOpt("label_info", st(obj != null ? (com.byazt.np.l) obj : null));
            jSONObject2.putOpt("ecpm_ttl", Integer.valueOf(com.byazt.cm.ix.ix().nh()));
            jSONObject2.putOpt("rule_id", map.get("rule_id"));
            jSONObject2.putOpt("group_type", map.get("group_type"));
            jSONObject2.putOpt("rule_in_use", map.get("rule_in_use"));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("ecpm", map.get("ecpm"));
            jSONObject3.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
            jSONObject2.putOpt("ecpm_info", jSONObject3);
            jSONObject2.putOpt("refresh_time", map.get("refresh_time"));
            return true;
        } catch (JSONException e) {
            ax.st(e);
            return false;
        }
    }

    public void l(String str, JSONObject jSONObject, Map<String, Object> map) {
        if (!com.byazt.cm.ix.ix().an() || TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        try {
            jSONObject.putOpt("rule_id", map.get("rule_id"));
        } catch (JSONException e) {
            ax.st(e);
        }
    }

    public void st(String str, int i, double d) {
        if (!com.byazt.cm.ix.ix().an() || TextUtils.isEmpty(str)) {
            return;
        }
        st(3, str, i, d);
    }

    @Override // com.byazt.az.st
    public void st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        com.byazt.orw.ix.ix("DynamicLabelValueManagerAbs", "readCacheFromSp-SP_NAME_V3，cpmKey:" + str + "，type_value_timestamp:" + str2);
        if (str.startsWith("cpm_key_")) {
            this.l.put(str, str2);
        }
    }

    @Override // com.byazt.az.st
    public Map<String, String> st() {
        return this.l;
    }

    @Override // com.byazt.az.st
    public void st(String str, int i, String str2) {
        if (i == 3) {
            this.l.put(str, str2);
        }
    }

    @Override // com.byazt.az.st
    public JSONObject st(com.byazt.np.l lVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("label_name", lVar != null ? lVar.st() : "-1");
            jSONObject.putOpt("label_id", lVar != null ? Integer.valueOf(lVar.l()) : "-1");
            jSONObject.putOpt("label_version", lVar != null ? lVar.k() : "-1");
            return jSONObject;
        } catch (JSONException e) {
            ax.st(e);
            return null;
        }
    }
}
