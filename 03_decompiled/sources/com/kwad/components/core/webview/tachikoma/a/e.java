package com.kwad.components.core.webview.tachikoma.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.bc;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.components.o;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private KsAppDownloadListener aoC;

    @Nullable
    private KsAppDownloadListener aqX;

    @NonNull
    private o ast;
    private com.kwad.sdk.core.webview.b eX;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;

    public e(com.kwad.components.core.e.d.d dVar, com.kwad.sdk.core.webview.b bVar, @NonNull o oVar) {
        this.eX = bVar;
        this.mApkDownloadHelper = dVar;
        this.ast = oVar;
        if (dVar != null) {
            KsAppDownloadListener ksAppDownloadListener = this.aoC;
            if (ksAppDownloadListener != null) {
                dVar.d(ksAppDownloadListener);
                return;
            }
            KsAppDownloadListener yq = yq();
            this.aoC = yq;
            this.mApkDownloadHelper.b(yq);
        }
    }

    private KsAppDownloadListener yq() {
        return new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.core.webview.tachikoma.a.e.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                e.this.a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                e.this.a(5, 1.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                e.this.a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                e.this.a(6, 1.0f);
                if (e.this.aqX != null) {
                    e.this.aqX.onInstalled();
                }
            }

            @Override // com.kwad.sdk.core.download.a.a
            public final void onPaused(int i) {
                e.this.a(3, (i * 1.0f) / 100.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                e.this.a(2, (i * 1.0f) / 100.0f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, float f) {
        bc.a aVar = new bc.a();
        aVar.aqZ = f;
        aVar.status = i;
        aVar.totalBytes = com.kwad.sdk.core.response.b.e.eM(this.eX.getAdTemplate()).totalBytes;
        long j = com.kwad.sdk.core.response.b.e.eM(this.eX.getAdTemplate()).soFarBytes;
        aVar.soFarBytes = j;
        long j2 = aVar.totalBytes;
        if (j2 > 0) {
            aVar.ara = (j * 1.0f) / j2;
        } else {
            aVar.ara = 0.0f;
        }
        this.ast.setDownloadProgress(aVar.toJson().toString());
    }
}
