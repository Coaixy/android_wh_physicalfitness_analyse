package com.kwad.components.core.webview.jshandler;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.e.d.a;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m implements com.kwad.sdk.core.webview.c.a {
    private com.kwad.components.core.e.d.d Qd;
    private KsAppDownloadListener aoC;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private com.kwad.sdk.core.webview.c.c qH;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public String apc;
        public String packageName;
    }

    @KsJson
    public static class b extends com.kwad.sdk.core.response.a.a {
        public int apd;
        public int progress;
        public long soFarBytes;
        public int status;
        public long totalBytes;
    }

    public m(Context context, AdTemplate adTemplate) {
        this.mContext = context;
        this.mAdTemplate = adTemplate;
    }

    private synchronized void q(String str, String str2) {
        this.Qd = new com.kwad.components.core.e.d.d(this.mAdTemplate, null, str, str2);
        if (this.aoC == null) {
            KsAppDownloadListener yq = yq();
            this.aoC = yq;
            this.Qd.b(yq);
        }
    }

    private static boolean r(String str, String str2) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(int i, int i2) {
        if (this.qH != null) {
            b bVar = new b();
            bVar.status = i;
            bVar.progress = i2;
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate != null) {
                bVar.totalBytes = com.kwad.sdk.core.response.b.e.eM(adTemplate).totalBytes;
                long j = com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate).soFarBytes;
                bVar.soFarBytes = j;
                long j2 = bVar.totalBytes;
                if (j2 > 0) {
                    bVar.apd = (int) ((j * 100.0f) / j2);
                } else {
                    bVar.apd = 0;
                }
            }
            this.qH.b(bVar);
        }
    }

    private KsAppDownloadListener yq() {
        return new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.core.webview.jshandler.m.1
            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                m.this.s(0, 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                m.this.s(8, 100);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                m.this.s(0, 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                m.this.s(12, 100);
            }

            @Override // com.kwad.sdk.core.download.a.a
            public final void onPaused(int i) {
                m.this.s(4, i);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                if (i == 0) {
                    m.this.s(1, 0);
                } else {
                    m.this.s(2, i);
                }
            }
        };
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "installAppForDownload";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        this.qH = null;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        this.qH = cVar;
        a aVar = new a();
        try {
            aVar.parseJson(new JSONObject(str));
            if (r(aVar.apc, aVar.packageName)) {
                cVar.onError(-1, "param is empty");
                return;
            }
            if (this.Qd == null) {
                q(aVar.apc, aVar.packageName);
            }
            a.C0705a av = new a.C0705a(this.mContext).as(true).at(false).aF(this.mAdTemplate).av(false);
            if (this.Qd.w(av)) {
                return;
            }
            this.Qd.d(this.aoC);
            this.Qd.v(av);
        } catch (Exception unused) {
            cVar.onError(-1, "data parse error");
        }
    }
}
