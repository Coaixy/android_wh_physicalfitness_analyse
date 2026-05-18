package com.geetest.deepknow;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface DPListener {
    void onSessionResult(JSONObject jSONObject);

    void onSessionStatus(boolean z);
}
