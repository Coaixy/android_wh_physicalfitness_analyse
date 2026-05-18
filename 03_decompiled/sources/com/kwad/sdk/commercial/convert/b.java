package com.kwad.sdk.commercial.convert;

import com.ksad.json.annotation.KsJson;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.commercial.c.a {
    public boolean aJD;
    public boolean aJE;
    public String aJF;
    public int adNum;
    public String adSource;
    public String methodName;

    public static b Im() {
        return new b();
    }

    public final b bC(boolean z) {
        this.aJD = z;
        return this;
    }

    public final b dq(int i) {
        this.adNum = i;
        return this;
    }

    public final b dr(String str) {
        this.methodName = str;
        return this;
    }

    public final b ds(String str) {
        this.aJF = str;
        return this;
    }

    public final b dt(String str) {
        this.adSource = str;
        return this;
    }
}
