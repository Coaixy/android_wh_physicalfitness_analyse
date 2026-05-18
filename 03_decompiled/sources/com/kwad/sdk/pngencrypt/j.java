package com.kwad.sdk.pngencrypt;

import java.util.Arrays;
import java.util.zip.Inflater;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j extends DeflatedChunksSet {
    protected final e biQ;
    protected byte[] bjK;
    protected byte[] bjL;
    protected final k bjM;
    final p bjN;
    protected int[] bjO;

    /* renamed from: com.kwad.sdk.pngencrypt.j$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] bjP;

        static {
            int[] iArr = new int[FilterType.values().length];
            bjP = iArr;
            try {
                iArr[FilterType.FILTER_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                bjP[FilterType.FILTER_SUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                bjP[FilterType.FILTER_UP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                bjP[FilterType.FILTER_AVERAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                bjP[FilterType.FILTER_PAETH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public j(String str, boolean z, k kVar, e eVar) {
        this(str, z, kVar, eVar, null, null);
    }

    private void ST() {
        fe(this.bjN.bku);
    }

    private int SU() {
        int SS;
        e eVar = this.biQ;
        int i = 0;
        if (eVar == null) {
            int SK = SK();
            k kVar = this.bjM;
            if (SK < kVar.bjx - 1) {
                SS = kVar.bjY;
                i = SS + 1;
            }
        } else if (eVar.SL()) {
            SS = this.biQ.SS();
            i = SS + 1;
        }
        if (!this.biT) {
            fa(i);
        }
        return i;
    }

    private void fe(int i) {
        byte[] bArr = this.bjK;
        if (bArr == null || bArr.length < this.bjj.length) {
            byte[] bArr2 = this.bjj;
            this.bjK = new byte[bArr2.length];
            this.bjL = new byte[bArr2.length];
        }
        if (this.bjN.bkr == 0) {
            Arrays.fill(this.bjK, (byte) 0);
        }
        byte[] bArr3 = this.bjK;
        this.bjK = this.bjL;
        this.bjL = bArr3;
        byte b = this.bjj[0];
        if (!FilterType.isValidStandard(b)) {
            throw new PngjException("Filter type " + ((int) b) + " invalid");
        }
        FilterType byVal = FilterType.getByVal(b);
        int[] iArr = this.bjO;
        iArr[b] = iArr[b] + 1;
        this.bjK[0] = this.bjj[0];
        int i2 = AnonymousClass1.bjP[byVal.ordinal()];
        if (i2 == 1) {
            fg(i);
            return;
        }
        if (i2 == 2) {
            fi(i);
            return;
        }
        if (i2 == 3) {
            fj(i);
            return;
        }
        if (i2 == 4) {
            ff(i);
        } else {
            if (i2 == 5) {
                fh(i);
                return;
            }
            throw new PngjException("Filter type " + ((int) b) + " not implemented");
        }
    }

    private void ff(int i) {
        int i2 = 1;
        int i3 = 1 - this.bjM.bjX;
        while (i2 <= i) {
            this.bjK[i2] = (byte) (this.bjj[i2] + (((i3 > 0 ? this.bjK[i3] & 255 : 0) + (this.bjL[i2] & 255)) / 2));
            i2++;
            i3++;
        }
    }

    private void fg(int i) {
        for (int i2 = 1; i2 <= i; i2++) {
            this.bjK[i2] = this.bjj[i2];
        }
    }

    private void fh(int i) {
        int i2 = 1;
        int i3 = 1 - this.bjM.bjX;
        while (i2 <= i) {
            int i4 = 0;
            int i5 = i3 > 0 ? this.bjK[i3] & 255 : 0;
            if (i3 > 0) {
                i4 = this.bjL[i3] & 255;
            }
            this.bjK[i2] = (byte) (this.bjj[i2] + n.d(i5, this.bjL[i2] & 255, i4));
            i2++;
            i3++;
        }
    }

    private void fi(int i) {
        int i2;
        int i3 = 1;
        while (true) {
            i2 = this.bjM.bjX;
            if (i3 > i2) {
                break;
            }
            this.bjK[i3] = this.bjj[i3];
            i3++;
        }
        int i4 = i2 + 1;
        int i5 = 1;
        while (i4 <= i) {
            byte[] bArr = this.bjK;
            bArr[i4] = (byte) (this.bjj[i4] + bArr[i5]);
            i4++;
            i5++;
        }
    }

    private void fj(int i) {
        for (int i2 = 1; i2 <= i; i2++) {
            this.bjK[i2] = (byte) (this.bjj[i2] + this.bjL[i2]);
        }
    }

    @Override // com.kwad.sdk.pngencrypt.DeflatedChunksSet
    public final void SH() {
        super.SH();
        this.bjN.update(SK());
        ST();
        p pVar = this.bjN;
        pVar.h(this.bjK, pVar.bku + 1);
    }

    @Override // com.kwad.sdk.pngencrypt.DeflatedChunksSet
    public final int SI() {
        return SU();
    }

    @Override // com.kwad.sdk.pngencrypt.DeflatedChunksSet
    public final void close() {
        super.close();
        this.bjK = null;
        this.bjL = null;
    }

    private j(String str, boolean z, k kVar, e eVar, Inflater inflater, byte[] bArr) {
        super(str, z, (eVar != null ? eVar.SS() : kVar.bjY) + 1, kVar.bjY + 1, null, null);
        this.bjO = new int[5];
        this.bjM = kVar;
        this.biQ = eVar;
        this.bjN = new p(kVar, eVar);
    }
}
