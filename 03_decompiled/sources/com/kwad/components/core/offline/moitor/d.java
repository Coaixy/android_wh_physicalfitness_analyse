package com.kwad.components.core.offline.moitor;

import com.ksad.json.annotation.KsJson;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d extends com.kwad.sdk.commercial.c.a {
    public String acs;
    public long act;
    public long acu;
    public String acw;
    public long acx;

    public final d J(long j) {
        this.act = j;
        return this;
    }

    public final d K(long j) {
        this.acu = j;
        return this;
    }

    public final d L(long j) {
        this.acx = j;
        return this;
    }

    public final d aT(String str) {
        this.acs = str;
        return this;
    }

    public final d aU(String str) {
        this.errorMsg = str;
        return this;
    }

    public final d aV(String str) {
        this.acw = str;
        return this;
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: bk, reason: merged with bridge method [inline-methods] */
    public final d setErrorCode(int i) {
        this.errorCode = i;
        return this;
    }
}
