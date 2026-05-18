package com.kwad.components.ad.reward.k;

import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e implements com.kwad.sdk.core.webview.c.a {
    private a Bw;

    public interface a {
        void kn();
    }

    public final void a(a aVar) {
        this.Bw = aVar;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "clickGift";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        this.Bw = null;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        a aVar = this.Bw;
        if (aVar != null) {
            aVar.kn();
        }
    }
}
