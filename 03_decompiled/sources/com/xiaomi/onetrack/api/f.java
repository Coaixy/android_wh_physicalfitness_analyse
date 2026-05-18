package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.Configuration;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static final int f11896a = 1;
    private static final int b = 2;
    private static final int c = 4;
    private static final int d = 8;
    private static final int e = 16;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public static int a(Configuration configuration) {
        if (configuration == null) {
            return 0;
        }
        boolean isGAIDEnable = configuration.isGAIDEnable();
        boolean z = isGAIDEnable;
        if (configuration.isIMSIEnable()) {
            z = (isGAIDEnable ? 1 : 0) | 2;
        }
        boolean z2 = z;
        if (configuration.isIMEIEnable()) {
            z2 = (z ? 1 : 0) | 4;
        }
        ?? r0 = z2;
        if (configuration.isExceptionCatcherEnable()) {
            r0 = (z2 ? 1 : 0) | 8;
        }
        return configuration.isOverrideMiuiRegionSetting() ? r0 | 16 : r0;
    }
}
