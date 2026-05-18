package com.kwad.components.offline.e.a;

import com.kwad.components.offline.api.tk.jsbridge.IOfflineCompoCallBackFunction;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.kwad.sdk.core.webview.c.c {
    private final IOfflineCompoCallBackFunction axD;

    public a(IOfflineCompoCallBackFunction iOfflineCompoCallBackFunction) {
        this.axD = iOfflineCompoCallBackFunction;
    }

    @Override // com.kwad.sdk.core.webview.c.c
    public final void b(final com.kwad.sdk.core.b bVar) {
        if (com.kwad.sdk.core.config.e.JI()) {
            GlobalThreadPools.NY().submit(new Runnable() { // from class: com.kwad.components.offline.e.a.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    final String jSONObject = new com.kwad.sdk.core.webview.c.f(bVar).toJson().toString();
                    by.runOnUiThread(new Runnable() { // from class: com.kwad.components.offline.e.a.a.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (a.this.axD != null) {
                                a.this.axD.onSuccess(jSONObject);
                            }
                        }
                    });
                }
            });
            return;
        }
        String jSONObject = new com.kwad.sdk.core.webview.c.f(bVar).toJson().toString();
        IOfflineCompoCallBackFunction iOfflineCompoCallBackFunction = this.axD;
        if (iOfflineCompoCallBackFunction != null) {
            iOfflineCompoCallBackFunction.onSuccess(jSONObject);
        }
    }

    @Override // com.kwad.sdk.core.webview.c.c
    public final void onError(int i, String str) {
        String jSONObject = new com.kwad.sdk.core.webview.c.e(i, str).toJson().toString();
        IOfflineCompoCallBackFunction iOfflineCompoCallBackFunction = this.axD;
        if (iOfflineCompoCallBackFunction != null) {
            iOfflineCompoCallBackFunction.onError(jSONObject);
        }
    }
}
