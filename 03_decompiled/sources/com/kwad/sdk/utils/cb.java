package com.kwad.sdk.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class cb {
    public static boolean a(View view, int i, boolean z) {
        return view != null && b(view, i, z) && dK(view.getContext());
    }

    private static boolean b(View view, int i, boolean z) {
        if (view == null || view.getParent() == null) {
            return false;
        }
        Activity activityFromContext = com.kwad.sdk.wrapper.m.getActivityFromContext(view.getContext());
        if ((activityFromContext != null && activityFromContext.isFinishing()) || !view.isShown() || view.getVisibility() != 0 || (z && !view.hasWindowFocus())) {
            return false;
        }
        if (view.getGlobalVisibleRect(new Rect())) {
            long height = r9.height() * r9.width();
            long height2 = view.getHeight() * view.getWidth();
            if (height2 > 0 && height * 100 >= i * height2) {
                return true;
            }
        }
        return false;
    }

    private static boolean dK(Context context) {
        return ay.VO().dK(context);
    }

    public static double k(View view, boolean z) {
        if (view == null) {
            return -1.0d;
        }
        if (!dK(view.getContext())) {
            return -2.0d;
        }
        if (view.getParent() == null) {
            return -3.0d;
        }
        Activity activityFromContext = com.kwad.sdk.wrapper.m.getActivityFromContext(view.getContext());
        if (activityFromContext != null && activityFromContext.isFinishing()) {
            return -4.0d;
        }
        if (!view.isShown() || view.getVisibility() != 0) {
            return -5.0d;
        }
        if (!view.hasWindowFocus()) {
            return -6.0d;
        }
        if (!view.getGlobalVisibleRect(new Rect())) {
            return -8.0d;
        }
        long height = r5.height() * r5.width();
        long height2 = view.getHeight() * view.getWidth();
        if (height2 <= 0) {
            return -7.0d;
        }
        return (height * 100.0d) / height2;
    }

    public static boolean r(View view, int i) {
        return view != null && b(view, i, true) && view.hasWindowFocus() && dK(view.getContext());
    }
}
