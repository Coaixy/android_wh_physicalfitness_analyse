package com.byazt.ze;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface lg {
    void onAppLogMiscEvent(String str, JSONObject jSONObject);

    void onExceptionEvent(String str, JSONObject jSONObject, Throwable th);

    void onStatsEvent(String str, JSONObject jSONObject);

    void onStatsEvent(String str, JSONObject jSONObject, JSONObject jSONObject2);
}
