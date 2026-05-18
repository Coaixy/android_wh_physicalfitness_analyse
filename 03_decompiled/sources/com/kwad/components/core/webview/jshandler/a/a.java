package com.kwad.components.core.webview.jshandler.a;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.core.webview.jshandler.e {

    @KsJson
    /* renamed from: com.kwad.components.core.webview.jshandler.a.a$a, reason: collision with other inner class name */
    public static class C0742a extends com.kwad.sdk.core.response.a.a {
        public String ars;
    }

    @Override // com.kwad.components.core.webview.jshandler.e
    public final String bA(String str) {
        try {
            C0742a c0742a = new C0742a();
            c0742a.parseJson(new JSONObject(str));
            return c0742a.ars;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.e, com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "checkAppInstalled";
    }
}
