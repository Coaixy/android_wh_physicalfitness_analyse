package com.miui.zeus.safe.sdk.config;

import android.view.accessibility.AccessibilityManager;
import com.google.common.base.Ascii;
import com.miui.zeus.safe.sdk.a;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class AccessibilityConfig {
    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) a.a().getSystemService(s.d(new byte[]{85, 80, 84, 92, Ascii.ETB, Ascii.SYN, 8, 7, 91, 92, 94, Ascii.DC2, 77}, "4379de"));
        if (accessibilityManager == null) {
            return false;
        }
        return accessibilityManager.isEnabled();
    }
}
