package com.flyjingfish.android_aop_annotation.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/utils/HandlerUtils;", "", "()V", "handler", "Lcom/flyjingfish/android_aop_annotation/utils/HandlerUtils$Handler;", "getHandler", "()Lcom/flyjingfish/android_aop_annotation/utils/HandlerUtils$Handler;", "setHandler", "(Lcom/flyjingfish/android_aop_annotation/utils/HandlerUtils$Handler;)V", "post", "", "runnable", "Ljava/lang/Runnable;", "Handler", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class HandlerUtils {

    @NotNull
    public static final HandlerUtils INSTANCE = new HandlerUtils();

    @Nullable
    private static Handler handler;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/utils/HandlerUtils$Handler;", "", "post", "", "runnable", "Ljava/lang/Runnable;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface Handler {
        void post(@NotNull Runnable runnable);
    }

    private HandlerUtils() {
    }

    @Nullable
    public final Handler getHandler() {
        return handler;
    }

    public final void post(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Handler handler2 = handler;
        if (handler2 != null) {
            handler2.post(runnable);
        }
    }

    public final void setHandler(@Nullable Handler handler2) {
        handler = handler2;
    }
}
