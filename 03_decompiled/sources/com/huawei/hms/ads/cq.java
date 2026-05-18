package com.huawei.hms.ads;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cq {
    private static volatile db Code;
    private static final byte[] V = new byte[0];

    public static db Code(Context context) {
        if (Code == null) {
            synchronized (V) {
                try {
                    if (Code == null) {
                        Code = cp.Z(context) ? cw.Code(context) : cy.Code(context);
                    }
                } finally {
                }
            }
        }
        return Code;
    }
}
