package com.kwad.sdk.utils;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class w {
    public static String bn(Context context) {
        return hD("curversion");
    }

    private static String hD(String str) {
        return bq.i("kssdk_api_pref", str, "");
    }
}
