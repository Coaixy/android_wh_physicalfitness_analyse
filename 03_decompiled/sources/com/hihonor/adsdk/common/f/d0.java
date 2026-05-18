package com.hihonor.adsdk.common.f;

import android.view.Window;
import android.view.WindowManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class d0 {
    private static final String hnadsa = "WindowUtils";

    public static void hnadsa(Window window) {
        if (window == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "setOnePx, window is null", new Object[0]);
            return;
        }
        window.setGravity(8388659);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 1;
        attributes.width = 1;
        window.setAttributes(attributes);
    }
}
