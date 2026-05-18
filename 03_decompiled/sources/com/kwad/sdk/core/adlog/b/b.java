package com.kwad.sdk.core.adlog.b;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.model.AdTemplate;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.commercial.c.a {
    public int aJX;
    public int aLc;
    public String aLd;
    public boolean aLm;
    public int aLn;
    public int aLo;
    public long aLp;
    public int retryCount;
    public int status;

    public static b IZ() {
        return new b();
    }

    public final b aw(long j) {
        this.aLp = j;
        return this;
    }

    public final b bE(boolean z) {
        this.aLm = z;
        return this;
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: cz, reason: merged with bridge method [inline-methods] */
    public final b setAdTemplate(AdTemplate adTemplate) {
        super.setAdTemplate(adTemplate);
        return this;
    }

    public final b dA(int i) {
        this.status = i;
        return this;
    }

    public final b dB(int i) {
        this.aJX = i;
        return this;
    }

    public final b dC(int i) {
        this.retryCount = i;
        return this;
    }

    public final b dD(int i) {
        this.aLc = i;
        return this;
    }

    public final b dE(int i) {
        this.aLn = i;
        return this;
    }

    public final b dF(int i) {
        this.aLo = i;
        return this;
    }

    public final b dW(String str) {
        this.aLd = str;
        return this;
    }
}
