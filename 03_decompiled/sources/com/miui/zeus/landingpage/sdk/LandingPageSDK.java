package com.miui.zeus.landingpage.sdk;

import android.content.Context;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.p8;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LandingPageSDK {
    public static void init(Context context) {
        if (context == null) {
            m.b(s.d(new byte[]{46, 83, 12, 84, 92, 89, 6, 53, 83, 87, 82, 53, 38, 121}, "b2b057"), s.d(new byte[]{2, 94, 94, 76, 80, 77, Ascii.NAK, 69, 91, 67, Ascii.ETB, 8, Ascii.DC4, 93, 92, Ascii.CAN, Ascii.EM, Ascii.NAK, Ascii.DC2, 17, 93, SignedBytes.MAX_POWER_OF_TWO, Ascii.ETB, 15, 15, 88, 68}, "a10855"));
        } else {
            m.d(s.d(new byte[]{122, 3, 13, 84, 93, 90, 6, 53, 83, 87, 82, 53, 114, 41}, "6bc044"), s.d(new byte[]{122, 5, 86, 80, 92, 92, 6, 53, 83, 87, 82, 53, 114, 47, Ascii.CAN, 93, 91, 91, Ascii.NAK, 69, 3, Ascii.RS, 4, 72, 0}, "6d8452"));
            p8.a(context);
        }
    }

    public static boolean isDebugOn() {
        return p8.d;
    }

    public static void setDebugOn(boolean z) {
        p8.d = z;
        m.f6796a = z ? 1000 : 1;
    }
}
