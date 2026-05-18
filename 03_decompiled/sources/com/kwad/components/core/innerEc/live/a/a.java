package com.kwad.components.core.innerEc.live.a;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.utils.ac;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.kwad.sdk.core.webview.c.a {

    @KsJson
    /* renamed from: com.kwad.components.core.innerEc.live.a.a$a, reason: collision with other inner class name */
    public static final class C0712a extends com.kwad.sdk.core.response.a.a implements com.kwad.sdk.core.b {
        public String Td;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        try {
            Map<String, String> qV = com.kwad.components.core.innerEc.f.qV();
            C0712a c0712a = new C0712a();
            if (qV == null) {
                c0712a.Td = "";
            } else {
                c0712a.Td = ac.parseMap2JSON(qV).toString();
            }
            cVar.b(c0712a);
        } catch (Exception e) {
            cVar.onError(-1, e.getMessage());
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "getMerchantCookie";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }
}
