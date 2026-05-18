package com.kwad.sdk.pngencrypt;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    int bjA;
    int bjB;
    int bjC;
    int bjD;
    int bjE;
    final k bjv;
    private int bjx;
    private int bjy;
    int bjz;
    private int bjw = 0;
    private int bjF = -1;
    private int bjG = -1;
    private int bjH = 0;
    private boolean bjJ = false;
    int bjI = 0;

    public e(k kVar) {
        this.bjv = kVar;
        fc(1);
        fb(0);
    }

    private int SR() {
        return SQ();
    }

    private void fb(int i) {
        this.bjF = i;
        int i2 = (i * this.bjz) + this.bjB;
        this.bjG = i2;
        if (i2 < 0 || i2 >= this.bjv.bjx) {
            throw new PngjException("bad row - this should not happen");
        }
    }

    private void fc(int i) {
        if (this.bjw == i) {
            return;
        }
        this.bjw = i;
        byte[] fd = fd(i);
        byte b = fd[0];
        this.bjA = b;
        byte b2 = fd[1];
        this.bjz = b2;
        byte b3 = fd[2];
        this.bjC = b3;
        byte b4 = fd[3];
        this.bjB = b4;
        k kVar = this.bjv;
        int i2 = kVar.bjx;
        this.bjx = i2 > b4 ? (((i2 + b2) - 1) - b4) / b2 : 0;
        int i3 = kVar.bjy;
        int i4 = i3 > b3 ? (((i3 + b) - 1) - b3) / b : 0;
        this.bjy = i4;
        if (i4 == 0) {
            this.bjx = 0;
        }
        int i5 = kVar.bjR;
        this.bjE = b * i5;
        this.bjD = b3 * i5;
    }

    private static byte[] fd(int i) {
        switch (i) {
            case 1:
                return new byte[]{8, 8, 0, 0};
            case 2:
                return new byte[]{8, 8, 4, 0};
            case 3:
                return new byte[]{4, 8, 0, 4};
            case 4:
                return new byte[]{4, 4, 2, 0};
            case 5:
                return new byte[]{2, 4, 0, 2};
            case 6:
                return new byte[]{2, 2, 1, 0};
            case 7:
                return new byte[]{1, 2, 0, 1};
            default:
                throw new PngjException("bad interlace pass" + i);
        }
    }

    public final boolean SL() {
        int i;
        while (true) {
            this.bjH++;
            int i2 = this.bjx;
            if (i2 != 0 && (i = this.bjF) < i2 - 1) {
                fb(i + 1);
                break;
            }
            int i3 = this.bjw;
            if (i3 != 7) {
                fc(i3 + 1);
                if (this.bjx != 0) {
                    fb(0);
                    break;
                }
                this.bjH--;
            } else {
                this.bjJ = true;
                return false;
            }
        }
        return true;
    }

    public final int SM() {
        return this.bjF;
    }

    public final int SN() {
        return this.bjG;
    }

    public final int SO() {
        return this.bjw;
    }

    public final int SP() {
        return this.bjx;
    }

    public final int SQ() {
        return this.bjy;
    }

    public final int SS() {
        return ((this.bjv.bjW * SR()) + 7) / 8;
    }
}
