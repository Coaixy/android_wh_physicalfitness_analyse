package com.miui.zeus.mimo.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class m6 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6802a = ijiami_1011.s.s.s.d(new byte[]{95, 80}, "2f5495");

    public static boolean a(Context context, String str) {
        boolean z = false;
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(ijiami_1011.s.s.s.d(new byte[]{87, 92, 95, Ascii.US, 73, 88, 0, 10, 95, 89, Ascii.EM, 11, 85, 65, 89, 84, 69}, "432111"), 128).metaData;
            if (bundle == null) {
                return false;
            }
            z = bundle.getBoolean(str);
            m.a(f6802a, ijiami_1011.s.s.s.d(new byte[]{80, 81, Ascii.SYN, 38, 94, 14, 13, 0, 83, 94, 122, 3, 67, 85, 38, 5, 69, 0, 65, 14, 87, 73, 10}, "74bd1a") + str + ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 70, 79, 89, 95, Ascii.ETB, 4, 88}, "9f983b") + z);
            return z;
        } catch (PackageManager.NameNotFoundException e) {
            m.b(f6802a, ijiami_1011.s.s.s.d(new byte[]{94, 80, Ascii.SYN, 116, 12, 86, 13, 0, 83, 94, 122, 3, 77, 84, 38, 87, Ascii.ETB, 88, 65, 0, SignedBytes.MAX_POWER_OF_TWO, 66, 88, Ascii.DC4}, "95b6c9"), e);
            return z;
        }
    }
}
