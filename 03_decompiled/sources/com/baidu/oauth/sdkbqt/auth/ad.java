package com.baidu.oauth.sdkbqt.auth;

import android.webkit.JsPromptResult;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class ad extends com.baidu.oauth.sdkbqt.callback.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ ac f3666a;

    public ad(ac acVar) {
        this.f3666a = acVar;
    }

    @Override // com.baidu.oauth.sdkbqt.callback.OauthCallback
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onSuccess(com.baidu.oauth.sdkbqt.result.a aVar) {
        String str;
        JsPromptResult jsPromptResult;
        str = i.b;
        com.baidu.oauth.sdkbqt.a.d.a(str, "FE need get a new sso_hash");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
            jSONObject.put("sso_hash", aVar.f3699a);
        } catch (JSONException e) {
            com.baidu.oauth.sdkbqt.a.d.a(e);
        }
        jsPromptResult = this.f3666a.f3665a.u;
        jsPromptResult.confirm(aVar.f3699a);
    }
}
