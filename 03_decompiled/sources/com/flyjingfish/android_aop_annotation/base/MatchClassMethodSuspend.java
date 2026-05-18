package com.flyjingfish.android_aop_annotation.base;

import com.cdo.oaps.ad.Launcher;
import com.flyjingfish.android_aop_annotation.ProceedJoinPoint;
import com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J!\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/base/MatchClassMethodSuspend;", "Lcom/flyjingfish/android_aop_annotation/base/MatchClassMethod;", Launcher.Method.INVOKE_CALLBACK, "", "joinPoint", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;", "methodName", "", "invokeSuspend", "", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPointSuspend;", "(Lcom/flyjingfish/android_aop_annotation/ProceedJoinPointSuspend;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface MatchClassMethodSuspend extends MatchClassMethod {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static Object invoke(@NotNull MatchClassMethodSuspend matchClassMethodSuspend, @NotNull ProceedJoinPoint joinPoint, @NotNull String methodName) throws Throwable {
            Intrinsics.checkNotNullParameter(joinPoint, "joinPoint");
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            return joinPoint.proceed();
        }
    }

    @Override // com.flyjingfish.android_aop_annotation.base.MatchClassMethod
    @Nullable
    Object invoke(@NotNull ProceedJoinPoint joinPoint, @NotNull String methodName) throws Throwable;

    @Nullable
    Object invokeSuspend(@NotNull ProceedJoinPointSuspend proceedJoinPointSuspend, @NotNull String str, @NotNull Continuation<? super Unit> continuation) throws Throwable;
}
