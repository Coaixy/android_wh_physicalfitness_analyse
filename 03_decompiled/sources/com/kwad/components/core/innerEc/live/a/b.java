package com.kwad.components.core.innerEc.live.a;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b implements com.kwad.sdk.core.webview.c.a {
    private final a Te;

    public interface a {
        void aJ(boolean z);
    }

    public b(a aVar) {
        this.Te = aVar;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        boolean z;
        if (this.Te != null) {
            try {
                z = new JSONObject(str).optBoolean("isHide");
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
                z = false;
            }
            this.Te.aJ(z);
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "explainCardHide";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }
}
