package com.flyjingfish.android_aop_core.utils;

import com.flyjingfish.android_aop_core.AndroidAopContentProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/flyjingfish/android_aop_core/utils/DebugUtils;", "", "()V", "debug", "", "init", "isApkInDebug", "isDebug", "android-aop-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class DebugUtils {

    @NotNull
    public static final DebugUtils INSTANCE = new DebugUtils();
    private static boolean debug;
    private static boolean init;

    private DebugUtils() {
    }

    private final boolean isApkInDebug() {
        try {
            return (AndroidAopContentProvider.INSTANCE.getAppContext().getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean isDebug() {
        if (init) {
            return debug;
        }
        boolean isApkInDebug = isApkInDebug();
        debug = isApkInDebug;
        init = true;
        return isApkInDebug;
    }
}
