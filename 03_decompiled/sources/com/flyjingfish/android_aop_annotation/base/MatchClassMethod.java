package com.flyjingfish.android_aop_annotation.base;

import com.cdo.oaps.ad.Launcher;
import com.flyjingfish.android_aop_annotation.ProceedJoinPoint;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/base/MatchClassMethod;", "", Launcher.Method.INVOKE_CALLBACK, "joinPoint", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;", "methodName", "", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface MatchClassMethod {
    @Nullable
    Object invoke(@NotNull ProceedJoinPoint joinPoint, @NotNull String methodName) throws Throwable;
}
