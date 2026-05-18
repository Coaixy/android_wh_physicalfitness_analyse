package com.flyjingfish.android_aop_annotation.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0003\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/utils/AndroidAOPDebugUtils;", "", "()V", "init", "", "value", "isApkDebug", "()Z", "setApkDebug", "(Z)V", "", "init$android_aop_annotation", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class AndroidAOPDebugUtils {

    @NotNull
    public static final AndroidAOPDebugUtils INSTANCE = new AndroidAOPDebugUtils();
    private static boolean init;
    private static boolean isApkDebug;

    private AndroidAOPDebugUtils() {
    }

    public final void init$android_aop_annotation() {
        try {
            Class.forName("com.flyjingfish.android_aop_core.utils.AnnotationInit");
        } catch (Throwable unused) {
        }
        init = true;
    }

    public final boolean isApkDebug() {
        return isApkDebug;
    }

    public final void setApkDebug(boolean z) {
        if (init) {
            throw new IllegalStateException("isApkDebug can only be set once");
        }
        isApkDebug = z;
    }
}
