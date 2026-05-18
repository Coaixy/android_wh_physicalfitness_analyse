package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ap implements com.kwad.sdk.core.webview.c.a {
    private final com.kwad.sdk.core.webview.b eX;

    @KsJson
    public static final class a extends com.kwad.sdk.core.response.a.a {
        public String aqu;
    }

    @KsJson
    public static final class b extends com.kwad.sdk.core.response.a.a {
        public double aqB;
        public double aqC;
        public long soFarBytes;
        public int status;
        public long totalBytes;
    }

    private KsAppDownloadListener bF(String str) {
        return new com.kwad.sdk.core.download.a.a(str) { // from class: com.kwad.components.core.webview.jshandler.ap.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                if (ap.this.eX.baY != null) {
                    ap.this.a(1, 0.0f, ap.this.eX.baY.hQ(qa()));
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                if (ap.this.eX.baY != null) {
                    ap.this.a(5, 1.0f, ap.this.eX.baY.hQ(qa()));
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                if (ap.this.eX.baY != null) {
                    ap.this.a(1, 0.0f, ap.this.eX.baY.hQ(qa()));
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                if (ap.this.eX.baY != null) {
                    ap.this.a(6, 1.0f, ap.this.eX.baY.hQ(qa()));
                }
            }

            @Override // com.kwad.sdk.core.download.a.a
            public final void onPaused(int i) {
                if (ap.this.eX.baY != null) {
                    ap.this.a(3, (i * 1.0f) / 100.0f, ap.this.eX.baY.hQ(qa()));
                }
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                if (ap.this.eX.baY != null) {
                    ap.this.a(2, (i * 1.0f) / 100.0f, ap.this.eX.baY.hQ(qa()));
                }
            }
        };
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "registerProgressListener";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        com.kwad.sdk.utils.ap apVar = this.eX.baY;
        if (apVar != null) {
            apVar.release();
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        a aVar = new a();
        AdTemplate adTemplate = new AdTemplate();
        try {
            aVar.parseJson(new JSONObject(str));
            adTemplate.parseJson(new JSONObject(aVar.aqu));
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            adTemplate = null;
        }
        if (adTemplate == null || !com.kwad.sdk.core.response.b.e.eE(adTemplate) || this.eX.baY == null) {
            return;
        }
        com.kwad.components.core.e.d.d dVar = new com.kwad.components.core.e.d.d(adTemplate);
        String qa = dVar.qa();
        dVar.b(bF(qa));
        this.eX.baY.a(qa, dVar);
        this.eX.baY.b(qa, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, float f, com.kwad.sdk.core.webview.c.c cVar) {
        if (cVar != null) {
            b bVar = new b();
            bVar.aqB = f;
            bVar.status = i;
            bVar.totalBytes = com.kwad.sdk.core.response.b.e.eM(this.eX.getAdTemplate()).totalBytes;
            long j = com.kwad.sdk.core.response.b.e.eM(this.eX.getAdTemplate()).soFarBytes;
            bVar.soFarBytes = j;
            long j2 = bVar.totalBytes;
            if (j2 > 0) {
                bVar.aqC = (j * 1.0d) / j2;
            } else {
                bVar.aqC = 0.0d;
            }
            cVar.b(bVar);
        }
    }
}
