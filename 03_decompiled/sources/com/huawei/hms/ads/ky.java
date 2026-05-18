package com.huawei.hms.ads;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ky {
    private static final String Code = "ShowTrackerUtil";

    public static String Code(Bundle bundle) {
        String optString = com.huawei.openalliance.ad.utils.bc.V(bundle).optString(com.huawei.openalliance.ad.constant.bf.an, "");
        if (!com.huawei.openalliance.ad.utils.bc.L(optString)) {
            optString = null;
        }
        fh.V(Code, "decouple bundleCreativeSize: %s", optString);
        return optString;
    }

    public static Rect V(View view) {
        if (view == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        fh.Code(Code, "viewRect: %s", rect.toString());
        return rect;
    }

    public static String Code(View view) {
        if (view == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int width = view.getWidth();
        int height = view.getHeight();
        sb.append(width);
        sb.append("*");
        sb.append(height);
        String sb2 = sb.toString();
        fh.V(Code, "decouple adViewCreativeSize: %s", sb2);
        return sb2;
    }

    public static String V(Bundle bundle) {
        String optString = com.huawei.openalliance.ad.utils.bc.V(bundle).optString(com.huawei.openalliance.ad.constant.bf.aL, "");
        if (!com.huawei.openalliance.ad.utils.bc.D(optString)) {
            optString = null;
        }
        fh.Code(Code, "slotPosition: %s", optString);
        return optString;
    }
}
