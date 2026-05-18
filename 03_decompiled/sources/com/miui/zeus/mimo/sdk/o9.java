package com.miui.zeus.mimo.sdk;

import android.os.Build;
import android.text.TextUtils;
import com.google.common.base.Ascii;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class o9 extends Build {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f6826a;
    public static final boolean b;
    public static final boolean c;

    static {
        String str = Build.VERSION.INCREMENTAL;
        boolean z = !TextUtils.isEmpty(str) && str.matches(ijiami_1011.s.s.s.d(new byte[]{100, 84, Ascii.FS, 75, 104, 85, 74, 75, 110, 84, Ascii.FS, 78, Ascii.NAK, 89, 89, 17, 81, 67, 15, 4, 94, Ascii.EM, 8}, "807e41"));
        f6826a = z;
        b = ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 17, 3, 71}, "cbf53d").equals(Build.TYPE) && !z;
        c = b.b(ijiami_1011.s.s.s.d(new byte[]{16, 89, Ascii.EM, 69, 19, 9, 5, 16, 81, 68, Ascii.EM, 11, 13, 82, 104, 81, 4, 16, 8, 6, 87}, "b675af"), "").endsWith(ijiami_1011.s.s.s.d(new byte[]{108, 83, 13, 66, 91, 85}, "32a234")) || b.b(ijiami_1011.s.s.s.d(new byte[]{70, 93, 79, 66, 19, 91, 5, 16, 81, 68, Ascii.EM, 11, 91, 86, 62, 86, 4, 66, 8, 6, 87}, "42a2a4"), "").endsWith(ijiami_1011.s.s.s.d(new byte[]{110, 3, 10, Ascii.DC2, 9, 5, 62, 2, 94, 95, 85, 7, 93}, "1bfbad"));
        ijiami_1011.s.s.s.d(new byte[]{84}, "ef5b1d").equals(b.b(ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 9, 74, 90, 91, 70, 8, 75, 81, 68, 86}, "ffd723"), ""));
        b.b(ijiami_1011.s.s.s.d(new byte[]{66, 11, Ascii.RS, 17, 67, 9, 5, 16, 81, 68, Ascii.EM, 11, 95, 0, 111, 5, 84, 16, 8, 6, 87}, "0d0a1f"), "").contains(ijiami_1011.s.s.s.d(new byte[]{110, 5, 94, 14, 82, 5, 13}, "1b2a0d"));
        b.b(ijiami_1011.s.s.s.d(new byte[]{65, 86, 72, 82, 71, 88, 13, 1, Ascii.FS, 83, 95, 7, 65, 88, 5, 68, 87, 67, 8, Ascii.SYN, 70, 89, 84, Ascii.NAK}, "39f021"), "").contains(ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 7, 84, 92, 92, 65}, "af6095"));
    }
}
