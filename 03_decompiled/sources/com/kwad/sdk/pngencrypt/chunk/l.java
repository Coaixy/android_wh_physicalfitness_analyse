package com.kwad.sdk.pngencrypt.chunk;

import com.kwad.sdk.pngencrypt.PngjException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l extends p {
    private long bla;
    private long blb;
    private int blc;

    public l(com.kwad.sdk.pngencrypt.k kVar) {
        super("oFFs", kVar);
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    public final void a(d dVar) {
        if (dVar.len != 9) {
            throw new PngjException("bad chunk length " + dVar);
        }
        long g = com.kwad.sdk.pngencrypt.n.g(dVar.data, 0);
        this.bla = g;
        if (g < 0) {
            this.bla = g + 4294967296L;
        }
        long g2 = com.kwad.sdk.pngencrypt.n.g(dVar.data, 4);
        this.blb = g2;
        if (g2 < 0) {
            this.blb = g2 + 4294967296L;
        }
        this.blc = com.kwad.sdk.pngencrypt.n.e(dVar.data, 8);
    }
}
