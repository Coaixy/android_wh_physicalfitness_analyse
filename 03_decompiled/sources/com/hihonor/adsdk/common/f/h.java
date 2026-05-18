package com.hihonor.adsdk.common.f;

import android.app.Activity;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h {
    public static boolean hnadsa(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }

    public static boolean hnadsa(View view) {
        return (view == null || view.getWindowToken() == null) ? false : true;
    }
}
