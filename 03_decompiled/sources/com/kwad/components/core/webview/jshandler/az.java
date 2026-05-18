package com.kwad.components.core.webview.jshandler;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.openalliance.ad.inter.data.AdEventType;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class az extends com.kwad.components.core.webview.tachikoma.b.w {
    private boolean aqQ;

    public static final class a implements com.kwad.sdk.core.b {
        private String aqR;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(@Nullable JSONObject jSONObject) {
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            com.kwad.sdk.utils.ac.putValue(jSONObject, "lifeStatus", this.aqR);
            return jSONObject;
        }
    }

    public az() {
        this(false);
    }

    private void aE(String str) {
        a aVar = new a();
        aVar.aqR = str;
        a(aVar);
    }

    @Override // com.kwad.components.core.webview.tachikoma.b.w
    public final void a(com.kwad.sdk.core.b bVar) {
        if (!this.aqQ) {
            super.a(bVar);
            return;
        }
        com.kwad.sdk.core.webview.c.c cVar = this.ats;
        if (cVar != null) {
            cVar.b(bVar);
        } else {
            this.att.add(bVar);
        }
    }

    public final void bm(boolean z) {
        this.aqQ = true;
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "registerLifecycleListener";
    }

    public final void yA() {
        aE("pageVisiable");
    }

    public final void yB() {
        aE("pageInvisiable");
    }

    public final void yw() {
        aE(AdEventType.SHOW_START);
    }

    public final void yx() {
        aE("showEnd");
    }

    public final void yy() {
        aE("hideStart");
    }

    public final void yz() {
        aE("hideEnd");
    }

    private az(boolean z) {
        this.aqQ = false;
    }
}
