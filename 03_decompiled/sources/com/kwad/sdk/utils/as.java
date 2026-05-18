package com.kwad.sdk.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class as {
    public static boolean VD() {
        return isOrientationPortrait();
    }

    public static boolean dB(Context context) {
        Activity activityFromContext = com.kwad.sdk.wrapper.m.getActivityFromContext(context);
        if (activityFromContext != null) {
            Window window = activityFromContext.getWindow();
            r0 = (window.getAttributes().flags & 1024) == 1024;
            window.setFlags(1024, 1024);
        }
        return r0;
    }

    public static void dC(Context context) {
        Activity activityFromContext = com.kwad.sdk.wrapper.m.getActivityFromContext(context);
        if (activityFromContext != null) {
            activityFromContext.getWindow().clearFlags(1024);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public static void dD(Context context) {
        Activity activityFromContext = com.kwad.sdk.wrapper.m.getActivityFromContext(context);
        if (activityFromContext != null) {
            activityFromContext.setRequestedOrientation(0);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public static void dE(Context context) {
        Activity activityFromContext = com.kwad.sdk.wrapper.m.getActivityFromContext(context);
        if (activityFromContext != null) {
            activityFromContext.setRequestedOrientation(1);
        }
    }

    public static void i(Context context, boolean z) {
        try {
            Activity activityFromContext = com.kwad.sdk.wrapper.m.getActivityFromContext(context);
            if (activityFromContext == null) {
                return;
            }
            if (z) {
                activityFromContext.getWindow().getDecorView().setSystemUiVisibility(1792);
            } else {
                activityFromContext.getWindow().getDecorView().setSystemUiVisibility(3846);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isOrientationPortrait() {
        return ServiceProvider.TU().getApplicationContext().getResources().getConfiguration().orientation == 1;
    }
}
