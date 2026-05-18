package com.hihonor.adsdk.base.widget.base;

import android.view.View;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.widget.download.HnDownloadButton;
import com.hihonor.adsdk.common.f.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class g {
    private static final String hnadsa = "ViewProxyUtils";

    public static boolean hnadsa(View view) {
        if (view == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "View is null, No registration required.", new Object[0]);
            return true;
        }
        if (view instanceof HnDownloadButton) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "HnDownloadButton No registration required.", new Object[0]);
            return true;
        }
        if (!(view instanceof BaseAdView)) {
            return false;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "PictureTextAdRootView No registration required.", new Object[0]);
        return true;
    }

    @Nullable
    public static View.OnClickListener hnadsb(View view) {
        View.OnClickListener hnadsa2 = com.hihonor.adsdk.common.f.e.hnadsa(view);
        return hnadsa2 instanceof e.b ? ((e.b) hnadsa2).hnadsa() : hnadsa2;
    }
}
