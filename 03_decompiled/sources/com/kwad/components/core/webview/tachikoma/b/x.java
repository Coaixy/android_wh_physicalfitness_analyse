package com.kwad.components.core.webview.tachikoma.b;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class x implements com.kwad.sdk.core.webview.c.a {
    private OfflineOnAudioConflictListener Ci = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.core.webview.tachikoma.b.x.1
        @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
        public final void onAudioBeOccupied() {
            x.this.bZ(2);
        }

        @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
        public final void onAudioBeReleased() {
            x.this.bZ(3);
        }
    };
    private com.kwad.sdk.core.webview.c.c apz;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public boolean atx;
        public int aty;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bZ(int i) {
        a aVar = new a();
        aVar.atx = com.kwad.components.core.t.a.aN(ServiceProvider.getContext()).wC();
        aVar.aty = i;
        com.kwad.sdk.core.webview.c.c cVar = this.apz;
        if (cVar != null) {
            cVar.b(aVar);
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "registerAudioFocusListener";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        com.kwad.components.core.t.a.aN(ServiceProvider.getContext()).b(this.Ci);
        this.apz = null;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        this.apz = cVar;
        com.kwad.components.core.t.a.aN(ServiceProvider.getContext()).a(this.Ci);
        bZ(1);
    }
}
