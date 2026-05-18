package com.tianmu.apilib.utils;

import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.s0;
import com.tianmu.c.p.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {
    private static h c;

    /* renamed from: a, reason: collision with root package name */
    private volatile String f10332a;
    private volatile boolean b;

    public static h b() {
        if (c == null) {
            synchronized (h.class) {
                try {
                    if (c == null) {
                        c = new h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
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
        if (TextUtils.isEmpty(this.f10332a)) {
            String str = "SP_CACHE_UA" + j.L().p();
            String c2 = s0.a().c(str);
            if (TextUtils.isEmpty(c2)) {
                String c3 = c();
                try {
                    if (!TextUtils.isEmpty(c3) && !c3.startsWith("Dalvik")) {
                        this.f10332a = c3;
                        s0.a().d(str, c3);
                    }
                } catch (Exception unused) {
                }
            } else {
                this.f10332a = c2;
            }
        }
        return this.f10332a;
    }

    public void a(String str) {
        if (this.b || TextUtils.isEmpty(str) || str.startsWith("Dalvik")) {
            return;
        }
        this.b = true;
        this.f10332a = str;
    }
}
