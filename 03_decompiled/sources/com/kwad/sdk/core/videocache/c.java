package com.kwad.sdk.core.videocache;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class c {
    public final File aYM;
    public final com.kwad.sdk.core.videocache.a.c aYN;
    public final com.kwad.sdk.core.videocache.a.a aYO;
    public final com.kwad.sdk.core.videocache.d.c aYP;
    public final com.kwad.sdk.core.videocache.b.b aYQ;
    public final int aYR;
    public final int aYS;

    public c(File file, com.kwad.sdk.core.videocache.a.c cVar, com.kwad.sdk.core.videocache.a.a aVar, com.kwad.sdk.core.videocache.d.c cVar2, com.kwad.sdk.core.videocache.b.b bVar, int i, int i2) {
        this.aYM = file;
        this.aYN = cVar;
        this.aYO = aVar;
        this.aYP = cVar2;
        this.aYQ = bVar;
        this.aYR = i;
        this.aYS = i2;
    }

    public final File fs(String str) {
        return new File(this.aYM, this.aYN.generate(str));
    }
}
