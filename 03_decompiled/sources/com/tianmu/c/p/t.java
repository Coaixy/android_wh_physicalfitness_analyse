package com.tianmu.c.p;

import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.s0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class t {
    private static t b;

    /* renamed from: a, reason: collision with root package name */
    private String f10776a;

    private t() {
    }

    public static t b() {
        if (b == null) {
            synchronized (t.class) {
                try {
                    if (b == null) {
                        b = new t();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    private String c() {
        try {
            return WebSettings.getDefaultUserAgent(TianmuSDK.getInstance().getContext());
        } catch (Exception unused) {
            return d();
        }
    }

    private String d() {
        String str = "";
        try {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                return System.getProperty("http.agent");
            }
            try {
                WebView webView = new WebView(TianmuSDK.getInstance().getContext());
                webView.removeJavascriptInterface("searchBoxJavaBridge_");
                webView.removeJavascriptInterface("accessibility");
                webView.removeJavascriptInterface("accessibilityTraversal");
                webView.getSettings().setSavePassword(false);
                webView.getSettings().setAllowFileAccess(false);
                str = webView.getSettings().getUserAgentString();
                ViewParent parent = webView.getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(webView);
                }
                webView.stopLoading();
                webView.clearView();
                webView.removeAllViews();
                webView.destroy();
                return str;
            } catch (Exception e) {
                e.printStackTrace();
                return System.getProperty("http.agent");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return str;
        }
    }

    public String a() {
        if (TextUtils.isEmpty(this.f10776a)) {
            String str = "SP_CACHE_UA" + j.L().p();
            String c = s0.a().c(str);
            if (TextUtils.isEmpty(c)) {
                String c2 = c();
                try {
                    if (!TextUtils.isEmpty(c2) && !c2.startsWith("Dalvik")) {
                        this.f10776a = c2;
                        s0.a().d(str, c2);
                    }
                } catch (Exception unused) {
                }
            } else {
                this.f10776a = c;
            }
        }
        return this.f10776a;
    }
}
