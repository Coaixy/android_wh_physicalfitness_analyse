package com.kwad.components.core.webview.jshandler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class q implements com.kwad.sdk.core.webview.c.a {
    private BroadcastReceiver apf;
    private com.kwad.sdk.core.webview.c.c qH;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public String message;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "onMessage";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        try {
            if (this.apf != null) {
                com.kwad.sdk.utils.af.di(ServiceProvider.getContext()).unregisterReceiver(this.apf);
                this.apf = null;
            }
        } catch (Throwable th) {
            com.kwad.sdk.crash.b.u(th);
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        this.qH = cVar;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ksad_webView_local_broadcast");
        try {
            if (this.apf != null) {
                com.kwad.sdk.utils.af.di(ServiceProvider.getContext()).unregisterReceiver(this.apf);
                this.apf = null;
            }
            this.apf = new BroadcastReceiver() { // from class: com.kwad.components.core.webview.jshandler.q.1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    String stringExtra = intent.getStringExtra("data");
                    if (TextUtils.isEmpty(stringExtra)) {
                        return;
                    }
                    a aVar = new a();
                    aVar.message = stringExtra;
                    q.this.qH.b(aVar);
                }
            };
            com.kwad.sdk.utils.af.di(ServiceProvider.getContext()).a(this.apf, intentFilter);
        } catch (Throwable th) {
            com.kwad.sdk.crash.b.u(th);
        }
        cVar.b(null);
    }
}
