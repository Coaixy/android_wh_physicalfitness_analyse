package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bi implements com.kwad.sdk.core.webview.c.a {
    private final a arj;
    private com.kwad.sdk.core.webview.c.c qH;

    public interface a {
        void uA();
    }

    public bi(a aVar) {
        this.arj = aVar;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        this.qH = cVar;
        a aVar = this.arj;
        if (aVar != null) {
            aVar.uA();
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "unregisterBackClickListener";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        this.qH = null;
    }
}
