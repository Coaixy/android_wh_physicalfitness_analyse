package com.zhpan.bannerview.provider;

import android.view.View;
import androidx.annotation.RequiresApi;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ViewStyleSetter {
    @RequiresApi(api = 21)
    public static void applyRoundCorner(View target, float radius) {
        if (target == null) {
            return;
        }
        target.setClipToOutline(true);
        target.setOutlineProvider(new RoundViewOutlineProvider(radius));
    }
}
