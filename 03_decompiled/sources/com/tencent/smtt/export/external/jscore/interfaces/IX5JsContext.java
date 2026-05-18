package com.tencent.smtt.export.external.jscore.interfaces;

import android.webkit.ValueCallback;
import java.net.URL;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public interface IX5JsContext {
    void addJavascriptInterface(Object obj, String str);

    void destroy();

    void evaluateJavascript(String str, ValueCallback<String> valueCallback, URL url);

    IX5JsValue evaluateScript(String str, URL url);

    void evaluateScriptAsync(String str, ValueCallback<IX5JsValue> valueCallback, URL url);

    byte[] getNativeBuffer(int i);

    int getNativeBufferId();

    void removeJavascriptInterface(String str);

    void setExceptionHandler(ValueCallback<IX5JsError> valueCallback);

    void setName(String str);

    int setNativeBuffer(int i, byte[] bArr);

    void setPerContextData(Object obj);

    void stealValueFromOtherCtx(String str, IX5JsContext iX5JsContext, String str2);
}
