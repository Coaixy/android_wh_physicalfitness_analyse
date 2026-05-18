package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.ChunkReader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class d extends ChunkReader {
    protected final DeflatedChunksSet bje;
    protected boolean bjf;
    protected boolean bjg;
    protected byte[] bjh;
    protected int bji;

    public d(int i, String str, long j, DeflatedChunksSet deflatedChunksSet) {
        super(i, str, j, ChunkReader.ChunkReaderMode.PROCESS);
        this.bjf = false;
        this.bjg = false;
        this.bji = -1;
        this.bje = deflatedChunksSet;
        deflatedChunksSet.a(this);
    }

    @Override // com.kwad.sdk.pngencrypt.ChunkReader
    public void Su() {
        int g;
        if (!this.bjg || this.bji < 0 || (g = n.g(this.bjh, 0)) == this.bji) {
            return;
        }
        new PngjException("bad chunk sequence for fDAT chunk " + g + " expected " + this.bji);
    }

    @Override // com.kwad.sdk.pngencrypt.ChunkReader
    public final void a(int i, byte[] bArr, int i2, int i3) {
        if (this.bjg && i < 4) {
            while (i < 4 && i3 > 0) {
                this.bjh[i] = bArr[i2];
                i++;
                i2++;
                i3--;
            }
        }
        if (i3 > 0) {
            this.bje.b(bArr, i2, i3);
            if (this.bjf) {
                System.arraycopy(bArr, i2, St().data, this.biw, i3);
            }
        }
    }

    public final void eZ(int i) {
        this.bji = i;
    }
}
