package com.miui.zeus.safe.sdk.config;

import android.provider.Settings;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.safe.sdk.a;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class DevelopmentConfig {
    public boolean isOpenDevelopmentSetting() {
        return Settings.Secure.getInt(a.a().getContentResolver(), s.d(new byte[]{85, 85, Ascii.NAK, 81, 95, 94, 17, 8, 87, 94, 67, 57, 66, 85, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 90, 95, 6, Ascii.SYN, 109, 85, 89, 7, 83, 92, 6, 80}, "10c431"), 0) != 0;
    }

    public boolean isOpenUSBDebugSetting() {
        return Settings.Secure.getInt(a.a().getContentResolver(), s.d(new byte[]{88, 84, 90, 107, 7, 89, 0, 7, 94, 85, 83}, "9084b7"), 0) != 0;
    }
}
