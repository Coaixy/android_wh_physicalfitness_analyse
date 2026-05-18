package com.geetest.mobinfo;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class GtMobHelper implements GtMobInterface {
    static {
        System.loadLibrary("deepknow-lib");
    }

    public static native byte[] getExtraData(Context context, String str);

    public static native byte[] getPostParamForDeepknow(ConfigInterface configInterface, Context context);
}
