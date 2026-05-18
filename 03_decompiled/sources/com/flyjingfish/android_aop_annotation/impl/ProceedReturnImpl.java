package com.flyjingfish.android_aop_annotation.impl;

import com.flyjingfish.android_aop_annotation.Conversions;
import com.flyjingfish.android_aop_annotation.ProceedReturn;
import com.flyjingfish.android_aop_annotation.ProceedReturn2;
import com.flyjingfish.android_aop_annotation.impl.ProceedReturnImpl;
import com.flyjingfish.android_aop_annotation.utils.HandlerUtils;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import com.flyjingfish.android_aop_annotation.utils.Utils;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000e\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004H\u0017J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0016J'\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0016\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010\u001aJ\n\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0015\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\u001eJ\u0017\u0010\u001f\u001a\u00020\u001d2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0002\b J\u0017\u0010!\u001a\u00020\u001d2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\"J\u001b\u0010#\u001a\u00020\u001d2\f\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004H\u0000¢\u0006\u0002\b%J\u0017\u0010&\u001a\u00020\u001d2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b'J\u0017\u0010(\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0002\b)J\u0017\u0010(\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b)R\u001a\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/impl/ProceedReturnImpl;", "Lcom/flyjingfish/android_aop_annotation/ProceedReturn2;", "Lcom/flyjingfish/android_aop_annotation/ProceedReturn;", "targetClass", "Ljava/lang/Class;", "args", "", "", "target", "(Ljava/lang/Class;[Ljava/lang/Object;Ljava/lang/Object;)V", "[Ljava/lang/Object;", "hasNext", "", "onInvokeListener", "Lcom/flyjingfish/android_aop_annotation/impl/OnInvokeListener;", "originalMethod", "Ljava/lang/reflect/Method;", "returnType", "staticMethod", "targetInvokeMethod", "Lcom/flyjingfish/android_aop_annotation/utils/InvokeMethod;", "targetMethod", "getReturnType", "getReturnTypeClassName", "", "proceed", "([Ljava/lang/Object;)Ljava/lang/Object;", "realProceed", "setHasNext", "", "setHasNext$android_aop_annotation", "setOnInvokeListener", "setOnInvokeListener$android_aop_annotation", "setOriginalMethod", "setOriginalMethod$android_aop_annotation", "setReturnType", "clazz", "setReturnType$android_aop_annotation", "setStaticMethod", "setStaticMethod$android_aop_annotation", "setTargetMethod", "setTargetMethod$android_aop_annotation", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class ProceedReturnImpl implements ProceedReturn2, ProceedReturn {

    @Nullable
    private final Object[] args;
    private boolean hasNext;

    @Nullable
    private OnInvokeListener onInvokeListener;

    @Nullable
    private Method originalMethod;

    @Nullable
    private Class<?> returnType;

    @Nullable
    private Method staticMethod;

    @Nullable
    private final Object target;

    @NotNull
    private final Class<?> targetClass;

    @Nullable
    private InvokeMethod targetInvokeMethod;

    @Nullable
    private Method targetMethod;

    public ProceedReturnImpl(@NotNull Class<?> targetClass, @Nullable Object[] objArr, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        this.targetClass = targetClass;
        this.args = objArr;
        this.target = obj;
    }

    private final String getReturnTypeClassName() {
        Object m863constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object obj = this.target;
            String str = "";
            if (obj != null) {
                Type[] types = obj.getClass().getGenericInterfaces();
                Intrinsics.checkNotNullExpressionValue(types, "types");
                if (!(types.length == 0)) {
                    Type type = types[0];
                    if (type instanceof ParameterizedType) {
                        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                        if (actualTypeArguments.length >= 2) {
                            Type type2 = actualTypeArguments[1];
                            if (type2 instanceof ParameterizedType) {
                                Type[] continuationTypeArguments = ((ParameterizedType) type2).getActualTypeArguments();
                                Intrinsics.checkNotNullExpressionValue(continuationTypeArguments, "continuationTypeArguments");
                                if (continuationTypeArguments.length > 0) {
                                    str = new Regex("\\? super ").replace(continuationTypeArguments[0].toString(), "");
                                }
                            }
                        }
                    }
                }
            }
            m863constructorimpl = Result.m863constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m863constructorimpl = Result.m863constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m869isFailureimpl(m863constructorimpl)) {
            m863constructorimpl = null;
        }
        return (String) m863constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void proceed$lambda$2$lambda$1(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "$it");
        throw Utils.INSTANCE.getRealRuntimeException(it);
    }

    private final Object realProceed() {
        Object[] objArr = this.args;
        Intrinsics.checkNotNull(objArr);
        return proceed(Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedReturn2
    @Deprecated(message = "这个方法即将删除，请使用 ProceedJoinPoint 的 targetMethod.returnType", replaceWith = @ReplaceWith(expression = "joinPoint.targetMethod.returnType", imports = {}))
    @Nullable
    public Class<?> getReturnType() {
        Class<?> cls = this.returnType;
        if (cls != null) {
            return cls;
        }
        String returnTypeClassName = getReturnTypeClassName();
        if (returnTypeClassName != null && returnTypeClassName.length() != 0) {
            Class<?> class_ = Conversions.getClass_(returnTypeClassName);
            this.returnType = class_;
            return class_;
        }
        Method method = this.targetMethod;
        Intrinsics.checkNotNull(method);
        Class<?> returnType = method.getReturnType();
        this.returnType = returnType;
        return returnType;
    }

    @Override // com.flyjingfish.android_aop_annotation.ProceedReturn
    @Nullable
    public Object proceed() {
        return realProceed();
    }

    public final void setHasNext$android_aop_annotation(boolean hasNext) {
        this.hasNext = hasNext;
    }

    public final void setOnInvokeListener$android_aop_annotation(@Nullable OnInvokeListener onInvokeListener) {
        this.onInvokeListener = onInvokeListener;
    }

    public final void setOriginalMethod$android_aop_annotation(@Nullable Method originalMethod) {
        this.originalMethod = originalMethod;
    }

    public final void setReturnType$android_aop_annotation(@Nullable Class<?> clazz) {
        this.returnType = clazz;
    }

    public final void setStaticMethod$android_aop_annotation(@Nullable Method staticMethod) {
        this.staticMethod = staticMethod;
    }

    public final void setTargetMethod$android_aop_annotation(@Nullable Method targetMethod) {
        this.targetMethod = targetMethod;
    }

    private final Object proceed(Object... args) {
        Object m863constructorimpl;
        Object invoke;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object obj = null;
            if (this.hasNext) {
                OnInvokeListener onInvokeListener = this.onInvokeListener;
                if (onInvokeListener != null) {
                    Intrinsics.checkNotNull(onInvokeListener);
                    obj = onInvokeListener.onInvoke();
                }
            } else {
                InvokeMethod invokeMethod = this.targetInvokeMethod;
                if (invokeMethod != null) {
                    Intrinsics.checkNotNull(invokeMethod);
                    invoke = invokeMethod.invoke(this.target, args);
                } else {
                    Method method = this.staticMethod;
                    if (method != null) {
                        Intrinsics.checkNotNull(method);
                        invoke = method.invoke(null, this.target, args);
                    } else {
                        Method method2 = this.targetMethod;
                        Intrinsics.checkNotNull(method2);
                        invoke = method2.invoke(this.target, Arrays.copyOf(args, args.length));
                    }
                }
                obj = invoke;
            }
            m863constructorimpl = Result.m863constructorimpl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m863constructorimpl = Result.m863constructorimpl(ResultKt.createFailure(th));
        }
        final Throwable m866exceptionOrNullimpl = Result.m866exceptionOrNullimpl(m863constructorimpl);
        if (m866exceptionOrNullimpl == null) {
            return m863constructorimpl;
        }
        HandlerUtils.INSTANCE.post(new Runnable() { // from class: xj0
            @Override // java.lang.Runnable
            public final void run() {
                ProceedReturnImpl.proceed$lambda$2$lambda$1(m866exceptionOrNullimpl);
            }
        });
        return Unit.INSTANCE;
    }

    public final void setTargetMethod$android_aop_annotation(@Nullable InvokeMethod targetMethod) {
        this.targetInvokeMethod = targetMethod;
    }
}
