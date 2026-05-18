package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ad implements com.kwad.sdk.core.webview.c.a {
    private a apG;
    private final com.kwad.sdk.core.webview.b ape;
    private Handler iS = new Handler(Looper.getMainLooper());

    public interface a {
        void cK();
    }

    public ad(com.kwad.sdk.core.webview.b bVar, a aVar) {
        this.ape = bVar;
        this.apG = aVar;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "dislike";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        this.iS.removeCallbacksAndMessages(null);
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        this.iS.post(new com.kwad.sdk.utils.bi() { // from class: com.kwad.components.core.webview.jshandler.ad.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                ad.this.apG.cK();
            }
        });
        cVar.b(null);
    }
}
