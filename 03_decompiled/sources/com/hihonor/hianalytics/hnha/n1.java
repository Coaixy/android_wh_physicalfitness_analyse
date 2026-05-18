package com.hihonor.hianalytics.hnha;

import android.content.Context;
import com.hihonor.hianalytics.util.SystemUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class n1 {

    /* renamed from: a, reason: collision with root package name */
    private static n1 f5105a;
    private static final Map<String, Long> b = new HashMap();

    public static n1 a() {
        return b();
    }

    private static synchronized n1 b() {
        n1 n1Var;
        synchronized (n1.class) {
            try {
                if (f5105a == null) {
                    f5105a = new n1();
                }
                n1Var = f5105a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return n1Var;
    }

    public void c() {
        Context context = SystemUtils.getContext();
        if (context == null) {
            j2.g("HiAnalyticsEventServer", "onFirstRun illegalSdkContext=" + context);
            return;
        }
        JSONObject a2 = u1.a(context);
        if (a2 != null) {
            p2.c().a("_instance_ex_tag", 0, "$AppFirstStart", a2);
        } else {
            j2.g("HiAnalyticsEventServer", "onFirstRun getInfoJson null");
        }
    }

    public void a(String str, Context context) {
        Context context2 = SystemUtils.getContext();
        if (context != null && context2 != null) {
            a(str, context2, context.getClass().getCanonicalName(), null);
            b.put(str, 0L);
            return;
        }
        j2.g("HiAnalyticsEventServer", "onPause tag=" + str + ",illegalContext=" + context + ",orIllegalSdkContext=" + context2);
    }

    public void b(String str, Context context) {
        Context context2 = SystemUtils.getContext();
        if (context != null && context2 != null) {
            b.put(str, Long.valueOf(System.currentTimeMillis()));
            a(str, context2, context.getClass().getCanonicalName(), 0L, null, "$AppOnResume", "OnResume");
            return;
        }
        j2.g("HiAnalyticsEventServer", "onResume tag=" + str + ",illegalContext=" + context + ",orIllegalSdkContext=" + context2);
    }

    private static void a(String str, Context context, String str2, long j, LinkedHashMap<String, String> linkedHashMap, String str3, String str4) {
        p2.c().a(str, 0, str3, z1.a(str2, j, linkedHashMap, str4));
    }

    public void b(String str, Context context, LinkedHashMap<String, String> linkedHashMap) {
        Context context2 = SystemUtils.getContext();
        b.put(str, Long.valueOf(System.currentTimeMillis()));
        if (context != null && context2 != null) {
            a(str, context2, context.getClass().getCanonicalName(), 0L, linkedHashMap, "$AppOnResume", "OnResume");
            return;
        }
        j2.g("HiAnalyticsEventServer", "onResume2 tag=" + str + ",illegalContext=" + context + ",orIllegalSdkContext=" + context2);
    }

    private static void a(String str, Context context, String str2, LinkedHashMap<String, String> linkedHashMap) {
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, Long> map = b;
        long longValue = map.containsKey(str) ? map.get(str).longValue() : 0L;
        a(str, context, str2, longValue == 0 ? 0L : currentTimeMillis - longValue, linkedHashMap, "$AppOnPause", "OnPause");
    }

    public void b(String str, String str2) {
        Context context = SystemUtils.getContext();
        if (context == null) {
            j2.g("HiAnalyticsEventServer", "onStartApp startType=" + str + ",startCMD=" + str2 + ",illegalSdkContext=" + context);
            return;
        }
        JSONObject a2 = u1.a(context, str, str2);
        if (a2 != null) {
            p2.c().a("_instance_ex_tag", 0, "$AppOnStart", a2);
            return;
        }
        j2.g("HiAnalyticsEventServer", "onStartApp startType=" + str + ",startCMD=" + str2 + ",getInfoJson null");
    }

    public void a(String str, Context context, LinkedHashMap<String, String> linkedHashMap) {
        Context context2 = SystemUtils.getContext();
        if (context != null && context2 != null) {
            a(str, context2, context.getClass().getCanonicalName(), linkedHashMap);
            b.put(str, 0L);
            return;
        }
        j2.g("HiAnalyticsEventServer", "onPause2 tag=" + str + ",illegalContext=" + context + ",orIllegalSdkContext=" + context2);
    }

    public void b(String str, String str2, LinkedHashMap<String, String> linkedHashMap) {
        Context context = SystemUtils.getContext();
        b.put(str, Long.valueOf(System.currentTimeMillis()));
        a(str, context, str2, 0L, linkedHashMap, "$AppOnResume", "OnResume");
    }

    public void a(String str, String str2) {
        Context context = SystemUtils.getContext();
        if (context == null) {
            j2.g("HiAnalyticsEventServer", "onAppUpgrade illegalSdkContext=" + context);
            return;
        }
        JSONObject a2 = u1.a(str, str2);
        if (a2 != null) {
            p2.c().a("_instance_ex_tag", 0, "$AppOnUpdate", a2);
        } else {
            j2.g("HiAnalyticsEventServer", "onAppUpgrade getInfoJson null");
        }
    }

    public void a(String str, String str2, LinkedHashMap<String, String> linkedHashMap) {
        Context context = SystemUtils.getContext();
        if (context != null) {
            a(str, context, str2, linkedHashMap);
            b.put(str, 0L);
            return;
        }
        j2.g("HiAnalyticsEventServer", "onPause3 tag=" + str + ",viewName=" + str2 + ",illegalSdkContext=" + context);
    }

    public void a(JSONObject jSONObject) {
        Context context = SystemUtils.getContext();
        if (context == null) {
            j2.g("HiAnalyticsEventServer", "onAppCrash illegalSdkContext=" + context);
            return;
        }
        if (jSONObject != null) {
            p2.c().a("_instance_ex_tag", 0, "$AppOnCrash", jSONObject);
        } else {
            j2.g("HiAnalyticsEventServer", "onAppCrash getInfoJson null");
        }
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public void a(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
        	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:297)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:286)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:270)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:161)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:79)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:117)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:390)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:340)
        */
}
