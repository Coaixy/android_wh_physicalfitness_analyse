package com.miui.zeus.safe.sdk.config;

import android.content.Intent;
import android.content.IntentFilter;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.safe.sdk.a;
import ijiami_1011.s.s.s;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BatteryConfig {

    public static class BatteryInfo {
        private int batteryLevel;
        private int batteryPlugged;
        private int batteryStatus;

        public BatteryInfo(int i, int i2, int i3) {
            this.batteryLevel = i;
            this.batteryStatus = i2;
            this.batteryPlugged = i3;
        }

        public int getBatteryLevel() {
            return this.batteryLevel;
        }

        public int getBatteryPlugged() {
            return this.batteryPlugged;
        }

        public int getBatteryStatus() {
            return this.batteryStatus;
        }
    }

    public BatteryInfo getBatteryInfo() {
        int i;
        int i2;
        Intent registerReceiver = a.a().registerReceiver(null, new IntentFilter(s.d(new byte[]{3, 90, 82, Ascii.SYN, 9, 13, 5, 75, 91, 94, 67, 3, 12, SignedBytes.MAX_POWER_OF_TWO, Ascii.CAN, 5, 5, 16, 8, 10, 92, Ascii.RS, 117, 39, 54, 96, 115, 54, Utf8.REPLACEMENT_BYTE, 59, 34, 45, 115, 126, 112, 35, 38}, "b46dfd")));
        int i3 = -1;
        if (registerReceiver != null) {
            int intExtra = registerReceiver.getIntExtra(s.d(new byte[]{94, 83, 68, 81, 9}, "2624e5"), -1);
            int intExtra2 = registerReceiver.getIntExtra(s.d(new byte[]{Ascii.SYN, 6, 81, 91, 4}, "ee07a6"), -1);
            i = registerReceiver.getIntExtra(s.d(new byte[]{Ascii.ETB, 76, 83, Ascii.NAK, Ascii.SYN, 65}, "d82ac2"), -1);
            int i4 = (intExtra < 0 || intExtra2 <= 0) ? -1 : (intExtra * 100) / intExtra2;
            i2 = registerReceiver.getIntExtra(s.d(new byte[]{70, 95, 16, 87, 2, 3, 5}, "63e0ef"), -1);
            i3 = i4;
        } else {
            i = 1;
            i2 = -1;
        }
        return new BatteryInfo(i3, i, i2);
    }
}
