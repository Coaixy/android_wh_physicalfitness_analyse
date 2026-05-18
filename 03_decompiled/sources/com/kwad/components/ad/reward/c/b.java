package com.kwad.components.ad.reward.c;

import com.ksad.json.annotation.KsJson;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    public static int STATUS_NONE = 2;
    public static int uJ = 1;
    public static int uK = 3;
    public int uL;
    public int uM;

    public b() {
        this.uL = STATUS_NONE;
    }

    public final void aa(int i) {
        this.uM = i;
    }

    public final int getType() {
        return this.uL;
    }

    /* renamed from: if, reason: not valid java name */
    public final int m92if() {
        return this.uM;
    }

    public b(int i) {
        this.uL = 1;
    }
}
