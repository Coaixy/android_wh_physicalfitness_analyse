package com.baidu.oauth.sdkbqt.auth;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.baidu.oauth.sdkbqt.auth.i;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeUtil;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class t extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3689a;

    public t(i iVar) {
        this.f3689a = iVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        i.k kVar;
        i.j jVar;
        View view;
        View view2;
        View view3;
        super.onPageFinished(webView, str);
        if (com.baidu.oauth.sdkbqt.a.h.a(this.f3689a.getContext())) {
            view = this.f3689a.g;
            if (view != null) {
                view2 = this.f3689a.g;
                if (view2.getVisibility() != 4) {
                    view3 = this.f3689a.g;
                    view3.setVisibility(4);
                }
            }
        }
        kVar = this.f3689a.e;
        if (kVar != null) {
            this.f3689a.loadUrl("javascript:prompt(JSON.stringify({action:{name:'action_set_title',params:[document.title, 'prompt_on_cancel', 'prompt_on_cancel']}}));");
        }
        Handler handler = this.f3689a.n;
        jVar = this.f3689a.o;
        handler.removeCallbacks(jVar);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        i.j jVar;
        i.j jVar2;
        long j;
        super.onPageStarted(webView, str, bitmap);
        if (!com.baidu.oauth.sdkbqt.a.h.a(this.f3689a.getContext()) && !str.startsWith(BridgeUtil.JAVASCRIPT_STR)) {
            this.f3689a.i();
        }
        jVar = this.f3689a.o;
        jVar.a(str);
        Handler handler = this.f3689a.n;
        jVar2 = this.f3689a.o;
        j = this.f3689a.m;
        handler.postDelayed(jVar2, j);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        this.f3689a.h();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        this.f3689a.h();
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        String str2;
        com.baidu.oauth.sdkbqt.callback.b bVar;
        boolean z;
        com.baidu.oauth.sdkbqt.callback.b bVar2;
        com.baidu.oauth.sdkbqt.callback.b bVar3;
        str2 = i.b;
        com.baidu.oauth.sdkbqt.a.d.a(str2, "override the loading url that is " + str);
        if (TextUtils.isEmpty(str) || !str.contains(BdOauthSdk.getAuthInfo().getRedirectUrl())) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        HashMap<String, String> a2 = com.baidu.oauth.sdkbqt.a.h.a(str.substring(str.indexOf("#") + 1, str.length()));
        com.baidu.oauth.sdkbqt.result.b bVar4 = new com.baidu.oauth.sdkbqt.result.b();
        if (a2.containsKey("error")) {
            bVar4.setResultCode(OauthResult.ERROR_CODE_RESPONSE_INVALID);
            bVar4.setResultMsg(a2.get("error_description"));
            bVar3 = this.f3689a.s;
            bVar3.onFailure(bVar4);
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", a2.get("code"));
                jSONObject.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, a2.get(CommonConstant.ReqAccessTokenParam.STATE_LABEL));
                z = this.f3689a.j;
                jSONObject.put("showLogin", z ? "1" : "0");
                jSONObject.put("finishLogin", "1");
                bVar4.f3700a = jSONObject;
                bVar4.setResultCode(0);
                bVar2 = this.f3689a.s;
                bVar2.onSuccess(bVar4);
            } catch (JSONException e) {
                com.baidu.oauth.sdkbqt.a.d.a(e);
                bVar4.setResultCode(OauthResult.ERROR_CODE_UNKNOW_ERROR);
                bVar = this.f3689a.s;
                bVar.onFailure(bVar4);
            }
        }
        this.f3689a.c();
        return true;
    }
}
