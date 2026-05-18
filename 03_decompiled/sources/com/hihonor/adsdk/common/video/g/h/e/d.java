package com.hihonor.adsdk.common.video.g.h.e;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface d {
    default MediaSource hnadsa(Cache cache, String str) {
        return hnadsa(cache, str, true, null);
    }

    MediaSource hnadsa(Cache cache, String str, Map<String, String> map, boolean z, @Nullable String str2);

    void hnadsa();

    void hnadsa(Cache cache, String str, Map<String, String> map);

    default MediaSource hnadsa(Cache cache, String str, boolean z, @Nullable String str2) {
        return hnadsa(cache, str, new HashMap(), z, str2);
    }
}
