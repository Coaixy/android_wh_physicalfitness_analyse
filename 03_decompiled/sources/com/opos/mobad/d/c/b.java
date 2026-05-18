package com.opos.mobad.d.c;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static String f8204a = "FoldUtil";
    private static int b = -1;

    public static boolean a(Context context) {
        if (b == -1) {
            int identifier = context.getResources().getIdentifier("config_lidControlsDisplayFold", "bool", "android");
            if (identifier <= 0 || !context.getResources().getBoolean(identifier)) {
                b = 0;
            } else {
                b = 1;
            }
        }
        return b == 1;
    }
}
