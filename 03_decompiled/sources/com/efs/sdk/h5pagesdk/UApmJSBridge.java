package com.efs.sdk.h5pagesdk;

import android.webkit.JavascriptInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UApmJSBridge {
    @JavascriptInterface
    public String getLaunchOptionsSync() {
        if (H5Manager.getH5ConfigMananger() == null) {
            boolean z = H5Manager.isDebug;
            return "";
        }
        String generateLaunchOptions = H5Manager.getH5ConfigMananger().generateLaunchOptions();
        boolean z2 = H5Manager.isDebug;
        return generateLaunchOptions;
    }

    @JavascriptInterface
    public void sendData(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    boolean z = H5Manager.isDebug;
                    if (H5Manager.getH5ConfigMananger() != null) {
                        H5Manager.getH5ConfigMananger().sendData(str);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
