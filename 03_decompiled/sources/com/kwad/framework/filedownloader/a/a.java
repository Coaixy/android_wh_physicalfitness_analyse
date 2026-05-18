package com.kwad.framework.filedownloader.a;

import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import com.kwad.framework.filedownloader.f.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements c.a {
    @Override // com.kwad.framework.filedownloader.f.c.a
    public final int Y(long j) {
        if (j < 1048576) {
            return 1;
        }
        if (j < CacheDataSink.DEFAULT_FRAGMENT_SIZE) {
            return 2;
        }
        if (j < com.hihonor.adsdk.common.video.g.a.hnadsb) {
            return 3;
        }
        return j < 104857600 ? 4 : 5;
    }
}
