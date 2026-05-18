package com.xiaomi.onetrack;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AppWebViewInterface {
    private OneTrack b;

    /* renamed from: a, reason: collision with root package name */
    private static final String f11842a = s.d(new byte[]{119, 65, SignedBytes.MAX_POWER_OF_TWO, 97, 87, 7, 55, 12, 87, 71, 126, 8, 66, 84, 66, 80, 83, 6, 4}, "61062e");
    public static final String JAVASCRIPT_INTERFACE_NAME = s.d(new byte[]{123, 13, 6, 97, 71, 87, 2, 14, 109, 113, 103, 54, 107, 43, 86, 106, 119, 68, 8, 1, 85, 85}, "4cc556");

    public AppWebViewInterface(OneTrack oneTrack) {
        this.b = oneTrack;
    }

    @JavascriptInterface
    public boolean track(String str) {
        String d;
        String str2 = s.d(new byte[]{68, 7, 87, 93, 15, Ascii.DC4, 4, 1, Ascii.DC2, 88, 2, 70, 82, 3, SignedBytes.MAX_POWER_OF_TWO, 89, 72, 66, 5, 4, 70, 81, 13, 70}, "6b48fb") + str;
        String str3 = f11842a;
        p.a(str3, str2);
        if (this.b == null) {
            d = s.d(new byte[]{89, 125, 91, 7, 50, 69, 0, 6, 89, 16, 94, Ascii.NAK, Ascii.DC4, 92, SignedBytes.MAX_POWER_OF_TWO, 14, 10, Ascii.ESC, 65, Ascii.ETB, 87, 68, 66, Ascii.DC4, 90, Ascii.DC2, 83, 3, 10, 68, 4}, "425bf7");
        } else {
            if (!TextUtils.isEmpty(str)) {
                this.b.trackEventFromH5(str);
                return true;
            }
            d = s.d(new byte[]{9, 0, Ascii.ETB, 82, 5, Ascii.DC2, 0, 69, 91, 67, Ascii.ETB, 3, 12, 69, 67, 79, 72, 70, 19, 0, 70, 69, 69, 8, 65, 83, 86, 90, Ascii.ETB, 3}, "a576df");
        }
        p.a(str3, d);
        return false;
    }
}
