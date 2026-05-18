package com.baidu.oauth.sdkbqt.auth;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JsPromptResult;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.ProgressBar;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class i extends WebView {

    /* renamed from: a, reason: collision with root package name */
    public static final long f3673a = 90000;
    private static final String b = "i";
    private static final String c = "prompt_on_cancel";
    private Map<String, a> d;
    private k e;
    private C0096i f;
    private View g;
    private View h;
    private boolean i;
    private boolean j;
    private String k;
    private ProgressBar l;
    private long m;
    private Handler n;
    private j o;
    private g p;
    private f q;
    private h r;
    private com.baidu.oauth.sdkbqt.callback.b s;
    private c t;
    private JsPromptResult u;

    public abstract class a {
        public a() {
        }

        public abstract String a(e eVar);
    }

    public enum b {
        ON_RESUME("webViewWillAppear"),
        ON_PAUSE("webViewWillDisappear");

        String c;

        b(String str) {
            this.c = str;
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public d f3675a;
        public String b;
    }

    public interface d {
        void a(String str);
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        private String f3676a;
        private List<String> b = new ArrayList();
        private String c;

        public String a() {
            return this.f3676a;
        }

        public List<String> b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }

        public static e a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str.toString());
                e eVar = new e();
                JSONObject optJSONObject = jSONObject.optJSONObject("action");
                if (optJSONObject != null) {
                    eVar.f3676a = optJSONObject.optString("name");
                    JSONArray optJSONArray = optJSONObject.optJSONArray("params");
                    if (optJSONArray != null) {
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            eVar.b.add(optJSONArray.optString(i));
                        }
                    }
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject(br.f.L);
                if (optJSONObject2 != null) {
                    eVar.c = optJSONObject2.optString("name");
                }
                return eVar;
            } catch (JSONException e) {
                com.baidu.oauth.sdkbqt.a.d.a(e);
                return null;
            }
        }
    }

    public interface f {
        void a();
    }

    public interface g {
        void a();
    }

    public interface h {
        boolean a();
    }

    public class j implements Runnable {
        private String b;

        private j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.this.getProgress() < 100) {
                Message message = new Message();
                message.what = 1;
                message.obj = this.b;
                i.this.n.sendMessage(message);
                i.this.n.removeCallbacks(this);
            }
        }

        public /* synthetic */ j(i iVar, com.baidu.oauth.sdkbqt.auth.j jVar) {
            this();
        }

        public void a(String str) {
            this.b = str;
        }
    }

    public interface k {
        void a(String str);
    }

    public i(Context context) {
        super(context);
        this.d = new HashMap();
        com.baidu.oauth.sdkbqt.auth.j jVar = null;
        this.f = new C0096i(this, jVar);
        this.n = new com.baidu.oauth.sdkbqt.auth.j(this);
        this.o = new j(this, jVar);
        e();
    }

    @Override // android.webkit.WebView
    public void destroy() {
        super.destroy();
        this.i = true;
        this.n.removeCallbacks(this.o);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        a(str, new HashMap<>(0));
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        ProgressBar progressBar = this.l;
        if (progressBar != null) {
            AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) progressBar.getLayoutParams();
            layoutParams.x = i;
            layoutParams.y = i2;
            this.l.setLayoutParams(layoutParams);
        }
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        View view = this.g;
        if (view != null && view.getVisibility() == 0) {
            return false;
        }
        View view2 = this.h;
        if (view2 == null || view2.getVisibility() != 0) {
            return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        return false;
    }

    @Override // android.webkit.WebView
    public void reload() {
        String str = this.f.f3677a;
        if (str != null) {
            loadUrl(str);
        } else {
            super.reload();
        }
        this.f.a();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        View view;
        View view2 = this.g;
        if ((view2 != null && view2.getVisibility() == 0) || ((view = this.h) != null && view.getVisibility() == 0)) {
            super.scrollTo(0, 0);
        }
        super.scrollTo(i, i2);
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        try {
            super.stopLoading();
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: com.baidu.oauth.sdkbqt.auth.i$i, reason: collision with other inner class name */
    public class C0096i {

        /* renamed from: a, reason: collision with root package name */
        String f3677a;

        private C0096i() {
            this.f3677a = null;
        }

        public void a() {
            this.f3677a = null;
        }

        public /* synthetic */ C0096i(i iVar, com.baidu.oauth.sdkbqt.auth.j jVar) {
            this();
        }
    }

    @SuppressLint({"AddJavascriptInterface"})
    @TargetApi(11)
    private void e() {
        this.m = f3673a;
        g();
        this.j = TextUtils.isEmpty(new com.baidu.oauth.sdkbqt.auth.a().a(getContext()));
        setWebViewClient(new t(this));
        setWebChromeClient(new u(this));
        f();
    }

    private void f() {
        this.d.put("sapi_action_check_method_support", new x(this));
        this.d.put("finish", new y(this));
        this.d.put(com.alipay.sdk.widget.d.l, new z(this));
        this.d.put("action_set_title", new aa(this));
        this.d.put("sapi_goBack", new ab(this));
        this.d.put("oauth_sso_hash", new ac(this));
        this.d.put("authorized_response", new com.baidu.oauth.sdkbqt.auth.k(this));
        this.d.put("oauth_call_baidu", new m(this));
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    @TargetApi(7)
    private void g() {
        try {
            getSettings().setJavaScriptEnabled(true);
        } catch (NullPointerException e2) {
            com.baidu.oauth.sdkbqt.a.d.a(e2);
        }
        getSettings().setUserAgentString(j());
        getSettings().setDomStorageEnabled(true);
        setScrollBarStyle(0);
        getSettings().setSaveFormData(false);
        getSettings().setSavePassword(false);
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setSavePassword(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        stopLoading();
        post(new r(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        post(new s(this));
    }

    private String j() {
        String userAgentString = getSettings().getUserAgentString();
        String str = Build.MODEL;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        String str2 = Build.VERSION.RELEASE;
        return userAgentString + PPSLabelView.Code + URLEncoder.encode("bdoa_2.0.6.10_Android_" + com.baidu.oauth.sdkbqt.a.h.c(getContext()) + BundleUtil.UNDERLINE_TAG + com.baidu.oauth.sdkbqt.a.h.b(getContext()) + BundleUtil.UNDERLINE_TAG + str + BundleUtil.UNDERLINE_TAG + (TextUtils.isEmpty(str2) ? "" : str2));
    }

    public void c(String str) {
        this.k = str;
        loadUrl(a(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(CommonConstant.ReqAccessTokenParam.RESPONSE_TYPE, "sso_auth_code");
        hashMap.put(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL, "mobile");
        try {
            hashMap.put("sso_hash", URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException e2) {
            com.baidu.oauth.sdkbqt.a.d.d(b, "Failed to encode sso_hash", e2);
            hashMap.put("sso_hash", str);
        }
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        if (authInfo != null) {
            try {
                hashMap.put(CommonConstant.ReqAccessTokenParam.REDIRECT_URI, URLEncoder.encode(authInfo.getRedirectUrl(), "UTF-8"));
            } catch (UnsupportedEncodingException e3) {
                com.baidu.oauth.sdkbqt.a.d.d(b, "Failed to encode redirect_uri", e3);
                hashMap.put(CommonConstant.ReqAccessTokenParam.REDIRECT_URI, authInfo.getRedirectUrl());
            }
            hashMap.put("scope", authInfo.getScope());
            hashMap.put("client_id", authInfo.getAppKey());
            hashMap.put("eh1_us1", authInfo.isUseSha1() ? "1" : "0");
            hashMap.put("eh2_pg", authInfo.getPackageName());
            hashMap.put("eh3_pgs", authInfo.getPackSign());
        }
        hashMap.put("client", "android");
        hashMap.put("clientfrom", "native");
        hashMap.put("suppcheck", "1");
        hashMap.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, this.k);
        return com.baidu.oauth.sdkbqt.a.c.a(com.baidu.oauth.sdkbqt.a.b.g) + "?" + com.baidu.oauth.sdkbqt.a.h.a((HashMap<String, String>) hashMap);
    }

    public final void b(View view) {
        if (this.h == null) {
            this.h = view;
            view.setVisibility(4);
            addView(this.h, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public void a(g gVar) {
        this.p = gVar;
    }

    public void c() {
        if (this.p != null) {
            post(new q(this));
        }
    }

    public void a(f fVar) {
        this.q = fVar;
    }

    public void a(h hVar) {
        this.r = hVar;
    }

    public i(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new HashMap();
        com.baidu.oauth.sdkbqt.auth.j jVar = null;
        this.f = new C0096i(this, jVar);
        this.n = new com.baidu.oauth.sdkbqt.auth.j(this);
        this.o = new j(this, jVar);
        e();
    }

    public void a(com.baidu.oauth.sdkbqt.callback.b bVar) {
        this.s = bVar;
    }

    public void b(String str) {
        this.k = str;
        loadUrl(a(Boolean.FALSE));
    }

    public void a(c cVar) {
        this.t = cVar;
    }

    private String e(String str) {
        return String.format("javascript:(function(){if(window.Pass&&Pass.client&&Pass.client.%s){ Pass.client.%s()}}())", str, str);
    }

    public final void a(View view) {
        if (this.g == null) {
            this.g = view;
            view.setVisibility(4);
            addView(this.g, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public void b() {
        View view;
        if (canGoBack()) {
            com.baidu.oauth.sdkbqt.a.h.a((Activity) getContext());
            goBack();
        } else {
            c();
        }
        View view2 = this.g;
        if ((view2 == null || view2.getVisibility() != 0) && ((view = this.h) == null || view.getVisibility() != 0)) {
            return;
        }
        c();
    }

    private void f(String str) {
        post(new p(this, str));
        if (com.baidu.oauth.sdkbqt.a.h.a(getContext()) || str.startsWith(BridgeUtil.JAVASCRIPT_STR)) {
            return;
        }
        i();
    }

    public i(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new HashMap();
        com.baidu.oauth.sdkbqt.auth.j jVar = null;
        this.f = new C0096i(this, jVar);
        this.n = new com.baidu.oauth.sdkbqt.auth.j(this);
        this.o = new j(this, jVar);
        e();
    }

    public void a(ProgressBar progressBar) {
        if (this.l != null) {
            return;
        }
        this.l = progressBar;
        if (progressBar != null) {
            addView(progressBar);
        }
    }

    public void a(String str, Map<String, String> map) {
        new com.baidu.oauth.sdkbqt.auth.c().a(new n(this, map, str));
    }

    public void a(String str) {
        this.k = str;
        new com.baidu.oauth.sdkbqt.auth.c().a(new o(this));
    }

    private String a(Boolean bool) {
        HashMap hashMap = new HashMap();
        if (bool.booleanValue()) {
            hashMap.put("silentAuth", "1");
        }
        hashMap.put(CommonConstant.ReqAccessTokenParam.RESPONSE_TYPE, "code");
        hashMap.put(CommonConstant.ReqAccessTokenParam.DISPLAY_LABEL, "mobile");
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        if (authInfo != null) {
            try {
                hashMap.put(CommonConstant.ReqAccessTokenParam.REDIRECT_URI, URLEncoder.encode(authInfo.getRedirectUrl(), "UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                com.baidu.oauth.sdkbqt.a.d.d(b, "Failed to encode redirect_uri", e2);
                hashMap.put(CommonConstant.ReqAccessTokenParam.REDIRECT_URI, authInfo.getRedirectUrl());
            }
            hashMap.put("scope", authInfo.getScope());
            hashMap.put("eh2_pg", authInfo.getPackageName());
            hashMap.put("eh3_pgs", authInfo.getPackSign());
            hashMap.put("eh1_us1", authInfo.isUseSha1() ? "1" : "0");
        }
        hashMap.put("login_type", "sms");
        hashMap.put("client_id", authInfo.getAppKey());
        hashMap.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, this.k);
        return com.baidu.oauth.sdkbqt.a.c.a(com.baidu.oauth.sdkbqt.a.b.g) + "?" + com.baidu.oauth.sdkbqt.a.h.a((HashMap<String, String>) hashMap);
    }

    @TargetApi(8)
    public void a(b bVar) {
        if (getSettings().getBlockNetworkLoads()) {
            return;
        }
        loadUrl(e(bVar.c));
    }

    public void a(k kVar) {
        this.e = kVar;
    }

    public long a() {
        return this.m;
    }

    public void a(long j2) {
        this.m = j2;
    }

    public void a(String str, HashMap<String, String> hashMap) {
        f(str);
    }

    public static String a(Map<String, String> map, boolean z) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (sb.length() <= 0 && !z) {
                sb.append("?");
            } else {
                sb.append("&");
            }
            if (value == null) {
                try {
                    sb.append(key);
                    sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                } catch (Exception e2) {
                    sb.append(key);
                    sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                    sb.append((Object) value);
                    e2.printStackTrace();
                }
            } else {
                sb.append(key);
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(URLEncoder.encode(value.toString(), "UTF-8"));
            }
        }
        return sb.toString();
    }
}
