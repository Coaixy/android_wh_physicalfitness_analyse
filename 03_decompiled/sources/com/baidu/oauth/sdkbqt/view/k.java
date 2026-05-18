package com.baidu.oauth.sdkbqt.view;

import android.content.Intent;
import com.baidu.oauth.sdkbqt.auth.BdSsoHandler;
import com.baidu.oauth.sdkbqt.auth.i;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class k implements i.d {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3714a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ WebViewActivity d;

    public k(WebViewActivity webViewActivity, String str, String str2, String str3) {
        this.d = webViewActivity;
        this.f3714a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // com.baidu.oauth.sdkbqt.auth.i.d
    public void a(String str) {
        String str2;
        Intent a2;
        JSONObject jSONObject;
        int optInt;
        String str3;
        boolean z;
        Intent a3;
        str2 = WebViewActivity.f3701a;
        com.baidu.oauth.sdkbqt.a.d.a(str2, "the url of BdOauthWebCallback is " + str);
        Intent intent = new Intent();
        try {
            jSONObject = new JSONObject(str);
            optInt = jSONObject.optInt("errNo");
        } catch (JSONException e) {
            com.baidu.oauth.sdkbqt.a.d.a(e);
            WebViewActivity webViewActivity = this.d;
            a2 = webViewActivity.a(OauthResult.ERROR_CODE_UNKNOW_ERROR);
            webViewActivity.setResult(0, a2);
        }
        if (optInt == -301) {
            WebViewActivity webViewActivity2 = this.d;
            a3 = webViewActivity2.a(OauthResult.ERROR_CODE_USER_CANCEL);
            webViewActivity2.setResult(0, a3);
            this.d.finish();
            return;
        }
        String str4 = "1";
        if (optInt == 80103 || optInt == 80104) {
            str3 = WebViewActivity.f3701a;
            com.baidu.oauth.sdkbqt.a.d.a(str3, "oauth_sso_hash is old, just need generate a new value");
            HashMap hashMap = new HashMap();
            hashMap.put("client", "android");
            hashMap.put("clientfrom", "native");
            hashMap.put("suppcheck", "1");
            hashMap.put("oauth_redirect_uri", this.f3714a);
            hashMap.put("getauthorizationcode", "1");
            this.d.oauthWebView.a(this.b, (Map<String, String>) hashMap);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("accessToken", jSONObject.optString("access_token"));
        jSONObject2.put("openid", jSONObject.optString("openid"));
        jSONObject2.put("expiresIn", jSONObject.optString("expires_in"));
        jSONObject2.put("scope", this.c);
        jSONObject2.put("code", jSONObject.optString("authorization_code"));
        z = this.d.e;
        if (!z) {
            str4 = "0";
        }
        jSONObject2.put("showLogin", str4);
        jSONObject.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, jSONObject.optString(CommonConstant.ReqAccessTokenParam.STATE_LABEL));
        intent.putExtra(BdSsoHandler.EXTRA_OAUTH_RESULT_JSON, jSONObject2.toString());
        this.d.setResult(-1, intent);
        this.d.finish();
    }
}
