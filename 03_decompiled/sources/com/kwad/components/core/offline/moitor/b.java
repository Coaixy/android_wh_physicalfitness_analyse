package com.kwad.components.core.offline.moitor;

import com.ksad.json.annotation.KsJson;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.commercial.c.a {
    public String acs;
    public long act;
    public long acu;
    public long acv;
    public String acw;

    public final b H(long j) {
        this.act = j;
        return this;
    }

    public final b I(long j) {
        this.acu = j;
        return this;
    }

    public final b aQ(String str) {
        this.acs = str;
        return this;
    }

    public final b aR(String str) {
        this.errorMsg = str;
        return this;
    }

    public final b aS(String str) {
        this.acw = str;
        return this;
    }

    public final b bi(int i) {
        this.acv = i;
        return this;
    }

    @Override // com.kwad.sdk.commercial.c.a
    /* renamed from: bj, reason: merged with bridge method [inline-methods] */
    public final b setErrorCode(int i) {
        this.errorCode = i;
        return this;
    }
}
