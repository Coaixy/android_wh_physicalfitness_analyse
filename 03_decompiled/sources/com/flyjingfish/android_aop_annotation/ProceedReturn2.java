package com.flyjingfish.android_aop_annotation;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H'¨\u0006\u0004"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/ProceedReturn2;", "", "getReturnType", "Ljava/lang/Class;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface ProceedReturn2 {
    @Deprecated(message = "这个方法即将删除，请使用 ProceedJoinPoint 的 targetMethod.returnType", replaceWith = @ReplaceWith(expression = "joinPoint.targetMethod.returnType", imports = {}))
    @Nullable
    Class<?> getReturnType();
}
