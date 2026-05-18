package com.kwad.components.core.innerEc.live.a;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class n implements com.kwad.sdk.core.webview.c.a {
    private final a Tm;

    public interface a {
        void rw();
    }

    public n(a aVar) {
        this.Tm = aVar;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        a aVar = this.Tm;
        if (aVar != null) {
            aVar.rw();
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "showSoftInput";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }
}
