package com.flyjingfish.android_aop_annotation;

import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import com.meizu.cloud.pushsdk.constants.SerializeConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.Parameter;
import java.lang.reflect.Type;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J'\u0010,\u001a\u0004\u0018\u0001H-\"\b\b\u0000\u0010-*\u00020\u00042\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H-0\bH&¢\u0006\u0002\u0010/R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0012\u0010\u0019\u001a\u00020\u001aX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001c\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0016\u0010*\u001a\u0006\u0012\u0002\b\u00030\bX¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\n¨\u00060"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/AopMethod;", "", "annotations", "", "", "getAnnotations", "()[Ljava/lang/annotation/Annotation;", "declaringClass", "Ljava/lang/Class;", "getDeclaringClass", "()Ljava/lang/Class;", "genericParameterTypes", "Ljava/lang/reflect/Type;", "getGenericParameterTypes", "()[Ljava/lang/reflect/Type;", "genericReturnType", "getGenericReturnType", "()Ljava/lang/reflect/Type;", "isLambda", "", "()Z", "modifiers", "", "getModifiers", "()I", "name", "", "getName", "()Ljava/lang/String;", "parameterAnnotations", "getParameterAnnotations", "()[[Ljava/lang/annotation/Annotation;", "parameterNames", "getParameterNames", "()[Ljava/lang/String;", "parameterTypes", "getParameterTypes", "()[Ljava/lang/Class;", SerializeConstants.PARAMS, "Ljava/lang/reflect/Parameter;", "getParameters", "()[Ljava/lang/reflect/Parameter;", "returnType", "getReturnType", "getAnnotation", ExifInterface.GPS_DIRECTION_TRUE, "annotationClass", "(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public interface AopMethod {
    @Nullable
    <T extends Annotation> T getAnnotation(@NotNull Class<T> annotationClass);

    @NotNull
    Annotation[] getAnnotations();

    @NotNull
    Class<?> getDeclaringClass();

    @NotNull
    Type[] getGenericParameterTypes();

    @NotNull
    Type getGenericReturnType();

    int getModifiers();

    @NotNull
    String getName();

    @NotNull
    Annotation[][] getParameterAnnotations();

    @NotNull
    String[] getParameterNames();

    @NotNull
    Class<?>[] getParameterTypes();

    @RequiresApi(api = 26)
    @NotNull
    Parameter[] getParameters();

    @NotNull
    Class<?> getReturnType();

    boolean isLambda();
}
