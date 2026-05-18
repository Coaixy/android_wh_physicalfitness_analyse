package com.miui.zeus.safe.sdk.config;

import android.content.Intent;
import android.content.IntentFilter;
import com.google.common.base.Ascii;
import com.miui.zeus.safe.sdk.a;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class UsbConfig {

    public static class UsbInfo {
        private boolean isConnected;
        private int usbFunction;

        public UsbInfo(boolean z, int i) {
            this.isConnected = z;
            this.usbFunction = i;
        }

        public int getUsbFunction() {
            return this.usbFunction;
        }

        public boolean isConnected() {
            return this.isConnected;
        }
    }

    public UsbInfo getUsbInfo() {
        boolean z;
        Intent registerReceiver;
        int i = 2;
        boolean z2 = false;
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(s.d(new byte[]{89, 12, 0, 17, 88, 13, 5, 75, 90, 81, 69, 2, 79, 3, Ascii.SYN, 6, Ascii.EM, 17, Ascii.DC2, 7, Ascii.FS, 81, 84, Ascii.DC2, 81, 13, 10, 77, 98, 55, 35, 58, 97, 100, 118, 50, 125}, "8bdc7d"));
            registerReceiver = a.a().registerReceiver(null, intentFilter);
            z = registerReceiver.getBooleanExtra(s.d(new byte[]{5, 10, 8, 95, 84, 84, Ascii.NAK, 0, 86}, "fef117"), false);
            try {
            } catch (Throwable unused) {
                z2 = z;
                z = z2;
                i = -1;
                return new UsbInfo(z, i);
            }
        } catch (Throwable unused2) {
        }
        if (registerReceiver.getBooleanExtra(s.d(new byte[]{88, 67, Ascii.NAK}, "57ee31"), false)) {
            i = 1;
        } else if (!registerReceiver.getBooleanExtra(s.d(new byte[]{72, 67, 66}, "872d37"), false)) {
            if (registerReceiver.getBooleanExtra(s.d(new byte[]{84, 6, 0}, "5bbb84"), false)) {
                i = 3;
            }
            i = -1;
        }
        return new UsbInfo(z, i);
    }
}
