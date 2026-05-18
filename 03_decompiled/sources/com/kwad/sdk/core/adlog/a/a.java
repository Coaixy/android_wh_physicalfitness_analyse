package com.kwad.sdk.core.adlog.a;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public JSONObject aKZ;
    public com.kwad.sdk.core.adlog.c.a aLa;
    public long aLb;
    public int aLc;
    public String aLd;
    public int retryCount;
    public String url;

    public static a IQ() {
        return new a();
    }

    public final a av(long j) {
        this.aLb = j;
        return this;
    }

    public final a c(com.kwad.sdk.core.adlog.c.a aVar) {
        this.aLa = aVar;
        return this;
    }

    public final a dU(String str) {
        this.url = str;
        return this;
    }

    public final a dV(String str) {
        this.aLd = str;
        return this;
    }

    public final a dz(int i) {
        this.aLc = i;
        return this;
    }

    public final a j(JSONObject jSONObject) {
        this.aKZ = jSONObject;
        return this;
    }

    @NonNull
    public final String toString() {
        return "AdLogCache {actionType=" + this.aLa.aJX + ", retryCount=" + this.retryCount + ", retryErrorCode=" + this.aLc + ", retryErrorMsg=" + this.aLd + '}';
    }
}
