package com.baidu.oauth.sdkbqt.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.b.a;
import com.baidu.oauth.sdkbqt.R;
import com.baidu.oauth.sdkbqt.auth.AuthInfo;
import com.baidu.oauth.sdkbqt.auth.BdOauthSdk;
import com.baidu.oauth.sdkbqt.auth.BdSsoHandler;
import com.baidu.oauth.sdkbqt.auth.i;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class WebViewActivity extends a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3701a = "WebViewActivity";
    private static final String b = "extra_oauth_result_json";
    private static final int c = -201;
    private static final int d = -205;
    private boolean e = false;
    private boolean f = false;

    private void b() {
    }

    private void c() {
        if (getActionBar() != null) {
            getActionBar().hide();
        }
        getWindow().getDecorView().setBackgroundColor(-657931);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        c();
        try {
            AuthInfo authInfo = BdOauthSdk.getAuthInfo();
            if (authInfo == null || authInfo.getFindViewDelegate() == null) {
                setContentView(R.layout.layout_bd_oauth_sdk_webview_with_title);
            } else {
                setContentView(authInfo.getFindViewDelegate().oauthResID(a.b.f3536a));
            }
            this.e = TextUtils.isEmpty(new com.baidu.oauth.sdkbqt.auth.a().a(this));
            b();
            setupViews();
        } catch (Throwable unused) {
            setResult(0, com.baidu.oauth.sdkbqt.a.i.a(-201));
            finish();
        }
    }

    @Override // com.baidu.oauth.sdkbqt.view.a
    public void onFinish() {
        setResult(0, com.baidu.oauth.sdkbqt.a.i.a(-205));
        finish();
    }

    @Override // com.baidu.oauth.sdkbqt.view.a
    public void setupViews() {
        super.setupViews();
        setTitle("百度");
        String stringExtra = getIntent().getStringExtra(BdSsoHandler.EXTRA_REDIRECT_URL);
        String stringExtra2 = getIntent().getStringExtra(BdSsoHandler.EXTRA_QR_CODE_URL);
        String stringExtra3 = getIntent().getStringExtra(BdSsoHandler.EXTRA_SCOPE);
        boolean booleanExtra = getIntent().getBooleanExtra(BdSsoHandler.EXTRA_DEGRADE_H5_AUTH, false);
        boolean booleanExtra2 = getIntent().getBooleanExtra(BdSsoHandler.EXTRA_DEGRADE_EXEMPT_AUTH_PAGE, false);
        this.oauthWebView.a(new j(this));
        k kVar = new k(this, stringExtra, stringExtra2, stringExtra3);
        i.c cVar = new i.c();
        cVar.b = stringExtra;
        cVar.f3675a = kVar;
        this.oauthWebView.a(cVar);
        String stringExtra4 = getIntent().getStringExtra(BdSsoHandler.EXTRA_OAUTH_STATE);
        if (getIntent().getIntExtra(BdSsoHandler.EXTRA_GUID_TYPE, 0) == 1) {
            HashMap hashMap = new HashMap();
            hashMap.put("client", "android");
            hashMap.put("clientfrom", "native");
            hashMap.put("suppcheck", "1");
            hashMap.put("oauth_redirect_uri", stringExtra);
            hashMap.put("getauthorizationcode", "1");
            this.oauthWebView.a(stringExtra2, (Map<String, String>) hashMap);
            return;
        }
        if (booleanExtra2) {
            this.oauthWebView.c(stringExtra4);
        } else if (booleanExtra) {
            this.oauthWebView.b(stringExtra4);
        } else {
            this.oauthWebView.a(stringExtra4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Intent a(int i) {
        Intent intent = new Intent();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", i);
            jSONObject.put("showLogin", this.e ? "1" : "0");
            jSONObject.put("finishLogin", this.f ? "1" : "0");
        } catch (JSONException e) {
            com.baidu.oauth.sdkbqt.a.d.a(e);
        }
        intent.putExtra("extra_oauth_result_json", jSONObject.toString());
        return intent;
    }
}
