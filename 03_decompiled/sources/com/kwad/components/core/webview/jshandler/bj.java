package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class bj implements com.kwad.sdk.core.webview.c.a {
    private static Handler aro;
    private com.kwad.components.core.e.d.d Qd;
    private com.kwad.sdk.core.webview.b arn;
    private b arp;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public int mO;
    }

    public interface b {
        @MainThread
        void ae(int i);
    }

    public bj(com.kwad.sdk.core.webview.b bVar, com.kwad.components.core.e.d.d dVar, b bVar2) {
        this.arn = bVar;
        this.Qd = dVar;
        this.arp = bVar2;
        if (aro == null) {
            aro = new Handler(Looper.getMainLooper());
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "playableConvert";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            final int i = aVar.mO;
            aro.post(new com.kwad.sdk.utils.bi() { // from class: com.kwad.components.core.webview.jshandler.bj.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    if (bj.this.arp != null) {
                        bj.this.arp.ae(i);
                    }
                }
            });
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }
}
