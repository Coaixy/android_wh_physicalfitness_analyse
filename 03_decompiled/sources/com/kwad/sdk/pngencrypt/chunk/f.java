package com.kwad.sdk.pngencrypt.chunk;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends e {
    private final List<PngChunk> bkL;

    @Override // com.kwad.sdk.pngencrypt.chunk.e
    public final String toString() {
        return "ChunkList: written: " + Th().size() + " queue: " + this.bkL.size();
    }
}
