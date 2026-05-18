package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bh implements com.kwad.sdk.core.webview.c.a {
    private a arh;

    public interface a {
        void yf();
    }

    public bh(a aVar) {
        this.arh = aVar;
    }

    private void yC() {
        if (com.kwad.components.core.e.c.b.ps()) {
            return;
        }
        by.runOnUiThread(new com.kwad.sdk.utils.bi() { // from class: com.kwad.components.core.webview.jshandler.bh.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (bh.this.arh != null) {
                    bh.this.arh.yf();
                }
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "showDownloadTips";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        yC();
    }
}
