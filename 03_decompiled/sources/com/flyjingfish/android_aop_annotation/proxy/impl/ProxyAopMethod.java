package com.flyjingfish.android_aop_annotation.proxy.impl;

import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import com.flyjingfish.android_aop_annotation.AopMethod;
import com.flyjingfish.android_aop_annotation.proxy.ProxyType;
import com.meizu.cloud.pushsdk.constants.SerializeConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.Parameter;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J'\u00102\u001a\u0004\u0018\u0001H3\"\b\b\u0000\u00103*\u00020\b2\f\u00104\u001a\b\u0012\u0004\u0012\u0002H30\fH\u0016¢\u0006\u0002\u00105R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001e\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0018\u0010.\u001a\u0006\u0012\u0002\b\u00030\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u00066"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/proxy/impl/ProxyAopMethod;", "Lcom/flyjingfish/android_aop_annotation/AopMethod;", "aopMethod", "type", "Lcom/flyjingfish/android_aop_annotation/proxy/ProxyType;", "(Lcom/flyjingfish/android_aop_annotation/AopMethod;Lcom/flyjingfish/android_aop_annotation/proxy/ProxyType;)V", "annotations", "", "", "getAnnotations", "()[Ljava/lang/annotation/Annotation;", "declaringClass", "Ljava/lang/Class;", "getDeclaringClass", "()Ljava/lang/Class;", "genericParameterTypes", "Ljava/lang/reflect/Type;", "getGenericParameterTypes", "()[Ljava/lang/reflect/Type;", "genericReturnType", "getGenericReturnType", "()Ljava/lang/reflect/Type;", "isLambda", "", "()Z", "modifiers", "", "getModifiers", "()I", "name", "", "getName", "()Ljava/lang/String;", "parameterAnnotations", "getParameterAnnotations", "()[[Ljava/lang/annotation/Annotation;", "parameterNames", "getParameterNames", "()[Ljava/lang/String;", "parameterTypes", "getParameterTypes", "()[Ljava/lang/Class;", SerializeConstants.PARAMS, "Ljava/lang/reflect/Parameter;", "getParameters", "()[Ljava/lang/reflect/Parameter;", "returnType", "getReturnType", "getType", "()Lcom/flyjingfish/android_aop_annotation/proxy/ProxyType;", "getAnnotation", ExifInterface.GPS_DIRECTION_TRUE, "annotationClass", "(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class ProxyAopMethod implements AopMethod {

    @NotNull
    private final AopMethod aopMethod;

    @Nullable
    private final ProxyType type;

    public ProxyAopMethod(@NotNull AopMethod aopMethod, @Nullable ProxyType proxyType) {
        Intrinsics.checkNotNullParameter(aopMethod, "aopMethod");
        this.aopMethod = aopMethod;
        this.type = proxyType;
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @Nullable
    public <T extends Annotation> T getAnnotation(@NotNull Class<T> annotationClass) {
        Intrinsics.checkNotNullParameter(annotationClass, "annotationClass");
        return (T) this.aopMethod.getAnnotation(annotationClass);
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @NotNull
    public Annotation[] getAnnotations() {
        return this.aopMethod.getAnnotations();
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @NotNull
    public Class<?> getDeclaringClass() {
        return this.aopMethod.getDeclaringClass();
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @NotNull
    public Type[] getGenericParameterTypes() {
        Type[] genericParameterTypes = this.aopMethod.getGenericParameterTypes();
        if (this.type == ProxyType.METHOD) {
            return (genericParameterTypes.length == 0) ^ true ? (Type[]) ArraysKt.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length) : genericParameterTypes;
        }
        return genericParameterTypes;
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @NotNull
    public Type getGenericReturnType() {
        return this.aopMethod.getGenericReturnType();
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    public int getModifiers() {
        if (this.type == null) {
            return this.aopMethod.getModifiers();
        }
        throw new IllegalArgumentException("不支持此操作");
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @NotNull
    public String getName() {
        return this.aopMethod.getName();
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @NotNull
    public Annotation[][] getParameterAnnotations() {
        Annotation[][] parameterAnnotations = this.aopMethod.getParameterAnnotations();
        if (this.type == ProxyType.METHOD) {
            return (parameterAnnotations.length == 0) ^ true ? (Annotation[][]) ArraysKt.copyOfRange(parameterAnnotations, 1, parameterAnnotations.length) : parameterAnnotations;
        }
        return parameterAnnotations;
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @NotNull
    public String[] getParameterNames() {
        if (this.type == ProxyType.METHOD) {
            if (!(this.aopMethod.getParameterNames().length == 0)) {
                return (String[]) ArraysKt.copyOfRange(this.aopMethod.getParameterNames(), 1, this.aopMethod.getParameterNames().length);
            }
        }
        return this.aopMethod.getParameterNames();
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @NotNull
    public Class<?>[] getParameterTypes() {
        Class<?>[] parameterTypes = this.aopMethod.getParameterTypes();
        if (this.type == ProxyType.METHOD) {
            return (parameterTypes.length == 0) ^ true ? (Class[]) ArraysKt.copyOfRange(parameterTypes, 1, parameterTypes.length) : parameterTypes;
        }
        return parameterTypes;
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @RequiresApi(api = 26)
    @NotNull
    public Parameter[] getParameters() {
        Parameter[] parameters = this.aopMethod.getParameters();
        if (this.type == ProxyType.METHOD) {
            return (parameters.length == 0) ^ true ? (Parameter[]) ArraysKt.copyOfRange(parameters, 1, parameters.length) : parameters;
        }
        return parameters;
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    @NotNull
    public Class<?> getReturnType() {
        return this.aopMethod.getReturnType();
    }

    @Nullable
    public final ProxyType getType() {
        return this.type;
    }

    @Override // com.flyjingfish.android_aop_annotation.AopMethod
    /* renamed from: isLambda */
    public boolean getMLambda() {
        throw new IllegalArgumentException("不支持此操作");
    }
}
