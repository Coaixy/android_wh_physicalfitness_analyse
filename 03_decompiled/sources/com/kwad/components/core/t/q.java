package com.kwad.components.core.t;

import android.app.Activity;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class q {
    public static boolean e(Activity activity) {
        int g = com.kwad.sdk.c.a.a.g(activity);
        if (isInMultiWindowMode(activity) && com.kwad.sdk.c.a.a.bz(activity) - g < com.kwad.sdk.c.a.a.a(activity, 100.0f)) {
            g = com.kwad.sdk.c.a.a.k(activity);
        }
        return ((float) g) / ((float) com.kwad.sdk.c.a.a.h(activity)) < 1.2f;
    }

    public static boolean isInMultiWindowMode(@Nullable Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            return activity.isInMultiWindowMode();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
