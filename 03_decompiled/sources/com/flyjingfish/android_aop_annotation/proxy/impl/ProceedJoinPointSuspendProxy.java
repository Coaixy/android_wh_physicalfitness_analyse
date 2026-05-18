package com.flyjingfish.android_aop_annotation.proxy.impl;

import com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend;
import com.flyjingfish.android_aop_annotation.base.OnSuspendReturnListener;
import com.flyjingfish.android_aop_annotation.base.OnSuspendReturnListener2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J/\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\n\"\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\rH\u0016J/\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\r2\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\n\"\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/proxy/impl/ProceedJoinPointSuspendProxy;", "Lcom/flyjingfish/android_aop_annotation/proxy/impl/ProceedJoinPointProxy;", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPointSuspend;", "joinPoint", "(Lcom/flyjingfish/android_aop_annotation/ProceedJoinPointSuspend;)V", "proceed", "", "onSuspendReturnListener", "Lcom/flyjingfish/android_aop_annotation/base/OnSuspendReturnListener;", "args", "", "(Lcom/flyjingfish/android_aop_annotation/base/OnSuspendReturnListener;[Ljava/lang/Object;)Ljava/lang/Object;", "proceedIgnoreOther", "Lcom/flyjingfish/android_aop_annotation/base/OnSuspendReturnListener2;", "(Lcom/flyjingfish/android_aop_annotation/base/OnSuspendReturnListener2;[Ljava/lang/Object;)Ljava/lang/Object;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class ProceedJoinPointSuspendProxy extends ProceedJoinPointProxy implements ProceedJoinPointSuspend {

    @NotNull
    private final ProceedJoinPointSuspend joinPoint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProceedJoinPointSuspendProxy(@NotNull ProceedJoinPointSuspend joinPoint) {
        super(joinPoint);
        Intrinsics.checkNotNullParameter(joinPoint, "joinPoint");
        this.joinPoint = joinPoint;
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend
    @Nullable
    public Object proceed(@NotNull OnSuspendReturnListener onSuspendReturnListener) {
        Intrinsics.checkNotNullParameter(onSuspendReturnListener, "onSuspendReturnListener");
        return this.joinPoint.proceed(onSuspendReturnListener);
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend
    @Nullable
    public Object proceedIgnoreOther(@NotNull OnSuspendReturnListener2 onSuspendReturnListener) {
        Intrinsics.checkNotNullParameter(onSuspendReturnListener, "onSuspendReturnListener");
        return this.joinPoint.proceedIgnoreOther(onSuspendReturnListener);
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend
    @Nullable
    public Object proceed(@NotNull OnSuspendReturnListener onSuspendReturnListener, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(onSuspendReturnListener, "onSuspendReturnListener");
        Intrinsics.checkNotNullParameter(args, "args");
        return this.joinPoint.proceed(onSuspendReturnListener, Arrays.copyOf(args, args.length));
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend
    @Nullable
    public Object proceedIgnoreOther(@NotNull OnSuspendReturnListener2 onSuspendReturnListener, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(onSuspendReturnListener, "onSuspendReturnListener");
        Intrinsics.checkNotNullParameter(args, "args");
        return this.joinPoint.proceedIgnoreOther(onSuspendReturnListener, Arrays.copyOf(args, args.length));
    }
}
