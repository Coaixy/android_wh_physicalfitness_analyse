package com.kwad.library.solder.lib;

import android.util.Log;
import com.huawei.openalliance.ad.views.PPSLabelView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static String DG() {
        return "";
    }

    private static String E(String str, String str2) {
        return "[" + str + "]: " + str2 + PPSLabelView.Code + DG();
    }

    public static void e(String str, String str2) {
        Log.e("Sodler", E(str, str2));
    }

    public static void e(String str, Throwable th) {
        Log.e("Sodler", E(str, ""), th);
    }

    public static void e(String str, String str2, Throwable th) {
        Log.e("Sodler", E(str, str2), th);
    }
}
