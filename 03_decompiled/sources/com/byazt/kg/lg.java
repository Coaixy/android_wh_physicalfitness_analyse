package com.byazt.kg;

import android.os.Build;

@com.byazt.od.st(st = {0, 1, 152, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    private static void ix(com.byazt.pn.l lVar) {
        try {
            lVar.removeJavascriptInterface("searchBoxJavaBridge_");
            lVar.removeJavascriptInterface("accessibility");
            lVar.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th) {
            mi.st("WebViewSettings", "removeJavascriptInterfacesSafe error", th);
        }
    }

    public static void st(com.byazt.pn.l lVar) {
        ix(lVar);
        try {
            lVar.setJavaScriptEnabled(true);
            lVar.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th) {
            mi.st("WebViewSettings", "setJavaScriptEnabled error", th);
        }
        try {
            lVar.setSupportZoom(false);
        } catch (Throwable th2) {
            mi.st("WebViewSettings", "setSupportZoom error", th2);
        }
        lVar.setLoadWithOverviewMode(true);
        lVar.setUseWideViewPort(true);
        lVar.setDomStorageEnabled(true);
        lVar.setAllowFileAccess(false);
        lVar.setBlockNetworkImage(false);
        lVar.setDisplayZoomControls(false);
        int i = Build.VERSION.SDK_INT;
        lVar.setAllowFileAccessFromFileURLs(false);
        lVar.setAllowUniversalAccessFromFileURLs(false);
        lVar.setSavePassword(false);
        boolean z = i >= 28;
        try {
        } catch (Throwable th3) {
            mi.st("WebViewSettings", "setLayerType error", th3);
        }
        if (z) {
            if (z) {
                lVar.setLayerType(2, null);
            }
            lVar.setMixedContentMode(0);
        }
        lVar.setLayerType(0, null);
        lVar.setMixedContentMode(0);
    }
}
