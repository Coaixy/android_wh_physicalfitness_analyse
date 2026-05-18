package com.byazt.hd;

import android.annotation.TargetApi;
import android.os.Looper;
import android.webkit.WebView;
import com.zjwh.android_wh_physicalfitness.view.jsbridge.BridgeUtil;

@com.byazt.od.st(st = {0, 1, 874, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class t {
    public static final st st = new ix();

    @com.byazt.od.st(st = {0, 1, 874, 1896})
    @TargetApi(19)
    public static class ix extends st {
        private ix() {
            super();
        }

        @Override // com.byazt.hd.t.st
        public void st(final WebView webView, final String str) {
            if (webView == null) {
                return;
            }
            t.ix(new Runnable() { // from class: com.byazt.hd.t.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    String str2 = str;
                    if (str2 != null && str2.startsWith(BridgeUtil.JAVASCRIPT_STR)) {
                        try {
                            webView.evaluateJavascript(str, null);
                            return;
                        } catch (Throwable th) {
                            boolean z = th instanceof IllegalStateException;
                        }
                    }
                    try {
                        webView.loadUrl(str);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    @com.byazt.od.st(st = {0, 1, 874, 1038})
    public static class st {
        private st() {
        }

        public void st(final WebView webView, final String str) {
            if (webView == null) {
                return;
            }
            t.ix(new Runnable() { // from class: com.byazt.hd.t.st.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        webView.loadUrl(str);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            lg.ix().post(runnable);
        }
    }

    @Deprecated
    public static void st(WebView webView, String str) {
        st.st(webView, str);
    }

    public static void st(com.byazt.pn.l lVar, String str) {
        st.st(lVar.getWebView(), str);
    }
}
