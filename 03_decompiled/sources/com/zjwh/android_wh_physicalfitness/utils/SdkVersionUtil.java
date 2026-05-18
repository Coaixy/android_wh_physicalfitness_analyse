package com.zjwh.android_wh_physicalfitness.utils;

import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u00020\u0004H\u0007J\b\u0010\t\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/SdkVersionUtil;", "", "()V", "greaterOrEqualM", "", "greaterOrEqualN", "greaterOrEqualO", "greaterOrEqualP", "greaterOrEqualQ", "greaterOrEqualS", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SdkVersionUtil {

    @NotNull
    public static final SdkVersionUtil INSTANCE = new SdkVersionUtil();

    private SdkVersionUtil() {
    }

    @JvmStatic
    public static final boolean greaterOrEqualM() {
        return true;
    }

    @JvmStatic
    public static final boolean greaterOrEqualN() {
        return true;
    }

    @JvmStatic
    public static final boolean greaterOrEqualO() {
        return true;
    }

    @JvmStatic
    public static final boolean greaterOrEqualP() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @JvmStatic
    public static final boolean greaterOrEqualQ() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @JvmStatic
    public static final boolean greaterOrEqualS() {
        return Build.VERSION.SDK_INT >= 31;
    }
}
