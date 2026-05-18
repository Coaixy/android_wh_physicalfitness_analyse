package com.hihonor.updater.installsdk.api;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface JSONable {
    void readFromJSON(String str) throws JSONException;

    JSONObject writeToJSON() throws JSONException;
}
