package com.kwad.components.ad.draw.a;

import com.ksad.json.annotation.KsJson;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d extends com.kwad.sdk.commercial.c.a {
    public long dF;
    public int materialType;
    public String materialUrl;
    public int status;

    public static d aN() {
        return new d();
    }

    public final d h(long j) {
        this.dF = j;
        return this;
    }

    public final d q(String str) {
        this.materialUrl = str;
        return this;
    }

    public final d y(int i) {
        this.status = i;
        return this;
    }

    public final d z(int i) {
        this.materialType = i;
        return this;
    }
}
