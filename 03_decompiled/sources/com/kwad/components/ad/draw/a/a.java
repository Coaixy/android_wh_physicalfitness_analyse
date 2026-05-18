package com.kwad.components.ad.draw.a;

import com.ksad.json.annotation.KsJson;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends com.kwad.sdk.commercial.c.a {
    public int adNum;
    public int adStyle;
    public long dD;
    public int dE;
    public long loadTime;
    public int materialType;
    public String materialUrl;
    public String methodName;
    public long renderTime;
    public int renderType;
    public int status;

    public static a aM() {
        return new a();
    }

    public final a e(long j) {
        this.loadTime = j;
        return this;
    }

    public final a f(long j) {
        this.renderTime = j;
        return this;
    }

    public final a g(long j) {
        this.dD = j;
        return this;
    }

    public final a o(String str) {
        this.methodName = str;
        return this;
    }

    public final a p(String str) {
        this.materialUrl = str;
        return this;
    }

    public final a s(int i) {
        this.status = i;
        return this;
    }

    public final a t(int i) {
        this.adNum = i;
        return this;
    }

    public final a u(int i) {
        this.materialType = i;
        return this;
    }

    public final a v(int i) {
        this.renderType = i;
        return this;
    }

    public final a w(int i) {
        this.dE = i;
        return this;
    }

    public final a x(int i) {
        this.adStyle = i;
        return this;
    }
}
