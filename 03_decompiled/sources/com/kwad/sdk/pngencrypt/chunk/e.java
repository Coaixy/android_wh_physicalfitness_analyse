package com.kwad.sdk.pngencrypt.chunk;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e {
    final com.kwad.sdk.pngencrypt.k biO;
    List<PngChunk> bkH = new ArrayList();
    boolean bkI = false;

    public e(com.kwad.sdk.pngencrypt.k kVar) {
        this.biO = kVar;
    }

    private static List<PngChunk> a(List<PngChunk> list, final String str, final String str2) {
        return str2 == null ? b.a(list, new c() { // from class: com.kwad.sdk.pngencrypt.chunk.e.1
            @Override // com.kwad.sdk.pngencrypt.chunk.c
            public final boolean a(PngChunk pngChunk) {
                return pngChunk.id.equals(str);
            }
        }) : b.a(list, new c() { // from class: com.kwad.sdk.pngencrypt.chunk.e.2
            @Override // com.kwad.sdk.pngencrypt.chunk.c
            public final boolean a(PngChunk pngChunk) {
                if (!pngChunk.id.equals(str)) {
                    return false;
                }
                if (!(pngChunk instanceof t) || ((t) pngChunk).getKey().equals(str2)) {
                    return !(pngChunk instanceof n) || ((n) pngChunk).Tq().equals(str2);
                }
                return false;
            }
        });
    }

    public final List<PngChunk> Th() {
        return this.bkH;
    }

    public final List<? extends PngChunk> ao(String str, String str2) {
        return a(this.bkH, str, str2);
    }

    public String toString() {
        return "ChunkList: read: " + this.bkH.size();
    }

    public final void a(PngChunk pngChunk, int i) {
        pngChunk.fk(i);
        this.bkH.add(pngChunk);
        if (pngChunk.id.equals("PLTE")) {
            this.bkI = true;
        }
    }
}
