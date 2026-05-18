package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class y implements com.kwad.sdk.core.webview.c.a {
    private List<AdTemplate> apo;
    private com.kwad.sdk.core.webview.b eX;
    private b rW;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public long creativeId = -1;
        public int adStyle = -1;
    }

    public interface b {
        void W(AdTemplate adTemplate);
    }

    public y(List<AdTemplate> list) {
        this.apo = list;
    }

    private List<AdTemplate> ys() {
        List<AdTemplate> list = this.apo;
        if (list != null) {
            return list;
        }
        com.kwad.sdk.core.webview.b bVar = this.eX;
        if (bVar != null) {
            return bVar.Pk();
        }
        return null;
    }

    public final void a(b bVar) {
        this.rW = bVar;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "adImpression";
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void onDestroy() {
    }

    @Override // com.kwad.sdk.core.webview.c.a
    public final void a(String str, @NonNull com.kwad.sdk.core.webview.c.c cVar) {
        try {
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            AdTemplate a2 = com.kwad.sdk.core.response.b.e.a(ys(), aVar.creativeId, aVar.adStyle);
            b bVar = this.rW;
            if (bVar != null) {
                bVar.W(a2);
            }
        } catch (JSONException unused) {
        }
    }

    public y(com.kwad.sdk.core.webview.b bVar) {
        this.eX = bVar;
    }
}
