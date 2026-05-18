package com.kwad.components.core.webview.jsPublicBridge;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.Keep;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.core.webview.c.a;
import com.kwad.sdk.core.webview.c.b;
import com.kwad.sdk.core.webview.c.d;
import com.kwad.sdk.core.webview.c.e;
import com.kwad.sdk.core.webview.c.f;
import com.kwad.sdk.utils.ce;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KSAdPublicJSBridge {
    private WebView acz;
    private final Map<String, a> anP = new ConcurrentHashMap(32);
    private a anQ = new d();
    private boolean anR;

    public KSAdPublicJSBridge(WebView webView) {
        this.acz = webView;
        yo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2) {
        if (this.anR) {
            c.d("KSAdPublicJSBridge", "callJS after destroy jsInterface, " + str2);
        } else {
            if (TextUtils.isEmpty(str)) {
                c.d("KSAdPublicJSBridge", "callJS callback is empty");
                return;
            }
            c.d("KSAdPublicJSBridge", "callJS callback:+ " + str + "--params: " + str2);
            WebView webView = this.acz;
            if (webView == null) {
                return;
            }
            ce.a(webView, str, str2);
        }
    }

    private void yo() {
        a(new com.kwad.components.core.webview.jsPublicBridge.a.a());
    }

    @JavascriptInterface
    @Keep
    public void callAdBridge(String str) {
        c.d("KSAdPublicJSBridge", "callAdBridge ==" + str);
        try {
            final b bVar = new b();
            bVar.parseJson(new JSONObject(str));
            a aVar = this.anP.get(bVar.bbZ);
            if (aVar == null) {
                aVar = this.anQ;
            }
            WebView webView = this.acz;
            if (webView != null && (webView instanceof KsAdWebView)) {
                KsAdWebView ksAdWebView = (KsAdWebView) webView;
                com.kwad.sdk.core.webview.b.c.b.a(ksAdWebView.getLoadUrl(), ksAdWebView.getUniqueId(), bVar.bbZ, bVar.data);
            }
            if (aVar != null) {
                aVar.a(bVar.data, !TextUtils.isEmpty(bVar.bca) ? new com.kwad.sdk.core.webview.c.c() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdPublicJSBridge.1
                    @Override // com.kwad.sdk.core.webview.c.c
                    public final void b(com.kwad.sdk.core.b bVar2) {
                        KSAdPublicJSBridge.this.p(bVar.bca, new f(bVar2).toJson().toString());
                    }

                    @Override // com.kwad.sdk.core.webview.c.c
                    public final void onError(int i, String str2) {
                        KSAdPublicJSBridge.this.p(bVar.bca, new e(i, str2).toJson().toString());
                    }
                } : new com.kwad.sdk.core.webview.c.c() { // from class: com.kwad.components.core.webview.jsPublicBridge.KSAdPublicJSBridge.2
                    @Override // com.kwad.sdk.core.webview.c.c
                    public final void b(com.kwad.sdk.core.b bVar2) {
                    }

                    @Override // com.kwad.sdk.core.webview.c.c
                    public final void onError(int i, String str2) {
                    }
                });
            } else {
                c.e("KSAdPublicJSBridge", "bridgeHandler is null");
            }
        } catch (JSONException e) {
            c.printStackTraceOnly(e);
        }
    }

    public final void destroy() {
        c.i("KSAdPublicJSBridge", "destroy jsInterface");
        Iterator<Map.Entry<String, a>> it = this.anP.entrySet().iterator();
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (value != null) {
                value.onDestroy();
            }
        }
        this.anR = true;
    }

    private void a(a aVar) {
        if (TextUtils.isEmpty(aVar.getKey())) {
            c.e("KSAdPublicJSBridge", "handler and handler'key cannot be null");
            return;
        }
        if (this.anP.containsKey(aVar.getKey())) {
            c.e("KSAdPublicJSBridge", "cannot register handler again, handler: " + aVar.getKey());
        }
        this.anP.put(aVar.getKey(), aVar);
    }
}
