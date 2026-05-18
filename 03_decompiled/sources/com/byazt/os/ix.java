package com.byazt.os;

import android.content.Context;
import android.text.TextUtils;
import com.byakv.z.TTEncryptUtils;
import com.byazt.oeb.t;
import com.igexin.push.core.b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1229, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public final com.byazt.dbo.st st;
    public long ix = 5000;
    public long l = 1800000;
    public final Map<String, JSONObject> k = new HashMap();
    public final Map<String, JSONObject> eb = new HashMap();
    public String re = "";
    public final ReentrantLock mi = new ReentrantLock();

    public ix(Context context, com.byazt.dbo.st stVar) {
        this.st = stVar;
        ix(t.ix(context).getString("d_data", ""));
    }

    private void ix(String str) {
        if (!this.k.isEmpty() && !this.eb.isEmpty()) {
            com.byazt.ae.st.l("__kite", " map is empty");
            return;
        }
        byte[] clientUnpackedBase64 = TTEncryptUtils.clientUnpackedBase64(str);
        if (clientUnpackedBase64 == null || clientUnpackedBase64.length == 0) {
            com.byazt.ae.st.l("__kite", "parse is null");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(clientUnpackedBase64));
            if (com.byazt.ae.st.ix()) {
                com.byazt.ae.st.st("__kite", " data:".concat(String.valueOf(jSONObject)));
            }
            this.re = jSONObject.optString("version", "");
            st(jSONObject, "fields", this.k);
            int optInt = jSONObject.optInt("delay_sec", 0);
            if (optInt > 0) {
                this.ix = optInt * 1000;
            }
            int optInt2 = jSONObject.optInt("dtrait_mem_ttl_sec", 0);
            if (optInt2 > 0) {
                this.l = optInt2 * 1000;
            }
            st(jSONObject, "dtrait_fields", this.eb);
            if (com.byazt.ae.st.ix()) {
                com.byazt.ae.st.st("__kite" + String.format("parseConfigFields# fields: status_collect delay time:%s, dtraitExpireTime:%s", Long.valueOf(this.ix), Long.valueOf(this.l)));
            }
        } catch (Exception e) {
            com.byazt.ae.st.ix("__kiteparseConfigFields# error: " + e.getMessage());
        }
    }

    private boolean l(JSONObject jSONObject) {
        if (jSONObject.optString("message", "").equals(b.B)) {
            return true;
        }
        com.byazt.ae.st.st("__kite", "error response");
        return false;
    }

    private void st(String str) {
        this.st.ix("d_data", str);
        this.st.st("d_data", str);
    }

    private void st(JSONObject jSONObject, String str, Map<String, JSONObject> map) throws JSONException {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject jSONObject2 = (JSONObject) optJSONArray.get(i);
            map.put(jSONObject2.optString("name"), jSONObject2);
        }
    }

    public long l() {
        return this.ix;
    }

    public void st(JSONObject jSONObject) {
        this.mi.lock();
        try {
            try {
                if (!l(jSONObject)) {
                    com.byazt.ae.st.l("__kite", "invalid response");
                } else {
                    String optString = jSONObject.optString("data");
                    if (TextUtils.isEmpty(optString)) {
                        com.byazt.ae.st.l("__kite", "response is empty");
                    } else {
                        st(optString);
                        ix(optString);
                        if (com.byazt.ae.st.ix()) {
                            com.byazt.ae.st.st("__kiteconfig parse success");
                        }
                    }
                }
            } catch (Exception e) {
                com.byazt.ae.st.ix("__kiteerror" + e.getMessage());
            }
        } finally {
            this.mi.unlock();
        }
    }

    public void ix(JSONObject jSONObject) {
        try {
            if (l(jSONObject)) {
                String optString = jSONObject.optString("data");
                if (TextUtils.isEmpty(optString)) {
                    com.byazt.ae.st.st("__kite", "data is null");
                    return;
                }
                st(optString);
                ix(optString);
                com.byazt.ae.st.st("__kitesuccess");
            }
        } catch (Exception e) {
            com.byazt.ae.st.ix("__kiteerror " + e.getMessage());
        }
    }

    public Map<String, JSONObject> st() {
        return this.k;
    }

    public String ix() {
        return this.re;
    }
}
