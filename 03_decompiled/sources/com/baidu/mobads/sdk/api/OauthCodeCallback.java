package com.baidu.mobads.sdk.api;

import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface OauthCodeCallback {
    void onFailure(int i, String str, JSONObject jSONObject);

    void onSuccess(String str, JSONObject jSONObject);
}
