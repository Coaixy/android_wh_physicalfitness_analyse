package com.opos.mobad.video.player.c.a.a.a;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f9676a;
    public JSONObject b;
    public String c;
    public String d;
    public String e;

    public a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f9676a = jSONObject.optString("func");
            this.c = jSONObject.optString("JSSDK");
            this.d = jSONObject.optString("__msg_type");
            this.e = jSONObject.optString("__callback_id");
            this.b = jSONObject.optJSONObject("params");
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("TTJavaScriptMessage", "JavaScriptMessage error", th);
        }
    }

    public String toString() {
        return "TTJavaScriptMessage{mFunc='" + this.f9676a + "', mParam=" + this.b + ", mJsSdk='" + this.c + "', mMsgType='" + this.d + "', mCallbackId='" + this.e + "'}";
    }
}
