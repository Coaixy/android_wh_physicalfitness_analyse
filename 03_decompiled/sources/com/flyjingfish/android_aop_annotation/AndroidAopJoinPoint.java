package com.flyjingfish.android_aop_annotation;

import com.alibaba.idst.nui.FileUtil;
import com.alipay.sdk.util.f;
import com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint;
import com.flyjingfish.android_aop_annotation.base.BasePointCut;
import com.flyjingfish.android_aop_annotation.base.BasePointCutCreator;
import com.flyjingfish.android_aop_annotation.base.MatchClassMethod;
import com.flyjingfish.android_aop_annotation.base.MatchClassMethodCreator;
import com.flyjingfish.android_aop_annotation.base.OnBaseSuspendReturnListener;
import com.flyjingfish.android_aop_annotation.ex.AndroidAOPPointCutNotFoundException;
import com.flyjingfish.android_aop_annotation.impl.AopMethodImpl;
import com.flyjingfish.android_aop_annotation.impl.JoinPointBridge;
import com.flyjingfish.android_aop_annotation.impl.OnInvokeListener;
import com.flyjingfish.android_aop_annotation.impl.ProceedReturnImpl;
import com.flyjingfish.android_aop_annotation.utils.AndroidAOPDebugUtils;
import com.flyjingfish.android_aop_annotation.utils.AndroidAopBeanUtils;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethod;
import com.flyjingfish.android_aop_annotation.utils.InvokeMethods;
import com.flyjingfish.android_aop_annotation.utils.Utils;
import com.igexin.push.core.b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.coroutines.Continuation;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class AndroidAopJoinPoint {
    private AopMethod aopMethod;
    private final String classMethodKey;
    private String[] cutMatchClassNames;
    private boolean initHasNextAop;
    private InvokeMethod invokeMethod;
    private Class<?> invokeStaticClass;
    private final boolean lambda;
    private Class<?>[] mArgClasses;
    private String[] mParamNames;
    private Class<?> mReturnClass;
    private final Object mTarget;
    private Method originalMethod;
    private final String originalMethodName;
    private List<PointCutAnnotation> pointCutAnnotations;
    private boolean reflectStatic = false;
    private boolean suspendMethod = false;
    private final Class<?> targetClass;
    private final String targetClassName;
    private Method targetMethod;
    private final String targetMethodName;
    private Method targetStaticMethod;

    static {
        AndroidAOPDebugUtils.INSTANCE.init$android_aop_annotation();
    }

    public AndroidAopJoinPoint(String str, Class<?> cls, String str2, String str3, boolean z, Object obj) {
        this.classMethodKey = str;
        this.targetClassName = cls.getName();
        this.originalMethodName = str2;
        this.targetMethodName = str3;
        this.targetClass = cls;
        this.lambda = z;
        this.mTarget = obj;
    }

    private static String getRealMethodName(String str) {
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            String methodName = stackTraceElement.getMethodName();
            if (methodName.contains(str)) {
                return methodName;
            }
        }
        return null;
    }

    private void getTargetMethod() {
        Class<?> cls;
        if (this.targetMethod == null || this.originalMethod == null) {
            try {
                Class<?>[] clsArr = this.mArgClasses;
                if (clsArr == null) {
                    clsArr = new Class[0];
                }
                Class<?> cls2 = this.targetClass;
                if (cls2 == null) {
                    throw new RuntimeException("织入代码异常");
                }
                this.targetMethod = cls2.getDeclaredMethod(this.targetMethodName, clsArr);
                try {
                    this.originalMethod = cls2.getDeclaredMethod(this.originalMethodName, clsArr);
                } catch (NoSuchMethodException e) {
                    String realMethodName = getRealMethodName(this.originalMethodName);
                    if (realMethodName == null) {
                        throw new RuntimeException(e);
                    }
                    this.originalMethod = cls2.getDeclaredMethod(realMethodName, clsArr);
                }
                this.targetMethod.setAccessible(true);
                this.originalMethod.setAccessible(true);
                if (!this.reflectStatic || (cls = this.invokeStaticClass) == null) {
                    return;
                }
                Method declaredMethod = cls.getDeclaredMethod(this.classMethodKey, Object.class, Object[].class);
                this.targetStaticMethod = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        r3 = r2.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if (r3 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        throw new com.flyjingfish.android_aop_annotation.ex.AndroidAOPSuspendReturnException("协程函数的切面不可修改返回值，请使用 BasePointCutSuspend");
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
    
        throw r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.Object invoke(com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint.PointCutAnnotation r2, boolean r3, com.flyjingfish.android_aop_annotation.ProceedJoinPoint r4, kotlin.coroutines.Continuation r5) throws java.lang.Throwable {
        /*
            com.flyjingfish.android_aop_annotation.base.BasePointCut<java.lang.annotation.Annotation> r0 = r2.basePointCut
            java.lang.String r1 = "kotlin.coroutines.intrinsics.CoroutineSingletons"
            if (r0 == 0) goto L3e
            if (r3 == 0) goto L37
            boolean r3 = r0 instanceof com.flyjingfish.android_aop_annotation.base.BasePointCutSuspend
            if (r3 == 0) goto L18
            com.flyjingfish.android_aop_annotation.base.BasePointCutSuspend r0 = (com.flyjingfish.android_aop_annotation.base.BasePointCutSuspend) r0
            com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend r4 = (com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend) r4
            java.lang.annotation.Annotation r2 = r2.annotation
            java.lang.Object r2 = r0.invokeSuspend(r4, r2, r5)
            goto L8b
        L18:
            java.lang.annotation.Annotation r2 = r2.annotation     // Catch: java.lang.ClassCastException -> L1f
            java.lang.Object r2 = r0.invoke(r4, r2)     // Catch: java.lang.ClassCastException -> L1f
            goto L8b
        L1f:
            r2 = move-exception
            java.lang.String r3 = r2.getMessage()
            if (r3 == 0) goto L36
            boolean r3 = r3.contains(r1)
            if (r3 != 0) goto L2d
            goto L36
        L2d:
            com.flyjingfish.android_aop_annotation.ex.AndroidAOPSuspendReturnException r2 = new com.flyjingfish.android_aop_annotation.ex.AndroidAOPSuspendReturnException
            java.lang.String r3 = "协程函数的切面不可修改返回值，请使用 BasePointCutSuspend"
            r2.<init>(r3)
            throw r2
        L36:
            throw r2
        L37:
            java.lang.annotation.Annotation r2 = r2.annotation
            java.lang.Object r2 = r0.invoke(r4, r2)
            goto L8b
        L3e:
            if (r3 == 0) goto L7d
            com.flyjingfish.android_aop_annotation.base.MatchClassMethod r2 = r2.matchClassMethod
            boolean r3 = r2 instanceof com.flyjingfish.android_aop_annotation.base.MatchClassMethodSuspend
            if (r3 == 0) goto L58
            com.flyjingfish.android_aop_annotation.base.MatchClassMethodSuspend r2 = (com.flyjingfish.android_aop_annotation.base.MatchClassMethodSuspend) r2
            r3 = r4
            com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend r3 = (com.flyjingfish.android_aop_annotation.ProceedJoinPointSuspend) r3
            com.flyjingfish.android_aop_annotation.AopMethod r4 = r4.getTargetMethod()
            java.lang.String r4 = r4.getName()
            java.lang.Object r2 = r2.invokeSuspend(r3, r4, r5)
            goto L8b
        L58:
            com.flyjingfish.android_aop_annotation.AopMethod r3 = r4.getTargetMethod()     // Catch: java.lang.ClassCastException -> L65
            java.lang.String r3 = r3.getName()     // Catch: java.lang.ClassCastException -> L65
            java.lang.Object r2 = r2.invoke(r4, r3)     // Catch: java.lang.ClassCastException -> L65
            goto L8b
        L65:
            r2 = move-exception
            java.lang.String r3 = r2.getMessage()
            if (r3 == 0) goto L7c
            boolean r3 = r3.contains(r1)
            if (r3 != 0) goto L73
            goto L7c
        L73:
            com.flyjingfish.android_aop_annotation.ex.AndroidAOPSuspendReturnException r2 = new com.flyjingfish.android_aop_annotation.ex.AndroidAOPSuspendReturnException
            java.lang.String r3 = "协程函数的切面不可修改返回值，请使用 MatchClassMethodSuspend"
            r2.<init>(r3)
            throw r2
        L7c:
            throw r2
        L7d:
            com.flyjingfish.android_aop_annotation.base.MatchClassMethod r2 = r2.matchClassMethod
            com.flyjingfish.android_aop_annotation.AopMethod r3 = r4.getTargetMethod()
            java.lang.String r3 = r3.getName()
            java.lang.Object r2 = r2.invoke(r4, r3)
        L8b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint.invoke(com.flyjingfish.android_aop_annotation.AndroidAopJoinPoint$PointCutAnnotation, boolean, com.flyjingfish.android_aop_annotation.ProceedJoinPoint, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$joinPointExecute$1(ListIterator listIterator, ProceedJoinPoint proceedJoinPoint, boolean z, Continuation continuation, Object[] objArr) throws Throwable {
        if (!listIterator.hasNext()) {
            return objArr[0];
        }
        PointCutAnnotation pointCutAnnotation = (PointCutAnnotation) listIterator.next();
        JoinPointBridge.setHasNext(proceedJoinPoint, listIterator.hasNext());
        Object invoke = invoke(pointCutAnnotation, z, proceedJoinPoint, continuation);
        objArr[0] = invoke;
        return invoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$joinPointReturnExecute$0(Iterator it, ProceedReturnImpl proceedReturnImpl, Object[] objArr) throws Throwable {
        if (!it.hasNext()) {
            return objArr[0];
        }
        OnBaseSuspendReturnListener onBaseSuspendReturnListener = (OnBaseSuspendReturnListener) it.next();
        proceedReturnImpl.setHasNext$android_aop_annotation(it.hasNext());
        Object return2Type = Conversions.return2Type(proceedReturnImpl.getReturnType(), Utils.INSTANCE.invokeReturn(proceedReturnImpl, onBaseSuspendReturnListener));
        objArr[0] = return2Type;
        return return2Type;
    }

    public Object joinPointExecute(Object[] objArr, final Continuation continuation) throws Throwable {
        Object obj = this.mTarget;
        final boolean z = this.suspendMethod;
        AndroidAopBeanUtils androidAopBeanUtils = AndroidAopBeanUtils.INSTANCE;
        final Object[] borrowReturnObject = androidAopBeanUtils.borrowReturnObject();
        ProceedJoinPoint joinPointSuspend = z ? JoinPointBridge.getJoinPointSuspend(this.targetClass, objArr, obj, true, this.targetMethod, this.invokeMethod, this.aopMethod) : JoinPointBridge.getJoinPoint(this.targetClass, objArr, obj, false, this.targetMethod, this.invokeMethod, this.aopMethod);
        JoinPointBridge.setStaticMethod(joinPointSuspend, this.targetStaticMethod);
        final ListIterator<PointCutAnnotation> listIterator = this.pointCutAnnotations.listIterator();
        JoinPointBridge.setHasNext(joinPointSuspend, this.initHasNextAop);
        if (listIterator.hasNext()) {
            if (this.initHasNextAop) {
                final ProceedJoinPoint proceedJoinPoint = joinPointSuspend;
                JoinPointBridge.setOnInvokeListener(joinPointSuspend, new OnInvokeListener() { // from class: oO00O0o0
                    @Override // com.flyjingfish.android_aop_annotation.impl.OnInvokeListener
                    public final Object onInvoke() {
                        Object lambda$joinPointExecute$1;
                        lambda$joinPointExecute$1 = AndroidAopJoinPoint.lambda$joinPointExecute$1(listIterator, proceedJoinPoint, z, continuation, borrowReturnObject);
                        return lambda$joinPointExecute$1;
                    }
                });
            }
            borrowReturnObject[0] = invoke(listIterator.next(), z, joinPointSuspend, continuation);
            return androidAopBeanUtils.releaseReturnObject(borrowReturnObject);
        }
        if (!AndroidAOPDebugUtils.INSTANCE.isApkDebug()) {
            return joinPointSuspend.proceed();
        }
        throw new AndroidAOPPointCutNotFoundException("在" + this.targetClassName + FileUtil.FILE_EXTENSION_SEPARATOR + this.originalMethodName + "上没有找到切面处理类，请 clean 项目并重新编译");
    }

    public Object joinPointReturnExecute(Object[] objArr, Class cls) throws Throwable {
        Object obj = this.mTarget;
        AndroidAopBeanUtils androidAopBeanUtils = AndroidAopBeanUtils.INSTANCE;
        final Object[] borrowReturnObject = androidAopBeanUtils.borrowReturnObject();
        final ProceedReturnImpl proceedReturnImpl = new ProceedReturnImpl(this.targetClass, objArr, obj);
        proceedReturnImpl.setReturnType$android_aop_annotation(cls);
        proceedReturnImpl.setOriginalMethod$android_aop_annotation(this.originalMethod);
        proceedReturnImpl.setTargetMethod$android_aop_annotation(this.targetMethod);
        proceedReturnImpl.setTargetMethod$android_aop_annotation(this.invokeMethod);
        proceedReturnImpl.setStaticMethod$android_aop_annotation(this.targetStaticMethod);
        Utils utils = Utils.INSTANCE;
        Object startSuspendObj = utils.getStartSuspendObj(obj);
        List<OnBaseSuspendReturnListener> suspendReturnListeners = androidAopBeanUtils.getSuspendReturnListeners(startSuspendObj);
        androidAopBeanUtils.removeReturnListener(startSuspendObj);
        if (suspendReturnListeners == null || suspendReturnListeners.isEmpty()) {
            borrowReturnObject[0] = proceedReturnImpl.proceed();
        } else {
            final Iterator<OnBaseSuspendReturnListener> it = suspendReturnListeners.iterator();
            if (suspendReturnListeners.size() > 1) {
                proceedReturnImpl.setOnInvokeListener$android_aop_annotation(new OnInvokeListener() { // from class: oO0O0OoO
                    @Override // com.flyjingfish.android_aop_annotation.impl.OnInvokeListener
                    public final Object onInvoke() {
                        Object lambda$joinPointReturnExecute$0;
                        lambda$joinPointReturnExecute$0 = AndroidAopJoinPoint.lambda$joinPointReturnExecute$0(it, proceedReturnImpl, borrowReturnObject);
                        return lambda$joinPointReturnExecute$0;
                    }
                });
            }
            proceedReturnImpl.setHasNext$android_aop_annotation(suspendReturnListeners.size() > 1);
            borrowReturnObject[0] = utils.invokeReturn(proceedReturnImpl, it.next());
            Iterator<OnBaseSuspendReturnListener> it2 = suspendReturnListeners.iterator();
            while (it2.hasNext()) {
                AndroidAopBeanUtils.INSTANCE.removeIgnoreOther(it2.next());
            }
            borrowReturnObject[0] = Conversions.return2Type(proceedReturnImpl.getReturnType(), borrowReturnObject[0]);
        }
        return AndroidAopBeanUtils.INSTANCE.releaseReturnObject(borrowReturnObject);
    }

    public void setArgClasses(Class[] clsArr) {
        this.mArgClasses = clsArr;
    }

    public void setCutMatchClassNames(String[] strArr) {
        this.cutMatchClassNames = strArr;
    }

    public void setInvokeMethod(InvokeMethod invokeMethod, boolean z) {
        boolean z2 = invokeMethod instanceof InvokeMethods;
        this.reflectStatic = z2;
        if (z2) {
            this.invokeStaticClass = invokeMethod.getClass();
        } else {
            this.invokeMethod = invokeMethod;
        }
        this.suspendMethod = z;
        getTargetMethod();
        if (this.aopMethod == null) {
            this.aopMethod = new AopMethodImpl(this.originalMethod, z, this.mParamNames, this.mArgClasses, this.mReturnClass, this.lambda);
        }
        if (this.pointCutAnnotations == null) {
            Annotation[] annotations = this.originalMethod.getAnnotations();
            this.pointCutAnnotations = new ArrayList();
            for (Annotation annotation : annotations) {
                BasePointCutCreator cutClassCreator = AndroidAopBeanUtils.INSTANCE.getCutClassCreator(annotation.annotationType().getName());
                if (cutClassCreator != null) {
                    this.pointCutAnnotations.add(new PointCutAnnotation(annotation, cutClassCreator.newInstance()));
                }
            }
            String[] strArr = this.cutMatchClassNames;
            if (strArr != null) {
                for (String str : strArr) {
                    MatchClassMethodCreator matchClassCreator = AndroidAopBeanUtils.INSTANCE.getMatchClassCreator(str);
                    if (matchClassCreator != null) {
                        this.pointCutAnnotations.add(new PointCutAnnotation(matchClassCreator.newInstance()));
                    }
                }
            }
        }
        this.initHasNextAop = this.pointCutAnnotations.size() > 1;
    }

    public void setParamNames(String[] strArr) {
        this.mParamNames = strArr;
    }

    public void setReturnClass(Class cls) {
        this.mReturnClass = cls;
    }

    public static class PointCutAnnotation {
        Annotation annotation;
        BasePointCut<Annotation> basePointCut;
        MatchClassMethod matchClassMethod;

        public PointCutAnnotation(Annotation annotation, BasePointCut<Annotation> basePointCut) {
            this.annotation = annotation;
            this.basePointCut = basePointCut;
        }

        public String toString() {
            Annotation annotation = this.annotation;
            String str = b.m;
            String name = annotation != null ? annotation.annotationType().getName() : b.m;
            BasePointCut<Annotation> basePointCut = this.basePointCut;
            String name2 = basePointCut != null ? basePointCut.getClass().getName() : b.m;
            MatchClassMethod matchClassMethod = this.matchClassMethod;
            if (matchClassMethod != null) {
                str = matchClassMethod.getClass().getName();
            }
            return "PointCutAnnotation{annotation=" + name + ", basePointCut=" + name2 + ", matchClassMethod=" + str + f.d;
        }

        public PointCutAnnotation(MatchClassMethod matchClassMethod) {
            this.matchClassMethod = matchClassMethod;
        }
    }
}
