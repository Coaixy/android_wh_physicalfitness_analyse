package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.playable.PlayableSource;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j implements com.kwad.sdk.core.webview.c.a {
    private com.kwad.sdk.core.webview.c.c aoS;
    private p aoW;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public String aoX;

        public final String getTarget() {
            return this.aoX;
        }
    }

    @KsJson
    public static class b extends com.kwad.sdk.core.response.a.a {
        public int aaw;
        public int aoY;
        public int aoZ;
        public String apa;
        public int convertCount;
    }

    public j(p pVar) {
        this.aoW = pVar;
    }

    public final void S(long j) {
        b bVar = new b();
        bVar.apa = Long.toString(j);
        a(bVar);
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        this.aoS = cVar;
        try {
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            String target = aVar.getTarget();
            p pVar = this.aoW;
            if (pVar != null) {
                pVar.a(this, target);
            }
        } catch (Exception unused) {
        }
    }

    public final void bS(int i) {
        b bVar = new b();
        bVar.aaw = i;
        a(bVar);
    }

    public final void bT(int i) {
        b bVar = new b();
        bVar.convertCount = i;
        a(bVar);
    }

    public final void bk(boolean z) {
        b bVar = new b();
        bVar.aoZ = z ? 1 : 0;
        a(bVar);
    }

    public final void f(PlayableSource playableSource) {
        if (playableSource == null) {
            return;
        }
        b bVar = new b();
        bVar.aoY = playableSource.getCode();
        a(bVar);
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "getNativeData";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
        this.aoS = null;
    }

    public final void a(com.kwad.sdk.core.response.a.a aVar) {
        com.kwad.sdk.core.webview.c.c cVar = this.aoS;
        if (cVar == null || aVar == null) {
            return;
        }
        cVar.b(aVar);
    }
}
