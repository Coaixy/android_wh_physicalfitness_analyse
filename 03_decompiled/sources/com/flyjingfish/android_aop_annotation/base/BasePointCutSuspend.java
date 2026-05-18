package com.flyjingfish.android_aop_annotation.base;

import androidx.exifinterface.media.ExifInterface;
import com.cdo.oaps.ad.Launcher;
import com.flyjingfish.android_aop_annotation.ProceedJoinPoint;
import com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003J\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\tJ!\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\b\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/base/BasePointCutSuspend;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/flyjingfish/android_aop_annotation/base/BasePointCut;", Launcher.Method.INVOKE_CALLBACK, "", "joinPoint", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;", "anno", "(Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;Ljava/lang/annotation/Annotation;)Ljava/lang/Object;", "invokeSuspend", "", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPointSuspend;", "(Lcom/flyjingfish/android_aop_annotation/ProceedJoinPointSuspend;Ljava/lang/annotation/Annotation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface BasePointCutSuspend<T extends Annotation> extends BasePointCut<T> {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static <T extends Annotation> Object invoke(@NotNull BasePointCutSuspend<T> basePointCutSuspend, @NotNull ProceedJoinPoint joinPoint, @NotNull T anno) throws Throwable {
            Intrinsics.checkNotNullParameter(joinPoint, "joinPoint");
            Intrinsics.checkNotNullParameter(anno, "anno");
            return joinPoint.proceed();
        }
    }

    @Override // com.flyjingfish.android_aop_annotation.base.BasePointCut
    @Nullable
    Object invoke(@NotNull ProceedJoinPoint joinPoint, @NotNull T anno) throws Throwable;

    @Nullable
    Object invokeSuspend(@NotNull ProceedJoinPointSuspend proceedJoinPointSuspend, @NotNull T t, @NotNull Continuation<? super Unit> continuation) throws Throwable;
}
