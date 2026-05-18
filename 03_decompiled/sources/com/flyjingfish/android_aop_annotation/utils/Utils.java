package com.flyjingfish.android_aop_annotation.utils;

import com.amap.api.col.p0003nsl.nt;
import com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint;
import com.flyjingfish.android_aop_annotation.ProceedReturn;
import com.flyjingfish.android_aop_annotation.base.OnBaseSuspendReturnListener;
import com.flyjingfish.android_aop_annotation.base.OnSuspendReturnListener;
import com.flyjingfish.android_aop_annotation.base.OnSuspendReturnListener2;
import com.flyjingfish.android_aop_annotation.ex.AndroidAOPPointCutNotFoundException;
import com.flyjingfish.android_aop_annotation.utils.Utils;
import com.huawei.openalliance.ad.constant.br;
import com.vivo.push.PushClientConstants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u0001J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\u0017\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/flyjingfish/android_aop_annotation/utils/Utils;", "", "()V", "AOPMethodPattern", "Ljava/util/regex/Pattern;", "InvokeClassPattern", "InvokeStaticClassPattern", "getRealMethodName", "", "methodName", "getRealRuntimeException", "", nt.h, "getStartSuspendObj", "target", "invokeReturn", "proceedReturn", "Lcom/flyjingfish/android_aop_annotation/ProceedReturn;", br.f.s, "Lcom/flyjingfish/android_aop_annotation/base/OnBaseSuspendReturnListener;", "isInvokeClass", "", PushClientConstants.TAG_CLASS_NAME, "isInvokeStaticClass", "android-aop-annotation"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utils.kt\ncom/flyjingfish/android_aop_annotation/utils/Utils\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,157:1\n37#2,2:158\n*S KotlinDebug\n*F\n+ 1 Utils.kt\ncom/flyjingfish/android_aop_annotation/utils/Utils\n*L\n109#1:158,2\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class Utils {

    @NotNull
    private static final Pattern AOPMethodPattern;

    @NotNull
    public static final Utils INSTANCE = new Utils();

    @NotNull
    private static final Pattern InvokeClassPattern;

    @NotNull
    private static final Pattern InvokeStaticClassPattern;

    static {
        Pattern compile = Pattern.compile("\\$\\$.{32}\\$\\$AndroidAOP$");
        Intrinsics.checkNotNullExpressionValue(compile, "compile(\"\\\\$\\\\$.{32}\\\\$\\\\\\$AndroidAOP$\")");
        AOPMethodPattern = compile;
        Pattern compile2 = Pattern.compile("\\$Invoke[a-zA-Z0-9]{32}$");
        Intrinsics.checkNotNullExpressionValue(compile2, "compile(\"\\\\\\$Invoke[a-zA-Z0-9]{32}$\")");
        InvokeClassPattern = compile2;
        Pattern compile3 = Pattern.compile("Invoke[a-zA-Z0-9]{32}$");
        Intrinsics.checkNotNullExpressionValue(compile3, "compile(\"Invoke[a-zA-Z0-9]{32}$\")");
        InvokeStaticClassPattern = compile3;
    }

    private Utils() {
    }

    private final String getRealMethodName(String methodName) {
        if (methodName == null) {
            return null;
        }
        Matcher matcher = AOPMethodPattern.matcher(methodName);
        Intrinsics.checkNotNullExpressionValue(matcher, "AOPMethodPattern.matcher(methodName)");
        return matcher.find() ? matcher.replaceAll("") : methodName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeReturn$lambda$3$lambda$2(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "$it");
        throw it;
    }

    private final boolean isInvokeClass(String className) {
        if (className == null) {
            return false;
        }
        Matcher matcher = InvokeClassPattern.matcher(className);
        Intrinsics.checkNotNullExpressionValue(matcher, "InvokeClassPattern.matcher(className)");
        return matcher.find();
    }

    private final boolean isInvokeStaticClass(String className) {
        if (className == null) {
            return false;
        }
        Matcher matcher = InvokeStaticClassPattern.matcher(className);
        Intrinsics.checkNotNullExpressionValue(matcher, "InvokeStaticClassPattern.matcher(className)");
        return matcher.find();
    }

    @NotNull
    public final Throwable getRealRuntimeException(@NotNull Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof InvocationTargetException) {
            e = ((InvocationTargetException) e).getTargetException();
            Intrinsics.checkNotNullExpressionValue(e, "{\n            e.targetException\n        }");
        }
        StackTraceElement[] stackTrace = e.getStackTrace();
        if (stackTrace != null) {
            List mutableList = ArraysKt.toMutableList(stackTrace);
            Iterator it = mutableList.iterator();
            loop0: while (true) {
                String str = null;
                String str2 = null;
                while (it.hasNext()) {
                    StackTraceElement stackTraceElement = (StackTraceElement) it.next();
                    if (stackTraceElement != null) {
                        Utils utils = INSTANCE;
                        if (!utils.isInvokeClass(stackTraceElement.getClassName())) {
                            if (utils.isInvokeStaticClass(stackTraceElement.getClassName()) && utils.isInvokeClass(stackTraceElement.getMethodName())) {
                                it.remove();
                            } else if (Intrinsics.areEqual(stackTraceElement.getClassName(), Reflection.getOrCreateKotlinClass(AndroidAopJoinPoint.class).getQualifiedName()) && !(e instanceof AndroidAOPPointCutNotFoundException)) {
                                it.remove();
                            } else if (str == null || str2 == null || !Intrinsics.areEqual(stackTraceElement.getClassName(), str) || !Intrinsics.areEqual(stackTraceElement.getMethodName(), str2) || stackTraceElement.getLineNumber() >= 0) {
                                String realMethodName = utils.getRealMethodName(stackTraceElement.getMethodName());
                                if (!Intrinsics.areEqual(realMethodName, stackTraceElement.getMethodName())) {
                                    str = stackTraceElement.getClassName();
                                    try {
                                        Field declaredField = StackTraceElement.class.getDeclaredField("methodName");
                                        declaredField.setAccessible(true);
                                        declaredField.set(stackTraceElement, realMethodName);
                                    } catch (Throwable unused) {
                                    }
                                    str2 = realMethodName;
                                }
                            }
                        }
                    }
                    it.remove();
                }
                it.remove();
            }
            try {
                e.setStackTrace((StackTraceElement[]) mutableList.toArray(new StackTraceElement[0]));
            } catch (Throwable unused2) {
                for (StackTraceElement stackTraceElement2 : stackTrace) {
                    String realMethodName2 = INSTANCE.getRealMethodName(stackTraceElement2.getMethodName());
                    if (!Intrinsics.areEqual(realMethodName2, stackTraceElement2.getMethodName())) {
                        try {
                            Field declaredField2 = StackTraceElement.class.getDeclaredField("methodName");
                            declaredField2.setAccessible(true);
                            declaredField2.set(stackTraceElement2, realMethodName2);
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        }
        return e;
    }

    @Nullable
    public final Object getStartSuspendObj(@NotNull Object target) {
        Object m863constructorimpl;
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            Result.Companion companion = Result.INSTANCE;
            Method method = target.getClass().getMethod("getCompletion", null);
            Intrinsics.checkNotNullExpressionValue(method, "target.javaClass.getMethod(\"getCompletion\")");
            method.setAccessible(true);
            Object invoke = method.invoke(target, null);
            Field field = invoke.getClass().getField("uCont");
            field.setAccessible(true);
            Object obj = field.get(invoke);
            Method method2 = obj.getClass().getMethod("getCompletion", null);
            method2.setAccessible(true);
            m863constructorimpl = Result.m863constructorimpl(method2.invoke(obj, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m863constructorimpl = Result.m863constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m869isFailureimpl(m863constructorimpl)) {
            return null;
        }
        return m863constructorimpl;
    }

    @Nullable
    public final Object invokeReturn(@NotNull ProceedReturn proceedReturn, @NotNull OnBaseSuspendReturnListener listener) {
        Object m863constructorimpl;
        Intrinsics.checkNotNullParameter(proceedReturn, "proceedReturn");
        Intrinsics.checkNotNullParameter(listener, "listener");
        try {
            Result.Companion companion = Result.INSTANCE;
            m863constructorimpl = Result.m863constructorimpl((AndroidAopBeanUtils.INSTANCE.isIgnoreOther(listener) && (listener instanceof OnSuspendReturnListener2)) ? ((OnSuspendReturnListener2) listener).onReturn(proceedReturn) : listener instanceof OnSuspendReturnListener ? ((OnSuspendReturnListener) listener).onReturn(proceedReturn) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m863constructorimpl = Result.m863constructorimpl(ResultKt.createFailure(th));
        }
        final Throwable m866exceptionOrNullimpl = Result.m866exceptionOrNullimpl(m863constructorimpl);
        if (m866exceptionOrNullimpl == null) {
            return m863constructorimpl;
        }
        HandlerUtils.INSTANCE.post(new Runnable() { // from class: p01
            @Override // java.lang.Runnable
            public final void run() {
                Utils.invokeReturn$lambda$3$lambda$2(m866exceptionOrNullimpl);
            }
        });
        return Unit.INSTANCE;
    }
}
