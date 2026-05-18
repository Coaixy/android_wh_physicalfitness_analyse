package com.kwad.components.core.innerEc.live.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.kwad.components.core.webview.tachikoma.b.w;
import com.kwad.sdk.utils.ac;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p extends w {

    public static final class a implements com.kwad.sdk.core.b {
        private String Tp;

        @Override // com.kwad.sdk.core.b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.Tp = jSONObject.optString("swipeStatus");
        }

        @Override // com.kwad.sdk.core.b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            ac.putValue(jSONObject, "swipeStatus", this.Tp);
            return jSONObject;
        }
    }

    private void aE(String str) {
        a aVar = new a();
        aVar.Tp = str;
        a(aVar);
    }

    @Override // com.kwad.sdk.core.webview.c.a
    @NonNull
    public final String getKey() {
        return "registerHorizontalSwipeListener";
    }

    public final void rx() {
        aE(TtmlNode.LEFT);
    }

    public final void ry() {
        aE("right");
    }
}
