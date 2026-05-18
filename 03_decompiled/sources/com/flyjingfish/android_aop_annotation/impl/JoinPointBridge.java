package com.flyjingfish.android_aop_annotation.impl;

import com.flyjingfish.android_aop_annotation.AopMethod;
import com.flyjingfish.android_aop_annotation.ProceedJoinPoint;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JW\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0012JW\u0010\u0013\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000bH\u0007J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u001a\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u0007¨\u0006\u001d"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/impl/JoinPointBridge;", "", "()V", "getJoinPoint", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;", "targetClass", "Ljava/lang/Class;", "args", "", "target", "isSuspend", "", "targetMethod", "Ljava/lang/reflect/Method;", "invokeMethod", "Lcom/flyjingfish/android_aop_annotation/utils/InvokeMethod;", "aopMethod", "Lcom/flyjingfish/android_aop_annotation/AopMethod;", "(Ljava/lang/Class;[Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/reflect/Method;Lcom/flyjingfish/android_aop_annotation/utils/InvokeMethod;Lcom/flyjingfish/android_aop_annotation/AopMethod;)Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;", "getJoinPointSuspend", "setHasNext", "", "proceedJoinPoint", "hasNext", "setOnInvokeListener", "onInvokeListener", "Lcom/flyjingfish/android_aop_annotation/impl/OnInvokeListener;", "setStaticMethod", "staticMethod", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class JoinPointBridge {

    @NotNull
    public static final JoinPointBridge INSTANCE = new JoinPointBridge();

    private JoinPointBridge() {
    }

    @JvmStatic
    @NotNull
    public static final ProceedJoinPoint getJoinPoint(@NotNull Class<?> targetClass, @Nullable Object[] args, @Nullable Object target, boolean isSuspend, @NotNull Method targetMethod, @Nullable InvokeMethod invokeMethod, @NotNull AopMethod aopMethod) {
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        Intrinsics.checkNotNullParameter(targetMethod, "targetMethod");
        Intrinsics.checkNotNullParameter(aopMethod, "aopMethod");
        return new ProceedJoinPointImpl(targetClass, args, target, isSuspend, targetMethod, invokeMethod, aopMethod);
    }

    @JvmStatic
    @NotNull
    public static final ProceedJoinPoint getJoinPointSuspend(@NotNull Class<?> targetClass, @Nullable Object[] args, @Nullable Object target, boolean isSuspend, @NotNull Method targetMethod, @Nullable InvokeMethod invokeMethod, @NotNull AopMethod aopMethod) {
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        Intrinsics.checkNotNullParameter(targetMethod, "targetMethod");
        Intrinsics.checkNotNullParameter(aopMethod, "aopMethod");
        return new ProceedJoinPointSuspendImpl(targetClass, args, target, isSuspend, targetMethod, invokeMethod, aopMethod);
    }

    @JvmStatic
    public static final void setHasNext(@NotNull ProceedJoinPoint proceedJoinPoint, boolean hasNext) {
        Intrinsics.checkNotNullParameter(proceedJoinPoint, "proceedJoinPoint");
        ((ProceedJoinPointImpl) proceedJoinPoint).setHasNext(hasNext);
    }

    @JvmStatic
    public static final void setOnInvokeListener(@NotNull ProceedJoinPoint proceedJoinPoint, @NotNull OnInvokeListener onInvokeListener) {
        Intrinsics.checkNotNullParameter(proceedJoinPoint, "proceedJoinPoint");
        Intrinsics.checkNotNullParameter(onInvokeListener, "onInvokeListener");
        ((ProceedJoinPointImpl) proceedJoinPoint).setOnInvokeListener(onInvokeListener);
    }

    @JvmStatic
    public static final void setStaticMethod(@NotNull ProceedJoinPoint proceedJoinPoint, @Nullable Method staticMethod) {
        Intrinsics.checkNotNullParameter(proceedJoinPoint, "proceedJoinPoint");
        ((ProceedJoinPointImpl) proceedJoinPoint).setStaticMethod(staticMethod);
    }
}
