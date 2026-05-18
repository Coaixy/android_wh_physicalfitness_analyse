package com.kwad.components.core.innerEc.live.a;

import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.webview.tachikoma.b.w;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends w {

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public boolean Tg;

        public static a rv() {
            return new a();
        }

        public final a aK(boolean z) {
            this.Tg = true;
            return this;
        }
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "registerLiveEndListener";
    }
}
