package com.flyjingfish.android_aop_annotation.proxy.impl;

import com.flyjingfish.android_aop_annotation.AopMethod;
import com.flyjingfish.android_aop_annotation.ProceedJoinPoint;
import com.flyjingfish.android_aop_annotation.proxy.ProxyMethod;
import com.flyjingfish.android_aop_annotation.proxy.ProxyType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0016¢\u0006\u0002\u0010\u0012J\u0015\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0016¢\u0006\u0002\u0010\u0012J\n\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0016J\f\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0016J'\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0016\u0010\u0019\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t\"\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0018\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0018\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/proxy/impl/ProceedJoinPointProxy;", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;", "joinPoint", "(Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;)V", "isProxy", "", "proxyAopMethod", "Lcom/flyjingfish/android_aop_annotation/proxy/impl/ProxyAopMethod;", "proxyArgs", "", "", "[Ljava/lang/Object;", "proxyOldArgs", "proxyOriginalArgs", "proxyTarget", "proxyTargetClass", "Ljava/lang/Class;", "getArgs", "()[Ljava/lang/Object;", "getOriginalArgs", "getTarget", "getTargetClass", "getTargetMethod", "Lcom/flyjingfish/android_aop_annotation/AopMethod;", "proceed", "args", "([Ljava/lang/Object;)Ljava/lang/Object;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class ProceedJoinPointProxy implements ProceedJoinPoint {
    private final boolean isProxy;

    @NotNull
    private final ProceedJoinPoint joinPoint;

    @NotNull
    private final ProxyAopMethod proxyAopMethod;

    @NotNull
    private final Object[] proxyArgs;

    @NotNull
    private final Object[] proxyOldArgs;

    @NotNull
    private final Object[] proxyOriginalArgs;

    @Nullable
    private final Object proxyTarget;

    @NotNull
    private final Class<?> proxyTargetClass;

    public ProceedJoinPointProxy(@NotNull ProceedJoinPoint joinPoint) {
        Class<?> targetClass;
        Object[] objArr;
        Intrinsics.checkNotNullParameter(joinPoint, "joinPoint");
        this.joinPoint = joinPoint;
        ProxyMethod proxyMethod = (ProxyMethod) joinPoint.getTargetMethod().getAnnotation(ProxyMethod.class);
        boolean z = proxyMethod != null;
        this.isProxy = z;
        if (proxyMethod == null || (targetClass = proxyMethod.proxyClass()) == null) {
            targetClass = joinPoint.getTargetClass();
            Intrinsics.checkNotNullExpressionValue(targetClass, "joinPoint.targetClass");
        }
        this.proxyTargetClass = targetClass;
        AopMethod targetMethod = joinPoint.getTargetMethod();
        Intrinsics.checkNotNullExpressionValue(targetMethod, "joinPoint.targetMethod");
        Object obj = null;
        ProxyAopMethod proxyAopMethod = new ProxyAopMethod(targetMethod, proxyMethod != null ? proxyMethod.type() : null);
        this.proxyAopMethod = proxyAopMethod;
        if (!z || proxyAopMethod.getType() == ProxyType.STATIC_METHOD) {
            obj = joinPoint.getProxyTarget();
        } else {
            Object[] proxyArgs = joinPoint.getProxyArgs();
            if (proxyArgs != null) {
                obj = proxyArgs[0];
            }
        }
        this.proxyTarget = obj;
        Object[] proxyArgs2 = joinPoint.getProxyArgs();
        if (proxyArgs2 == null || proxyArgs2.length == 0) {
            this.proxyOldArgs = new Object[0];
            objArr = new Object[0];
        } else {
            this.proxyOldArgs = proxyArgs2;
            objArr = (!z || proxyAopMethod.getType() == ProxyType.STATIC_METHOD) ? ArraysKt.copyOfRange(proxyArgs2, 0, proxyArgs2.length) : ArraysKt.copyOfRange(proxyArgs2, 1, proxyArgs2.length);
        }
        this.proxyArgs = objArr;
        this.proxyOriginalArgs = (Object[]) objArr.clone();
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPoint
    @NotNull
    /* renamed from: getArgs, reason: from getter */
    public Object[] getProxyArgs() {
        return this.proxyArgs;
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPoint
    @NotNull
    /* renamed from: getOriginalArgs, reason: from getter */
    public Object[] getProxyOriginalArgs() {
        return this.proxyOriginalArgs;
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPoint
    @Nullable
    /* renamed from: getTarget, reason: from getter */
    public Object getProxyTarget() {
        return this.proxyTarget;
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPoint
    @NotNull
    public Class<?> getTargetClass() {
        return this.proxyTargetClass;
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPoint
    @NotNull
    public AopMethod getTargetMethod() {
        return this.proxyAopMethod;
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPoint
    @Nullable
    public Object proceed() {
        Object[] objArr = this.proxyArgs;
        return proceed(Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPoint
    @Nullable
    public Object proceed(@NotNull Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (!this.isProxy || this.proxyAopMethod.getType() != ProxyType.METHOD) {
            return this.joinPoint.proceed(Arrays.copyOf(args, args.length));
        }
        Object[] objArr = this.proxyOldArgs;
        int length = objArr.length;
        Object[] objArr2 = new Object[length];
        objArr2[0] = objArr[0];
        System.arraycopy(args, 0, objArr2, 1, args.length);
        return this.joinPoint.proceed(Arrays.copyOf(objArr2, length));
    }
}
