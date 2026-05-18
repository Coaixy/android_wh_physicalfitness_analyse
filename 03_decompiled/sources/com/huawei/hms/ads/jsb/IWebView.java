package com.huawei.hms.ads.jsb;

import android.content.Context;
import android.webkit.ValueCallback;
import com.huawei.hms.ads.jsb.annotations.OuterVisible;

@OuterVisible
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface IWebView {
    void addJavascriptInterface(Object obj, String str);

    void evaluateJavascript(String str, ValueCallback<String> valueCallback);

    Context getContext();

    String getUrl();

    void loadUrl(String str);

    void removeJavascriptInterface(String str);
}
