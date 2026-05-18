package com.kwad.components.ad.reward.model;

import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public static String n(AdInfo adInfo) {
        return com.kwad.sdk.core.response.b.a.cW(adInfo) ? "live" : com.kwad.sdk.core.response.b.a.bh(adInfo) ? "image" : com.kwad.sdk.core.response.b.a.ck(adInfo) ? "reward_preview" : "video";
    }
}
