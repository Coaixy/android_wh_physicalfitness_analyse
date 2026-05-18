package com.flyjingfish.android_aop_annotation;

import com.flyjingfish.android_aop_annotation.base.OnSuspendReturnListener;
import com.flyjingfish.android_aop_annotation.base.OnSuspendReturnListener2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J/\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0007\"\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\nH&J/\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\n2\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0007\"\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/ProceedJoinPointSuspend;", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;", "proceed", "", "onSuspendReturnListener", "Lcom/flyjingfish/android_aop_annotation/base/OnSuspendReturnListener;", "args", "", "(Lcom/flyjingfish/android_aop_annotation/base/OnSuspendReturnListener;[Ljava/lang/Object;)Ljava/lang/Object;", "proceedIgnoreOther", "Lcom/flyjingfish/android_aop_annotation/base/OnSuspendReturnListener2;", "(Lcom/flyjingfish/android_aop_annotation/base/OnSuspendReturnListener2;[Ljava/lang/Object;)Ljava/lang/Object;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface ProceedJoinPointSuspend extends ProceedJoinPoint {
    @Nullable
    Object proceed(@NotNull OnSuspendReturnListener onSuspendReturnListener) throws Throwable;

    @Nullable
    Object proceed(@NotNull OnSuspendReturnListener onSuspendReturnListener, @NotNull Object... args) throws Throwable;

    @Nullable
    Object proceedIgnoreOther(@NotNull OnSuspendReturnListener2 onSuspendReturnListener) throws Throwable;

    @Nullable
    Object proceedIgnoreOther(@NotNull OnSuspendReturnListener2 onSuspendReturnListener, @NotNull Object... args) throws Throwable;
}
