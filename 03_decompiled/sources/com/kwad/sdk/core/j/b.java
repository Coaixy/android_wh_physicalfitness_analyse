package com.kwad.sdk.core.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class b implements c {
    private boolean baW = false;
    private boolean aaB = false;
    private boolean aaC = false;

    public abstract void aK();

    public abstract void aL();

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        this.baW = true;
        if (this.aaC) {
            return;
        }
        aK();
        this.aaC = true;
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        if (this.baW && !this.aaB) {
            aL();
            this.aaB = true;
        }
    }
}
