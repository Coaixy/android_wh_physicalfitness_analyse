package com.miui.zeus.safe.sdk;

import android.content.Context;
import com.miui.zeus.safe.sdk.config.AccessibilityConfig;
import com.miui.zeus.safe.sdk.config.BatteryConfig;
import com.miui.zeus.safe.sdk.config.DevelopmentConfig;
import com.miui.zeus.safe.sdk.config.HookConfig;
import com.miui.zeus.safe.sdk.config.RootConfig;
import com.miui.zeus.safe.sdk.config.UsbConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class MSafeHelper {
    private MSafeHelper() {
    }

    public static AccessibilityConfig getAccessibilityConfig() {
        return new AccessibilityConfig();
    }

    public static BatteryConfig getBatteryConfig() {
        return new BatteryConfig();
    }

    public static DevelopmentConfig getDevelopmentConfig() {
        return new DevelopmentConfig();
    }

    public static HookConfig getHookConfig() {
        return new HookConfig();
    }

    public static RootConfig getRootConfig() {
        return new RootConfig();
    }

    public static UsbConfig getUsbConfig() {
        return new UsbConfig();
    }

    public static void init(Context context) {
        if (context != null) {
            a.f7003a = context.getApplicationContext();
        }
    }
}
