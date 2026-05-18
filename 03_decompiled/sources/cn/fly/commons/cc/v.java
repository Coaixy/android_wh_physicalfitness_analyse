package cn.fly.commons.cc;

import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    static final HashMap<String, Class<?>> f1232a = new HashMap<>();
    private final ArrayList<x> b;
    private final ArrayList<Object> c;

    public v(ArrayList<x> arrayList, ArrayList<Object> arrayList2) {
        this.b = arrayList;
        this.c = arrayList2;
    }

    public void a(HashMap<String, Object> hashMap, t tVar) throws Throwable {
        r rVar = new r(hashMap, tVar);
        a(rVar);
        a(0, this.b.size(), rVar, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x001e, code lost:
    
        r0.d = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r4, int r5, cn.fly.commons.cc.r r6, java.util.List<java.lang.Object> r7) throws java.lang.Throwable {
        /*
            r3 = this;
            cn.fly.commons.cc.x$a r0 = new cn.fly.commons.cc.x$a
            r0.<init>()
            r0.f1237a = r4
            r0.b = r6
            r0.c = r7
            java.util.ArrayList<cn.fly.commons.cc.x> r4 = r3.b
            r0.f = r4
            java.util.ArrayList<java.lang.Object> r4 = r3.c
            r0.g = r4
        L13:
            int r4 = r0.f1237a     // Catch: java.lang.Throwable -> L21
            if (r4 >= r5) goto L3b
            boolean r4 = r6.f()     // Catch: java.lang.Throwable -> L21
            r1 = 1
            if (r4 == 0) goto L23
            r0.d = r1     // Catch: java.lang.Throwable -> L21
            goto L3b
        L21:
            r4 = move-exception
            goto L4f
        L23:
            java.util.ArrayList<cn.fly.commons.cc.x> r4 = r3.b     // Catch: java.lang.Throwable -> L21
            int r2 = r0.f1237a     // Catch: java.lang.Throwable -> L21
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L21
            cn.fly.commons.cc.x r4 = (cn.fly.commons.cc.x) r4     // Catch: java.lang.Throwable -> L21
            r4.a(r0)     // Catch: java.lang.Throwable -> L21
            boolean r4 = r0.e     // Catch: java.lang.Throwable -> L21
            if (r4 == 0) goto L35
            goto L3b
        L35:
            int r4 = r0.f1237a     // Catch: java.lang.Throwable -> L21
            int r4 = r4 + r1
            r0.f1237a = r4     // Catch: java.lang.Throwable -> L21
            goto L13
        L3b:
            boolean r4 = r0.d
            if (r4 != 0) goto L4e
            int r4 = r6.d()
            if (r4 <= 0) goto L4e
            if (r7 == 0) goto L4e
            java.lang.Object r4 = r6.a()     // Catch: java.lang.Throwable -> L4e
            r7.add(r4)     // Catch: java.lang.Throwable -> L4e
        L4e:
            return
        L4f:
            boolean r5 = r4 instanceof cn.fly.commons.cc.u
            if (r5 == 0) goto L6b
            java.lang.String r5 = r4.getMessage()
            if (r5 != 0) goto L62
            java.lang.Class r5 = r4.getClass()
            java.lang.String r5 = r5.getSimpleName()
            goto L66
        L62:
            java.lang.String r5 = r4.getMessage()
        L66:
            java.lang.Throwable r4 = r4.getCause()
            goto L8f
        L6b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Suba Runtime Error: "
            r5.append(r6)
            java.lang.String r6 = r4.getMessage()
            if (r6 != 0) goto L84
            java.lang.Class r6 = r4.getClass()
            java.lang.String r6 = r6.getSimpleName()
            goto L88
        L84:
            java.lang.String r6 = r4.getMessage()
        L88:
            r5.append(r6)
            java.lang.String r5 = r5.toString()
        L8f:
            java.util.ArrayList<cn.fly.commons.cc.x> r6 = r3.b
            int r7 = r0.f1237a
            java.lang.Object r6 = r6.get(r7)
            cn.fly.commons.cc.x r6 = (cn.fly.commons.cc.x) r6
            java.lang.String r6 = r6.b
            java.util.ArrayList<cn.fly.commons.cc.x> r7 = r3.b
            int r0 = r0.f1237a
            java.lang.Object r7 = r7.get(r0)
            cn.fly.commons.cc.x r7 = (cn.fly.commons.cc.x) r7
            int r7 = r7.c
            cn.fly.commons.cc.u r0 = new cn.fly.commons.cc.u
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            java.lang.String r5 = "\r\n\tat "
            r1.append(r5)
            r1.append(r6)
            java.lang.String r5 = " ("
            r1.append(r5)
            r1.append(r7)
            java.lang.String r5 = ")"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r0.<init>(r5, r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.cc.v.a(int, int, cn.fly.commons.cc.r, java.util.List):void");
    }

    private void a(r rVar) {
        rVar.a("Object", Object.class);
        rVar.a("Class", Class.class);
        rVar.a("Method", Method.class);
        rVar.a("String", String.class);
        rVar.a("Thread", Thread.class);
        rVar.a(cn.fly.commons.a.l.a("008_hkehHffe'gg(hg"), Runnable.class);
        rVar.a(cn.fly.commons.a.l.a("006[fmfdgjNjg7eg"), System.class);
        rVar.a("File", File.class);
        rVar.a("URL", URL.class);
        rVar.a("Double", Double.class);
        rVar.a("Float", Float.class);
        rVar.a("Long", Long.class);
        rVar.a("Integer", Integer.class);
        rVar.a(cn.fly.commons.a.l.a("005Qfm$iQelek!j"), Short.class);
        rVar.a("Byte", Byte.class);
        rVar.a("Number", Number.class);
        rVar.a(cn.fly.commons.a.l.a("009RfeUieWek edjgSek"), Character.class);
        rVar.a("Boolean", Boolean.class);
        rVar.a(cn.fly.commons.a.l.a("006Yedelehgg%hg"), Double.TYPE);
        rVar.a(cn.fly.commons.a.l.a("005;fg.h4el'ej"), Float.TYPE);
        rVar.a("long", Long.TYPE);
        rVar.a(cn.fly.commons.a.l.a("003;ejSfj"), Integer.TYPE);
        rVar.a("short", Short.TYPE);
        rVar.a("byte", Byte.TYPE);
        rVar.a(cn.fly.commons.a.l.a("004dieEek"), Character.TYPE);
        rVar.a("boolean", Boolean.TYPE);
        rVar.a("bigInt", BigInteger.class);
        rVar.a("BigInteger", BigInteger.class);
        rVar.a("bigDec", BigDecimal.class);
        rVar.a("BigDecimal", BigDecimal.class);
        rVar.a("List", List.class);
        rVar.a("Map", Map.class);
        rVar.a("Function", y.class);
        rVar.a("fun", y.class);
        rVar.a("Range", z.class);
        rVar.a("Array", Array.class);
        rVar.a("Suba", w.class);
        rVar.a("VM", w.class);
        for (Map.Entry<String, Class<?>> entry : f1232a.entrySet()) {
            rVar.a(entry.getKey(), entry.getValue());
        }
    }

    public ArrayList<x> a() {
        return this.b;
    }
}
