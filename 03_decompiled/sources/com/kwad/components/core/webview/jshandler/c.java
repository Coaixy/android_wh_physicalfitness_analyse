package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c implements com.kwad.sdk.core.webview.c.a {

    @Nullable
    private com.kwad.sdk.core.webview.c.c aoS;
    private com.kwad.components.core.proxy.launchdialog.b aoT = yr();
    private final com.kwad.sdk.core.webview.b eX;

    public static final class a implements com.kwad.sdk.core.b {
        String ON;
        int status;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(@Nullable JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            com.kwad.sdk.utils.ac.putValue(jSONObject, "status", this.status);
            com.kwad.sdk.utils.ac.putValue(jSONObject, "creativeId", this.ON);
            return jSONObject;
        }
    }

    public c(com.kwad.sdk.core.webview.b bVar) {
        this.eX = bVar;
        com.kwad.components.core.proxy.launchdialog.e.vI().a(this.aoT);
    }

    private com.kwad.components.core.proxy.launchdialog.b yr() {
        return new com.kwad.components.core.proxy.launchdialog.b() { // from class: com.kwad.components.core.webview.jshandler.c.1
            @Override // com.kwad.components.core.proxy.launchdialog.b
            public final void b(long j, int i) {
                try {
                    String valueOf = String.valueOf(j);
                    AdTemplate dS = c.this.eX.dS(valueOf);
                    if (c.this.aoS == null || dS == null) {
                        return;
                    }
                    a aVar = new a();
                    aVar.status = i;
                    aVar.ON = valueOf;
                    c.this.aoS.b(aVar);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "dpInterceptPopupListener";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        this.aoS = null;
        com.kwad.components.core.proxy.launchdialog.e.vI().b(this.aoT);
        this.aoT = null;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        this.aoS = cVar;
    }
}
