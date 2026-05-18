package com.hihonor.adsdk.base.widget.download.d;

import androidx.annotation.NonNull;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.widget.download.HnDownloadButton;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    public static a hnadsa(@NonNull BaseAd baseAd, HnDownloadButton hnDownloadButton) {
        return com.hihonor.adsdk.base.widget.download.c.hnadsb(baseAd) ? new d(hnDownloadButton) : com.hihonor.adsdk.base.widget.download.c.hnadsc(baseAd) ? new e(hnDownloadButton, com.hihonor.adsdk.base.widget.download.c.hnadsa(baseAd)) : new b(hnDownloadButton);
    }
}
