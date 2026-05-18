package com.kwad.components.core.r;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {
    private static volatile a aka;
    private int adR;
    private int akb;
    private boolean akc;
    private boolean akd;
    private int ake;
    private boolean akf;

    private a() {
    }

    public static a wl() {
        if (aka == null) {
            synchronized (a.class) {
                try {
                    if (aka == null) {
                        aka = new a();
                    }
                } finally {
                }
            }
        }
        return aka;
    }

    public final void bK(int i) {
        this.akb = i;
    }

    public final void bL(int i) {
        this.ake = i;
    }

    public final void bM(int i) {
        this.adR = i;
    }

    public final void ba(boolean z) {
        this.akc = true;
    }

    public final void bb(boolean z) {
        this.akd = z;
    }

    public final void bc(boolean z) {
        this.akf = z;
    }

    public final void clear() {
        this.akd = false;
        this.akc = false;
        this.ake = 0;
        this.akf = false;
        this.akb = -1;
        this.adR = 0;
    }

    public final int wm() {
        return this.akb;
    }

    public final boolean wn() {
        return this.akc;
    }

    public final boolean wo() {
        return this.akd;
    }

    public final boolean wp() {
        int i = this.ake;
        return i == 1 || i == 3;
    }

    public final int wq() {
        return this.ake;
    }

    public final boolean wr() {
        return this.akf;
    }

    public final int ws() {
        return this.adR;
    }
}
