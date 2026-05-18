package com.kwad.components.core.video;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private boolean amL = false;
    private boolean amM = false;
    private boolean amN = false;
    private boolean amO = false;
    private boolean amP = false;
    private int amQ = -1;

    public final void bR(int i) {
        this.amQ = i;
    }

    public final void bh(boolean z) {
        this.amN = z;
    }

    public final void setAd(boolean z) {
        this.amM = z;
    }

    public final void setFillXY(boolean z) {
        this.amP = z;
    }

    public final void setForce(boolean z) {
        this.amL = z;
    }

    public final void setHorizontalVideo(boolean z) {
        this.amO = z;
    }

    public final boolean xA() {
        return this.amO;
    }

    public final boolean xB() {
        return this.amP;
    }

    public final boolean xv() {
        return this.amQ > 0;
    }

    public final int xw() {
        return this.amQ;
    }

    public final boolean xx() {
        return this.amL;
    }

    public final boolean xy() {
        return this.amM;
    }

    public final boolean xz() {
        return this.amN;
    }
}
