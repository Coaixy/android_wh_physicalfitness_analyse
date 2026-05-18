package com.kwai.adclient.kscommerciallogger.snapshot;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {
    private final String bua;
    private final LinkedHashMap<String, String> bub = new LinkedHashMap<>();
    private final long time = System.nanoTime();

    public d(String str) {
        this.bua = str;
    }

    public synchronized JSONObject Yf() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : this.bub.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put(CrashHianalyticsData.TIME, this.time);
                jSONObject.put("span_name", this.bua);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }
}
