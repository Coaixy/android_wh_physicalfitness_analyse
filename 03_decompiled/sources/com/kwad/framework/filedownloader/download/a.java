package com.kwad.framework.filedownloader.download;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    final long aAr;
    final long aAs;
    final long aAt;
    final long contentLength;

    public a(long j, long j2, long j3, long j4) {
        this.aAr = j;
        this.aAs = j2;
        this.aAt = j3;
        this.contentLength = j4;
    }

    public final String toString() {
        return com.kwad.framework.filedownloader.f.f.c("range[%d, %d) current offset[%d]", Long.valueOf(this.aAr), Long.valueOf(this.aAt), Long.valueOf(this.aAs));
    }
}
