package com.kwad.components.ad.feed;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    public static String l(@NonNull AdTemplate adTemplate) {
        String ay = com.kwad.sdk.core.response.b.a.ay(com.kwad.sdk.core.response.b.e.eM(adTemplate));
        if (!com.kwad.components.core.c.b.ov()) {
            return ay;
        }
        return (adTemplate.fromCache ? "【cache】" : "") + ay;
    }
}
