package com.kwad.sdk.k.a;

import androidx.annotation.Nullable;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.h;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.bj;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.sdk.core.response.a.a implements com.kwad.sdk.core.b {
    public int blv;
    public int blw;
    public int blx;

    public b(int i, int i2, int i3) {
        this.blv = i;
        this.blw = i2;
        this.blx = i3;
    }

    public static synchronized b Ts() {
        synchronized (b.class) {
            if (!((h) ServiceProvider.get(h.class)).FG()) {
                return null;
            }
            return bj.Ts();
        }
    }

    private static void a(b bVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        bVar.blv = jSONObject.optInt("cellId", -1);
        bVar.blw = jSONObject.optInt("lac", -1);
        bVar.blx = jSONObject.optInt("bsss", -1);
    }

    private static JSONObject b(b bVar, JSONObject jSONObject) {
        ac.putValue(jSONObject, "cellId", bVar.blv);
        ac.putValue(jSONObject, "lac", bVar.blw);
        ac.putValue(jSONObject, "bsss", bVar.blx);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        a(this, jSONObject);
        super.afterParseJson(jSONObject);
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        return b(this, new JSONObject());
    }
}
