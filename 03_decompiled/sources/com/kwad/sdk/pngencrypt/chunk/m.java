package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.PngjException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m extends p {
    private int bld;
    private int[] ble;

    public m(com.kwad.sdk.pngencrypt.k kVar) {
        super("PLTE", kVar);
        this.bld = 0;
    }

    private void c(int i, int i2, int i3, int i4) {
        this.ble[i] = (i2 << 16) | (i3 << 8) | i4;
    }

    private void fs(int i) {
        this.bld = i;
        if (i <= 0 || i > 256) {
            throw new PngjException("invalid pallette - nentries=" + this.bld);
        }
        int[] iArr = this.ble;
        if (iArr == null || iArr.length != i) {
            this.ble = new int[i];
        }
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    public final void a(d dVar) {
        fs(dVar.len / 3);
        int i = 0;
        for (int i2 = 0; i2 < this.bld; i2++) {
            byte[] bArr = dVar.data;
            int i3 = bArr[i] & 255;
            int i4 = i + 2;
            int i5 = bArr[i + 1] & 255;
            i += 3;
            c(i2, i3, i5, bArr[i4] & 255);
        }
    }
}
