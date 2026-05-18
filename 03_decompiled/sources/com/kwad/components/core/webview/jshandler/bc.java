package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.NetworkMonitor;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bc implements com.kwad.sdk.core.webview.c.a {

    @Nullable
    private KsAppDownloadListener aoC;

    @Nullable
    private com.kwad.sdk.core.webview.c.c aoS;

    @Nullable
    private KsAppDownloadListener aqX;
    private final com.kwad.sdk.core.webview.b eX;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;

    public static final class a implements com.kwad.sdk.core.b {
        public float aqZ;
        public float ara;
        public long creativeId;
        public long soFarBytes;
        public int status;
        public long totalBytes;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(@Nullable JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            com.kwad.sdk.utils.ac.putValue(jSONObject, NotificationCompat.CATEGORY_PROGRESS, this.aqZ);
            com.kwad.sdk.utils.ac.putValue(jSONObject, "status", this.status);
            com.kwad.sdk.utils.ac.putValue(jSONObject, "totalBytes", this.totalBytes);
            com.kwad.sdk.utils.ac.putValue(jSONObject, "soFarBytes", this.soFarBytes);
            com.kwad.sdk.utils.ac.putValue(jSONObject, "realProgress", this.ara);
            com.kwad.sdk.utils.ac.putValue(jSONObject, "creativeId", this.creativeId);
            return jSONObject;
        }
    }

    public bc(com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar) {
        this.eX = bVar;
        this.mApkDownloadHelper = dVar;
    }

    private KsAppDownloadListener yq() {
        return new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.core.webview.jshandler.bc.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                bc.this.a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                bc.this.a(5, 1.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                bc.this.a(1, 0.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                bc.this.a(6, 1.0f);
                if (bc.this.aqX != null) {
                    bc.this.aqX.onInstalled();
                }
            }

            @Override // com.kwad.sdk.core.download.a.a
            public final void onPaused(int i) {
                bc.this.a(3, (i * 1.0f) / 100.0f);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                bc.this.a(2, (i * 1.0f) / 100.0f);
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
        KsAppDownloadListener ksAppDownloadListener;
        this.aoS = null;
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar == null || (ksAppDownloadListener = this.aoC) == null) {
            return;
        }
        dVar.c(ksAppDownloadListener);
        this.aoC = null;
    }

    public final void setApkDownloadHelper(com.kwad.components.core.e.d.d dVar) {
        this.mApkDownloadHelper.qo();
        com.kwad.sdk.core.download.b.Lt().a(this.mApkDownloadHelper);
        if (com.kwad.sdk.core.config.e.JX()) {
            NetworkMonitor.getInstance().a(this.mApkDownloadHelper);
        }
        this.mApkDownloadHelper = dVar;
        KsAppDownloadListener yq = yq();
        this.aoC = yq;
        this.mApkDownloadHelper.b(yq);
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        if (this.eX.Pl()) {
            cVar.onError(-1, "native photo is null");
            return;
        }
        this.aoS = cVar;
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            KsAppDownloadListener ksAppDownloadListener = this.aoC;
            if (ksAppDownloadListener == null) {
                KsAppDownloadListener yq = yq();
                this.aoC = yq;
                this.mApkDownloadHelper.b(yq);
                return;
            }
            dVar.d(ksAppDownloadListener);
        }
    }

    public bc(com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable KsAppDownloadListener ksAppDownloadListener) {
        this.eX = bVar;
        this.mApkDownloadHelper = dVar;
        this.aqX = ksAppDownloadListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, float f) {
        if (this.aoS != null) {
            a aVar = new a();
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
            this.aoS.b(aVar);
        }
    }
}
