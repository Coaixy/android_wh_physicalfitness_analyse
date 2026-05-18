package com.kwad.components.core.t;

import android.R;
import android.app.Activity;
import android.view.Window;
import androidx.annotation.NonNull;
import com.kwad.sdk.utils.ab;
import com.kwad.sdk.utils.bd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public static void a(@NonNull Activity activity, int i, boolean z) {
        a(activity, 0, true, true);
    }

    private static void b(@NonNull Activity activity, int i, boolean z) {
        int i2;
        Window window = activity.getWindow();
        if (z) {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            if (bd.VS()) {
                a(activity, true);
            } else if (bd.VT()) {
                p.b(activity, true);
            }
            i2 = 9472;
        } else {
            i2 = 1280;
        }
        window.getDecorView().setSystemUiVisibility(i2);
        window.setStatusBarColor(i);
        window.setNavigationBarColor(window.getNavigationBarColor());
    }

    public static boolean wI() {
        return true;
    }

    public static void a(@NonNull Activity activity, int i, boolean z, boolean z2) {
        if (wI()) {
            b(activity, i, z);
            if (z2) {
                return;
            }
            activity.findViewById(R.id.content).setPadding(0, com.kwad.sdk.c.a.a.getStatusBarHeight(activity), 0, 0);
        }
    }

    private static boolean a(@NonNull Activity activity, boolean z) {
        try {
            Integer num = (Integer) ab.at("android.view.MiuiWindowManager$LayoutParams", "EXTRA_FLAG_STATUS_BAR_DARK_MODE");
            num.intValue();
            ab.callMethod(activity.getWindow(), "setExtraFlags", num, num);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
