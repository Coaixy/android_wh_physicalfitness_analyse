package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ac implements com.kwad.sdk.core.webview.c.a {
    private boolean apC;
    private boolean apD;
    private final com.kwad.sdk.core.webview.b ape;
    private boolean apq;
    private Handler apy;

    @Nullable
    private com.kwad.sdk.core.webview.d.a.a fa;

    @Nullable
    private final com.kwad.components.core.e.d.d mApkDownloadHelper;

    public ac(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar, boolean z, boolean z2, boolean z3) {
        this.apC = false;
        this.apD = false;
        this.apq = z;
        this.apy = new Handler(Looper.getMainLooper());
        this.ape = bVar;
        this.mApkDownloadHelper = dVar;
        this.apC = false;
        if (dVar != null) {
            dVar.aI(1);
        }
        this.fa = aVar;
        this.apD = z3;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "convert";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        this.apy.removeCallbacksAndMessages(null);
        this.fa = null;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        if (this.ape.Pl()) {
            cVar.onError(-1, "native adTemplate is null");
            return;
        }
        final com.kwad.sdk.core.webview.d.b.a aVar = new com.kwad.sdk.core.webview.d.b.a();
        try {
            aVar.parseJson(new JSONObject(str));
            aVar.PV = true;
        } catch (JSONException e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
        if (this.ape.baZ) {
            this.apy.post(new com.kwad.sdk.utils.bi() { // from class: com.kwad.components.core.webview.jshandler.ac.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    if (ac.this.ape.bba || aVar.aqt) {
                        ac.this.ape.getAdTemplate();
                        com.kwad.components.core.e.d.a.a(ac.this.ape.ads.getContext(), ac.this.ape.getAdTemplate(), new a.b() { // from class: com.kwad.components.core.webview.jshandler.ac.1.1
                            @Override // com.kwad.components.core.e.d.a.b
                            public final void onAdClicked() {
                                if (ac.this.fa != null) {
                                    ac.this.fa.a(aVar);
                                }
                            }
                        }, ac.this.mApkDownloadHelper, aVar.aqt, ac.this.apq, ac.this.apC, ac.this.apD);
                    }
                }
            });
        } else if (this.fa != null) {
            this.apy.post(new com.kwad.sdk.utils.bi() { // from class: com.kwad.components.core.webview.jshandler.ac.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    if (ac.this.fa != null) {
                        ac.this.fa.a(aVar);
                    }
                }
            });
        }
        cVar.b(null);
    }

    public ac(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar) {
        this(bVar, dVar, aVar, false, false, false);
    }

    public ac(@NonNull com.kwad.sdk.core.webview.b bVar, @Nullable com.kwad.components.core.e.d.d dVar, @Nullable com.kwad.sdk.core.webview.d.a.a aVar, byte b) {
        this(bVar, dVar, aVar, false, false, false);
    }
}
