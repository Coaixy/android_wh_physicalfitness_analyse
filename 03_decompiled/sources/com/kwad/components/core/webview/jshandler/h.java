package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h implements com.kwad.sdk.core.webview.c.a {
    private int Hj;
    private com.kwad.sdk.core.webview.c.c aoS;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public int loadType;
    }

    public h(int i) {
        this.Hj = i;
    }

    private void bS(int i) {
        if (this.aoS == null) {
            return;
        }
        a aVar = new a();
        aVar.loadType = i;
        this.aoS.b(aVar);
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        this.aoS = cVar;
        bS(this.Hj);
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "getLoadInfo";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        this.aoS = null;
    }
}
