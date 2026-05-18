package com.kwad.sdk.core.network.idc.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private final long aTD;
    private volatile boolean aTE = false;

    public a(long j, boolean z) {
        this.aTD = j;
    }

    public final boolean Ml() {
        return this.aTE;
    }

    public final long Mm() {
        return this.aTD;
    }

    public final a bF(boolean z) {
        this.aTE = true;
        return this;
    }
}
