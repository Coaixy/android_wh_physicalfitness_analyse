package com.kwad.sdk.pngencrypt.chunk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class s extends p {
    private int blm;
    private int bln;
    private int blo;
    private int blp;
    private int[] blq;

    public s(com.kwad.sdk.pngencrypt.k kVar) {
        super("tRNS", kVar);
        this.blq = new int[0];
    }

    @Override // com.kwad.sdk.pngencrypt.chunk.PngChunk
    public final void a(d dVar) {
        com.kwad.sdk.pngencrypt.k kVar = this.bjM;
        if (kVar.bjT) {
            this.blm = com.kwad.sdk.pngencrypt.n.f(dVar.data, 0);
            return;
        }
        if (!kVar.bjU) {
            this.bln = com.kwad.sdk.pngencrypt.n.f(dVar.data, 0);
            this.blo = com.kwad.sdk.pngencrypt.n.f(dVar.data, 2);
            this.blp = com.kwad.sdk.pngencrypt.n.f(dVar.data, 4);
        } else {
            int length = dVar.data.length;
            this.blq = new int[length];
            for (int i = 0; i < length; i++) {
                this.blq[i] = dVar.data[i] & 255;
            }
        }
    }
}
