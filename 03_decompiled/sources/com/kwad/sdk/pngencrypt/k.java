package com.kwad.sdk.pngencrypt;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k {
    public final int bjQ;
    public final int bjR;
    public final boolean bjS;
    public final boolean bjT;
    public final boolean bjU;
    public final boolean bjV;
    public final int bjW;
    public final int bjX;
    public final int bjY;
    public final int bjZ;
    public final int bjx;
    public final int bjy;
    public final int bka;
    private long bkb = -1;
    private long bkc = -1;

    public k(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        this.bjy = i;
        this.bjx = i2;
        this.bjS = z;
        this.bjU = z3;
        this.bjT = z2;
        if (z2 && z3) {
            throw new PngjException("palette and greyscale are mutually exclusive");
        }
        int i4 = (z2 || z3) ? z ? 2 : 1 : z ? 4 : 3;
        this.bjR = i4;
        this.bjQ = i3;
        boolean z4 = i3 < 8;
        this.bjV = z4;
        int i5 = i4 * i3;
        this.bjW = i5;
        this.bjX = (i5 + 7) / 8;
        int i6 = ((i5 * i) + 7) / 8;
        this.bjY = i6;
        int i7 = i4 * i;
        this.bjZ = i7;
        this.bka = z4 ? i6 : i7;
        if (i3 == 1 || i3 == 2 || i3 == 4) {
            if (!z3 && !z2) {
                throw new PngjException("only indexed or grayscale can have bitdepth=" + i3);
            }
        } else if (i3 != 8) {
            if (i3 != 16) {
                throw new PngjException("invalid bitdepth=" + i3);
            }
            if (z3) {
                throw new PngjException("indexed can't have bitdepth=" + i3);
            }
        }
        if (i <= 0 || i > 16777216) {
            throw new PngjException("invalid cols=" + i + " ???");
        }
        if (i2 > 0 && i2 <= 16777216) {
            if (i7 <= 0) {
                throw new PngjException("invalid image parameters (overflow?)");
            }
        } else {
            throw new PngjException("invalid rows=" + i2 + " ???");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.bjS == kVar.bjS && this.bjQ == kVar.bjQ && this.bjy == kVar.bjy && this.bjT == kVar.bjT && this.bjU == kVar.bjU && this.bjx == kVar.bjx;
    }

    public final int hashCode() {
        return (((((((((((this.bjS ? 1231 : 1237) + 31) * 31) + this.bjQ) * 31) + this.bjy) * 31) + (this.bjT ? 1231 : 1237)) * 31) + (this.bjU ? 1231 : 1237)) * 31) + this.bjx;
    }

    public final String toString() {
        return "ImageInfo [cols=" + this.bjy + ", rows=" + this.bjx + ", bitDepth=" + this.bjQ + ", channels=" + this.bjR + ", alpha=" + this.bjS + ", greyscale=" + this.bjT + ", indexed=" + this.bjU + "]";
    }
}
