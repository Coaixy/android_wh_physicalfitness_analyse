package com.flyjingfish.android_aop_annotation.base;

import androidx.exifinterface.media.ExifInterface;
import com.cdo.oaps.ad.Launcher;
import com.flyjingfish.android_aop_annotation.ProceedJoinPoint;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/base/BasePointCut;", ExifInterface.GPS_DIRECTION_TRUE, "", "", Launcher.Method.INVOKE_CALLBACK, "joinPoint", "Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;", "anno", "(Lcom/flyjingfish/android_aop_annotation/ProceedJoinPoint;Ljava/lang/annotation/Annotation;)Ljava/lang/Object;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface BasePointCut<T extends Annotation> {
    @Nullable
    Object invoke(@NotNull ProceedJoinPoint joinPoint, @NotNull T anno) throws Throwable;
}
