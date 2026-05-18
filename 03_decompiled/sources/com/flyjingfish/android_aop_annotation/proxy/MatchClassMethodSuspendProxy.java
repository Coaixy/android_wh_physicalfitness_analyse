package com.flyjingfish.android_aop_annotation.proxy;

import com.cdo.oaps.ad.Launcher;
import com.flyjingfish.android_aop_annotation.ProceedJoinPoint;
import com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend;
import com.flyjingfish.android_aop_annotation.base.MatchClassMethodSuspend;
import com.flyjingfish.android_aop_annotation.proxy.impl.ProceedJoinPointProxy;
import com.flyjingfish.android_aop_annotation.proxy.impl.ProceedJoinPointSuspendProxy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/proxy/MatchClassMethodSuspendProxy;", "Lcom/flyjingfish/android_aop_annotation/base/MatchClassMethodSuspend;", "()V", Launcher.Method.INVOKE_CALLBACK, "", "joinPoint", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;", "methodName", "", "invokeProxy", "invokeSuspend", "", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPointSuspend;", "(Lcom/flyjingfish/android_aop_annotation/ProceedJoinPointSuspend;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeSuspendProxy", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class MatchClassMethodSuspendProxy implements MatchClassMethodSuspend {
    public static /* synthetic */ Object invokeSuspend$suspendImpl(MatchClassMethodSuspendProxy matchClassMethodSuspendProxy, ProceedJoinPointSuspend proceedJoinPointSuspend, String str, Continuation<? super Unit> continuation) {
        Object invokeSuspendProxy = matchClassMethodSuspendProxy.invokeSuspendProxy(new ProceedJoinPointSuspendProxy(proceedJoinPointSuspend), str, continuation);
        return invokeSuspendProxy == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? invokeSuspendProxy : Unit.INSTANCE;
    }

    @Override // com.flyjingfish.android_aop_annotation.base.MatchClassMethodSuspend, com.flyjingfish.android_aop_annotation.base.MatchClassMethod
    @Nullable
    public Object invoke(@NotNull ProceedJoinPoint joinPoint, @NotNull String methodName) {
        Intrinsics.checkNotNullParameter(joinPoint, "joinPoint");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return invokeProxy(new ProceedJoinPointProxy(joinPoint), methodName);
    }

    @Nullable
    public abstract Object invokeProxy(@NotNull ProceedJoinPoint joinPoint, @NotNull String methodName);

    @Override // com.flyjingfish.android_aop_annotation.base.MatchClassMethodSuspend
    @Nullable
    public Object invokeSuspend(@NotNull ProceedJoinPointSuspend proceedJoinPointSuspend, @NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        return invokeSuspend$suspendImpl(this, proceedJoinPointSuspend, str, continuation);
    }

    @Nullable
    public abstract Object invokeSuspendProxy(@NotNull ProceedJoinPointSuspend proceedJoinPointSuspend, @NotNull String str, @NotNull Continuation<? super Unit> continuation);
}
