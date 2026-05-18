package com.miui.zeus.mimo.sdk.view.guide;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class GuideBuildException extends RuntimeException {
    private final String mDetailMessage;

    public GuideBuildException() {
        this.mDetailMessage = s.d(new byte[]{33, 87, 93, 82, SignedBytes.MAX_POWER_OF_TWO, 87, 13, 69, 87, 66, 69, 9, Ascii.DC4, Ascii.FS}, "f23726");
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return s.d(new byte[]{116, 70, 8, 94, 81, 66, 38, 16, 91, 84, 82, 32, 68, 82, 6, 95, 80, 12, Ascii.NAK, 69, 84, 81, 94, 10, 83, 87, 91, Ascii.DC2}, "63a25b") + this.mDetailMessage;
    }

    public GuideBuildException(String str) {
        this.mDetailMessage = str;
    }
}
