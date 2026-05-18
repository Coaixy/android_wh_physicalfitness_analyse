package com.kwad.sdk.crash.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class i {
    private static SimpleDateFormat bfu = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static String aQ(long j) {
        return j <= 0 ? "unknown" : bfu.format(new Date(j));
    }
}
