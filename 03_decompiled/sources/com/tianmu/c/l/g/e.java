package com.tianmu.c.l.g;

import com.tianmu.ad.error.TianmuError;
import com.tianmu.c.p.o;
import com.tianmu.config.ErrorConfig;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class e extends d {
    public abstract void a(TianmuError tianmuError);

    @Override // com.tianmu.c.l.g.d
    public void a(String str, String str2, Map<String, List<String>> map) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("code");
            String optString = jSONObject.optString("message");
            if (200 != optInt) {
                onRequestFailed(optInt, optString);
            } else {
                JSONArray optJSONArray = jSONObject.optJSONArray("data");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(0);
                    jSONObject2.put("createTime", o.h().c() / 1000);
                    a(jSONObject2);
                }
                onRequestFailed(ErrorConfig.KEYS_IS_NULL_ERROR, ErrorConfig.MSG_KEYS_IS_NULL_ERROR);
            }
        } catch (Exception e) {
            e.printStackTrace();
            onRequestFailed(ErrorConfig.EXCEPTION_ERROR, e.getMessage());
        }
    }

    public abstract void a(JSONObject jSONObject);

    @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
    public final void onRequestFailed(int i, String str) {
        a(new TianmuError(i, str));
    }
}
