package com.flyjingfish.android_aop_annotation;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface ProceedJoinPoint {
    @Nullable
    Object[] getArgs();

    @Nullable
    Object[] getOriginalArgs();

    @Nullable
    Object getTarget();

    @NonNull
    Class<?> getTargetClass();

    @NonNull
    AopMethod getTargetMethod();

    @Nullable
    Object proceed() throws Throwable;

    @Nullable
    Object proceed(Object... objArr) throws Throwable;
}
