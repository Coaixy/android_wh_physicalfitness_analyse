package cn.fly.commons.cc;

import cn.fly.commons.cc.w;
import cn.fly.commons.cc.y;
import cn.fly.commons.cc.z;
import com.acse.ottn.p3;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public int f1236a;
    public String b;
    public int c;
    public String d;
    public String e;
    public String f;
    public int g;
    public String h;
    public int i;
    public int j;
    public int k;
    public String l;
    public Object[] m;
    public String n;
    public String[] o;
    public String p;
    public Object q;
    public int r;
    public int s;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f1237a;
        public r b;
        public List<Object> c;
        public boolean d;
        public boolean e;
        public ArrayList<x> f;
        public ArrayList<Object> g;

        public Object a() {
            return this.b.a();
        }

        public Object b(String str) {
            return this.b.a(str);
        }

        public void a(Object obj) {
            this.b.a(obj);
        }

        public void b(String str, Object obj) {
            this.b.a(str, obj);
        }

        public Class<?> a(String str) {
            return this.b.b(str);
        }

        public void a(String str, Class<?> cls) {
            this.b.a(str, cls);
        }

        public void a(String str, Object obj) {
            this.b.b(str, obj);
        }
    }

    public x(int i) {
        this.f1236a = i;
    }

    public void a(w.a aVar) throws Throwable {
        int i = 0;
        switch (this.f1236a) {
            case 1:
                this.h = (String) aVar.b();
                aVar.a();
                break;
            case 2:
                this.q = aVar.b();
                break;
            case 3:
                this.h = (String) aVar.b();
                break;
            case 4:
                this.k = ((Integer) aVar.b()).intValue();
                break;
            case 5:
                this.k = ((Integer) aVar.b()).intValue();
                break;
            case 6:
                this.s = ((Integer) aVar.b()).intValue();
                break;
            case 7:
                this.r = ((Integer) aVar.b()).intValue();
                break;
            case 9:
                this.h = (String) aVar.b();
                break;
            case 10:
                this.d = (String) aVar.b();
                this.e = (String) aVar.b();
                break;
            case 11:
                this.l = (String) aVar.b();
                break;
            case 12:
                this.p = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 13:
                this.n = (String) aVar.b();
                this.l = (String) aVar.b();
                break;
            case 14:
                this.n = (String) aVar.b();
                this.p = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 16:
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 17:
                this.n = (String) aVar.b();
                break;
            case 18:
                this.n = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 19:
                this.h = (String) aVar.b();
                break;
            case 20:
                this.f = (String) aVar.b();
                break;
            case 21:
                this.f = (String) aVar.b();
                int intValue = ((Integer) aVar.b()).intValue();
                this.g = intValue;
                this.g = intValue + aVar.c();
                break;
            case 22:
                this.f = (String) aVar.b();
                int intValue2 = ((Integer) aVar.b()).intValue();
                this.g = intValue2;
                this.g = intValue2 + aVar.c();
                break;
            case 24:
                this.l = (String) aVar.b();
                break;
            case 26:
                this.n = (String) aVar.b();
                this.l = (String) aVar.b();
                break;
            case 27:
                this.n = (String) aVar.b();
                break;
            case 29:
                this.h = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                int intValue3 = ((Integer) aVar.b()).intValue();
                this.j = intValue3;
                this.j = intValue3 + aVar.c();
                break;
            case 31:
                this.h = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 32:
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 35:
                this.d = (String) aVar.b();
                this.e = (String) aVar.b();
                break;
            case 36:
                int intValue4 = ((Integer) aVar.b()).intValue();
                this.o = new String[intValue4];
                while (i < intValue4) {
                    this.o[i] = (String) aVar.b();
                    aVar.a();
                    i++;
                }
                break;
            case 37:
                int intValue5 = ((Integer) aVar.b()).intValue();
                this.m = new Object[intValue5];
                while (i < intValue5) {
                    this.m[i] = aVar.b();
                    i++;
                }
                break;
            case 38:
                int intValue6 = ((Integer) aVar.b()).intValue();
                this.o = new String[intValue6];
                while (i < intValue6) {
                    this.o[i] = (String) aVar.b();
                    i++;
                }
                break;
        }
    }

    public void b(Object obj, r rVar) throws Throwable {
        Field field;
        Object a2 = rVar.a();
        if (obj instanceof Map) {
            ((Map) obj).put(this.l, a2);
            return;
        }
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                field = cls.getDeclaredField(this.l);
            } catch (Throwable unused) {
                field = null;
            }
            if (field != null && !Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                field.set(obj, a2);
                return;
            }
        }
        x xVar = new x(12);
        xVar.b = this.b;
        xVar.c = this.c;
        xVar.p = p3.h + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        xVar.i = 1;
        xVar.a(obj, new Object[]{a2}, rVar);
    }

    public x() {
    }

    public void b(Class<?> cls, r rVar) throws Throwable {
        Field field;
        Object a2 = rVar.a();
        while (cls != null) {
            try {
                field = cls.getDeclaredField(this.l);
            } catch (Throwable unused) {
                field = null;
            }
            if (field != null && Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                field.set(null, a2);
                return;
            }
            cls = cls.getSuperclass();
        }
        x xVar = new x(14);
        xVar.b = this.b;
        xVar.c = this.c;
        xVar.n = this.n;
        xVar.p = p3.h + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        xVar.i = 1;
        xVar.a(cls, new Object[]{a2}, rVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0a55  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0a81 A[LOOP:13: B:476:0x0a7e->B:478:0x0a81, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0a8e  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0a6e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(cn.fly.commons.cc.x.a r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.cc.x.a(cn.fly.commons.cc.x$a):void");
    }

    public void a(Object obj, r rVar) throws Throwable {
        Field field;
        if (obj instanceof Map) {
            rVar.a(((Map) obj).get(this.l));
            return;
        }
        if (cn.fly.commons.m.a("006ihg_gl3kj").equals(this.l) && obj.getClass().isArray()) {
            rVar.a(Integer.valueOf(Array.getLength(obj)));
            return;
        }
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                field = cls.getDeclaredField(this.l);
            } catch (Throwable unused) {
                field = null;
            }
            if (field != null && !Modifier.isStatic(field.getModifiers())) {
                field.setAccessible(true);
                rVar.a(field.get(obj));
                return;
            }
        }
        x xVar = new x(12);
        xVar.b = this.b;
        xVar.c = this.c;
        xVar.p = cn.fly.commons.m.a("003MglVhk") + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        xVar.i = 0;
        xVar.a(obj, new Object[0], rVar);
    }

    public void a(Class<?> cls, r rVar) throws Throwable {
        Field field;
        while (true) {
            if (cls != null) {
                if ("class".equals(this.l)) {
                    rVar.a(cls);
                    return;
                }
                if (cls.equals(w.class) && cn.fly.commons.m.a("007,ffRh?flhkfkfm[g").equals(this.l)) {
                    rVar.a((Object) 70);
                    return;
                }
                if (cls.isEnum()) {
                    Object[] enumConstants = cls.getEnumConstants();
                    if (enumConstants != null) {
                        for (Object obj : enumConstants) {
                            if (((Enum) obj).name().equals(this.l)) {
                                rVar.a(obj);
                                return;
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    try {
                        field = cls.getDeclaredField(this.l);
                    } catch (Throwable unused) {
                        field = null;
                    }
                    if (field != null && Modifier.isStatic(field.getModifiers())) {
                        field.setAccessible(true);
                        rVar.a(field.get(null));
                        return;
                    }
                    cls = cls.getSuperclass();
                }
            } else {
                x xVar = new x(14);
                xVar.b = this.b;
                xVar.c = this.c;
                xVar.n = this.n;
                xVar.p = cn.fly.commons.m.a("003?gl8hk") + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
                xVar.i = 1;
                xVar.a(cls, new Object[0], rVar);
                return;
            }
        }
    }

    public void a(Class<?> cls, Object[] objArr, r rVar) throws Throwable {
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] a2;
        Map map;
        Object obj;
        List list;
        Class<?> cls2 = cls;
        if ("new".equals(this.p)) {
            if (List.class.isAssignableFrom(cls2) && objArr.length == 1 && (obj = objArr[0]) != null && obj.getClass().isArray()) {
                int length = Array.getLength(objArr[0]);
                if (cls2.equals(List.class)) {
                    list = new ArrayList(length);
                } else {
                    list = (List) cls.newInstance();
                }
                for (int i = 0; i < length; i++) {
                    list.add(Array.get(objArr[0], i));
                }
                rVar.a(list);
                return;
            }
            if (Map.class.isAssignableFrom(cls2) && objArr.length == 1 && objArr[0] != null) {
                if (cls2.equals(Map.class)) {
                    map = new HashMap();
                } else {
                    map = (Map) cls.newInstance();
                }
                Object obj2 = objArr[0];
                if (obj2 instanceof Map) {
                    map.putAll((Map) obj2);
                } else {
                    Class<?> cls3 = Class.forName("org.json.JSONObject");
                    a(map, a(objArr[0], cls3), cls3, Class.forName("org.json.JSONArray"));
                }
                rVar.a(map);
                return;
            }
            if (cls2.equals(z.class)) {
                if (objArr.length == 2) {
                    rVar.a(new z((Number) objArr[0], (Number) objArr[1], null));
                    return;
                }
                if (objArr.length == 3) {
                    rVar.a(new z((Number) objArr[0], (Number) objArr[1], (Number) objArr[2]));
                    return;
                }
                throw new NoSuchMethodException("method name: new at line: " + this.b + "(" + this.c + ")");
            }
            boolean[][] zArr2 = new boolean[2][];
            Constructor a3 = rVar.g().a(cls2, objArr, zArr2);
            if (a3 != null) {
                Object[] a4 = !zArr2[1][0] ? rVar.g().a(rVar, a3.getParameterTypes(), objArr, zArr2[0]) : objArr;
                a3.setAccessible(true);
                rVar.a(a3.newInstance(a4));
                return;
            }
            for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                Class<?>[] parameterTypes2 = constructor.getParameterTypes();
                boolean[] zArr3 = new boolean[1];
                boolean[] a5 = rVar.g().a(parameterTypes2, objArr, zArr3);
                if (a5 != null) {
                    Object[] a6 = !zArr3[0] ? rVar.g().a(rVar, parameterTypes2, objArr, a5) : objArr;
                    constructor.setAccessible(true);
                    rVar.a(constructor.newInstance(a6));
                    return;
                }
            }
            throw new NoSuchMethodException("method name: new at line: " + this.b + "(" + this.c + ")");
        }
        if ("fromJson".equals(this.p) && Map.class.isAssignableFrom(cls2) && objArr.length == 1 && objArr[0] != null) {
            this.p = "new";
            a(cls, objArr, rVar);
            return;
        }
        if (cls2.equals(Array.class)) {
            if (this.p.equals(cn.fly.commons.m.a("011ghKhigg[gZhk)kfgeh")) && objArr.length == 2) {
                Object obj3 = objArr[1];
                if (obj3 instanceof Integer) {
                    rVar.a(Array.newInstance((Class<?>) objArr[0], ((Integer) obj3).intValue()));
                    return;
                }
            }
            if ("copy".equals(this.p)) {
                int i2 = this.i;
                if (i2 == 5) {
                    System.arraycopy(objArr[0], Integer.parseInt(String.valueOf(objArr[1])), objArr[2], Integer.parseInt(String.valueOf(objArr[3])), Integer.parseInt(String.valueOf(objArr[44])));
                    return;
                }
                if (i2 == 2) {
                    Object obj4 = objArr[0];
                    System.arraycopy(obj4, 0, objArr[1], 0, Math.min(Array.getLength(obj4), Array.getLength(objArr[1])));
                    return;
                }
                throw new NoSuchMethodException("method name: copy at line: " + this.b + "(" + this.c + ")");
            }
        } else if ("quit".equals(this.p) && cls2.equals(w.class)) {
            rVar.e();
            return;
        }
        if (rVar.g().a((Object) null, cls, this.p, objArr, rVar)) {
            return;
        }
        for (Class<?> cls4 = cls2; cls4 != null; cls4 = cls4.getSuperclass()) {
            boolean[][] zArr4 = new boolean[2][];
            Method a7 = rVar.g().a(cls4, this.p, true, objArr, zArr4);
            if (a7 != null) {
                Object[] a8 = !zArr4[1][0] ? rVar.g().a(rVar, a7.getParameterTypes(), objArr, zArr4[0]) : objArr;
                a7.setAccessible(true);
                if (a7.getReturnType() == Void.TYPE) {
                    a7.invoke(null, a8);
                    return;
                } else {
                    rVar.a(a7.invoke(null, a8));
                    return;
                }
            }
        }
        while (cls2 != null) {
            for (Method method : cls2.getDeclaredMethods()) {
                if (method.getName().equals(this.p) && Modifier.isStatic(method.getModifiers()) && (a2 = rVar.g().a((parameterTypes = method.getParameterTypes()), objArr, (zArr = new boolean[1]))) != null) {
                    Object[] a9 = !zArr[0] ? rVar.g().a(rVar, parameterTypes, objArr, a2) : objArr;
                    method.setAccessible(true);
                    if (method.getReturnType() == Void.TYPE) {
                        method.invoke(null, a9);
                        return;
                    } else {
                        rVar.a(method.invoke(null, a9));
                        return;
                    }
                }
            }
            cls2 = cls2.getSuperclass();
        }
        throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.b + "(" + this.c + ")");
    }

    private Object a(Object obj, Class<?> cls) throws Throwable {
        if (obj instanceof ByteArrayOutputStream) {
            return a(((ByteArrayOutputStream) obj).toByteArray(), cls);
        }
        if (obj instanceof byte[]) {
            return a(new String((byte[]) obj, com.igexin.push.g.s.b), cls);
        }
        if (!(obj instanceof StringBuffer) && !(obj instanceof StringBuilder)) {
            if (obj instanceof String) {
                return cls.getConstructor(String.class).newInstance(obj);
            }
            if (obj.getClass().equals(cls)) {
                return obj;
            }
            throw new ClassCastException("Failed to cast " + obj + " to be " + cls.getName() + " at line: " + this.b + "(" + this.c + ")");
        }
        return a(obj.toString(), cls);
    }

    private void a(Map map, Object obj, Class<?> cls, Class<?> cls2) throws Throwable {
        Field declaredField = cls.getDeclaredField("nameValuePairs");
        declaredField.setAccessible(true);
        Map map2 = (Map) declaredField.get(obj);
        Field declaredField2 = cls.getDeclaredField("NULL");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(null);
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), a(entry.getValue(), obj2, cls, cls2));
        }
    }

    private Object a(Object obj, Object obj2, Class<?> cls, Class<?> cls2) throws Throwable {
        if (obj == null || obj2.equals(obj)) {
            return null;
        }
        if (obj.getClass().equals(cls)) {
            HashMap hashMap = new HashMap();
            a((Map) hashMap, obj, cls, cls2);
            return hashMap;
        }
        if (!obj.getClass().equals(cls2)) {
            return obj;
        }
        Field declaredField = cls2.getDeclaredField("values");
        declaredField.setAccessible(true);
        List list = (List) declaredField.get(obj);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next(), obj2, cls, cls2));
        }
        return arrayList;
    }

    public void a(Object obj, Object[] objArr, r rVar) throws Throwable {
        byte[] bArr;
        String[] strArr;
        y yVar;
        String str;
        Object obj2;
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] a2;
        Object obj3;
        Class<?>[] clsArr;
        Object[] objArr2 = objArr;
        int i = 0;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj4 = map.get(this.p);
            if (obj4 != null) {
                if (obj4 instanceof y) {
                    LinkedList<Object> b = ((y) obj4).b(objArr2);
                    if (b.size() > 0) {
                        rVar.a(b.get(0));
                        return;
                    }
                    return;
                }
                if (obj4 instanceof Method) {
                    rVar.a((Method) obj4, objArr2);
                    return;
                }
            } else {
                if ((cn.fly.commons.m.a("005lLflfmgkge").equals(this.p) || cn.fly.commons.m.a("011Sfi]gYhkCfUgh h=inflfmgkge").equals(this.p)) && objArr2.length == 1 && (obj3 = objArr2[0]) != null) {
                    if (obj3 instanceof Class) {
                        clsArr = new Class[]{(Class) obj3};
                    } else if (obj3 instanceof List) {
                        List list = (List) obj3;
                        clsArr = (Class[]) list.toArray(new Class[list.size()]);
                    } else {
                        throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.b + "(" + this.c + ")");
                    }
                    rVar.a(rVar.a(obj, cn.fly.commons.m.a("005lPflfmgkge").equals(this.p), clsArr));
                    return;
                }
                if ("iterator".equals(this.p) && objArr2.length == 0) {
                    rVar.a(map.entrySet().iterator());
                    return;
                } else if ("toJson".equals(this.p) && objArr2.length == 0) {
                    rVar.a(Class.forName("org.json.JSONObject").getDeclaredConstructor(Map.class).newInstance(obj));
                    return;
                }
            }
        } else if (obj instanceof y) {
            y yVar2 = (y) obj;
            if (cn.fly.commons.m.a("004khShk(k").equals(this.p)) {
                rVar.a(yVar2.a(objArr2));
                return;
            } else if (cn.fly.commons.m.a("008eWfiflflgefk4gKgl").equals(this.p)) {
                rVar.a(yVar2.a(rVar, this.b, this.c));
                return;
            }
        } else if (obj instanceof Method) {
            if (cn.fly.commons.m.a("004kh2hk6k").equals(this.p)) {
                y.a aVar = new y.a();
                r b2 = rVar.b();
                try {
                    b2.a((Method) obj, objArr2);
                    aVar.b = b2.a();
                } catch (Throwable th) {
                    aVar.f1239a = th;
                }
                rVar.a(aVar);
                return;
            }
            if (cn.fly.commons.m.a("013Nhk,hkJhf+eeh2hkhkfkhh4ih").equals(this.p) && objArr2.length == 1) {
                ((Method) obj).setAccessible(((Boolean) objArr2[0]).booleanValue());
                return;
            }
        } else if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            int size = collection.size();
            if ("toArray".equals(this.p) && objArr2.length == 1 && (obj2 = objArr2[0]) != null && (obj2 instanceof Class)) {
                Object newInstance = Array.newInstance((Class<?>) obj2, size);
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Array.set(newInstance, i, it.next());
                    i++;
                }
                rVar.a(newInstance);
                return;
            }
            if ("filter".equals(this.p) && objArr2.length == 1 && (objArr2[0] instanceof String)) {
                ArrayList arrayList = new ArrayList();
                String str2 = (String) objArr2[0];
                for (Object obj5 : collection) {
                    if ((obj5 instanceof String) && ((String) obj5).matches(str2)) {
                        arrayList.add(obj5);
                    }
                }
                rVar.a(arrayList);
                return;
            }
            if ("replace".equals(this.p) && objArr2.length == 2 && (objArr2[0] instanceof String) && (objArr2[1] instanceof String)) {
                ArrayList arrayList2 = new ArrayList();
                String str3 = (String) objArr2[0];
                String str4 = (String) objArr2[1];
                for (Object obj6 : collection) {
                    if (obj6 instanceof String) {
                        arrayList2.add(((String) obj6).replace(str3, str4));
                    } else {
                        arrayList2.add(obj6);
                    }
                }
                rVar.a(arrayList2);
                return;
            }
        } else if (obj.getClass().isArray()) {
            if ("iterator".equals(this.p) && objArr2.length == 0) {
                ArrayList arrayList3 = new ArrayList();
                int length = Array.getLength(obj);
                while (i < length) {
                    arrayList3.add(Array.get(obj, i));
                    i++;
                }
                rVar.a(arrayList3.iterator());
                return;
            }
            if ("toList".equals(this.p) && objArr2.length == 0) {
                ArrayList arrayList4 = new ArrayList();
                int length2 = Array.getLength(obj);
                while (i < length2) {
                    arrayList4.add(Array.get(obj, i));
                    i++;
                }
                rVar.a(arrayList4);
                return;
            }
            if (obj.getClass().getComponentType() == Byte.TYPE) {
                if (cn.fly.commons.m.a("003Ifhfejk").equals(this.p) && objArr2.length == 0) {
                    byte[] bArr2 = (byte[]) obj;
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2, 0, bArr2.length);
                    Object a3 = a(byteArrayInputStream);
                    byteArrayInputStream.close();
                    rVar.a(a3);
                    return;
                }
                if ("hex".equals(this.p) && objArr2.length == 0) {
                    rVar.a(a((byte[]) obj));
                    return;
                } else if ("sha".equals(this.p) && objArr2.length == 1) {
                    MessageDigest messageDigest = MessageDigest.getInstance((String) objArr2[0]);
                    messageDigest.update((byte[]) obj);
                    rVar.a(messageDigest.digest());
                    return;
                }
            }
        } else if (Iterator.class.isAssignableFrom(obj.getClass())) {
            if ("hasNext".equals(this.p)) {
                rVar.a(Boolean.valueOf(((Iterator) obj).hasNext()));
                return;
            } else if ("next".equals(this.p)) {
                rVar.a(((Iterator) obj).next());
                return;
            } else if ("remove".equals(this.p)) {
                ((Iterator) obj).remove();
                return;
            }
        } else if (obj instanceof z.a) {
            if ("hasNext".equals(this.p) && objArr2.length == 0) {
                rVar.a(Boolean.valueOf(((z.a) obj).a()));
                return;
            } else if ("next".equals(this.p) && objArr2.length == 0) {
                rVar.a(((z.a) obj).b());
                return;
            }
        } else if (obj instanceof z) {
            if ("iterator".equals(this.p) && objArr2.length == 0) {
                rVar.a(((z) obj).a());
                return;
            }
            if ("isInRange".equals(this.p) && objArr2.length == 1) {
                rVar.a(Boolean.valueOf(((z) obj).a((Number) objArr2[0])));
                return;
            }
            if ("contains".equals(this.p) && objArr2.length == 1) {
                rVar.a(Boolean.valueOf(((z) obj).b((Number) objArr2[0])));
                return;
            } else if ("boundary".equals(this.p) && objArr2.length == 0) {
                rVar.a(((z) obj).b());
                return;
            }
        } else if (obj instanceof String) {
            if ("getBytes".equals(this.p)) {
                if (objArr2.length == 0) {
                    rVar.a(((String) obj).getBytes());
                    return;
                } else if (objArr2.length == 1) {
                    Object obj7 = objArr2[0];
                    if (obj7 instanceof String) {
                        rVar.a(((String) obj).getBytes((String) obj7));
                        return;
                    }
                }
            } else if ("input".equals(this.p)) {
                if (objArr2.length == 0) {
                    rVar.a(new FileInputStream((String) obj));
                    return;
                } else if (objArr2.length == 1 && (objArr2[0] instanceof y)) {
                    FileInputStream fileInputStream = new FileInputStream((String) obj);
                    ((y) objArr2[0]).b(fileInputStream);
                    fileInputStream.close();
                    return;
                }
            } else if ("output".equals(this.p)) {
                if (objArr2.length == 0) {
                    rVar.a(new FileOutputStream((String) obj));
                    return;
                } else if (objArr2.length == 1 && (objArr2[0] instanceof y)) {
                    FileOutputStream fileOutputStream = new FileOutputStream((String) obj);
                    ((y) objArr2[0]).b(fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return;
                }
            } else {
                File file = null;
                String valueOf = null;
                String valueOf2 = null;
                FileInputStream fileInputStream2 = null;
                r3 = null;
                Collection collection2 = null;
                file = null;
                if (cn.fly.commons.m.a("0122flYhfWfeieflfmfhiefk0ih").equals(this.p)) {
                    if (objArr2.length == 0) {
                        valueOf = com.igexin.push.g.s.b;
                    } else if (objArr2.length == 1) {
                        valueOf = String.valueOf(objArr2[0]);
                    }
                    if (valueOf != null) {
                        FileInputStream fileInputStream3 = new FileInputStream((String) obj);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr3 = new byte[4096];
                        for (int read = fileInputStream3.read(bArr3); read != -1; read = fileInputStream3.read(bArr3)) {
                            byteArrayOutputStream.write(bArr3, 0, read);
                        }
                        fileInputStream3.close();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        rVar.a(new String(byteArrayOutputStream.toByteArray(), valueOf));
                        return;
                    }
                } else if (cn.fly.commons.m.a("0116hiflfk8kh$hefmiefk2ih").equals(this.p)) {
                    if (objArr2.length == 1) {
                        valueOf2 = String.valueOf(objArr2[0]);
                        str = com.igexin.push.g.s.b;
                    } else if (objArr2.length == 2) {
                        valueOf2 = String.valueOf(objArr2[0]);
                        str = String.valueOf(objArr2[1]);
                    } else {
                        str = null;
                    }
                    if (valueOf2 != null) {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(valueOf2);
                        fileOutputStream2.write(((String) obj).getBytes(str));
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        return;
                    }
                } else if (cn.fly.commons.m.a("009 flPhf,fehgfk[gh,hk").equals(this.p)) {
                    String str5 = com.igexin.push.g.s.b;
                    if (objArr2.length == 0) {
                        yVar = null;
                        fileInputStream2 = new FileInputStream((String) obj);
                    } else if (objArr2.length == 1) {
                        Object obj8 = objArr2[0];
                        if (obj8 instanceof String) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            str5 = (String) objArr2[0];
                            yVar = null;
                        } else {
                            if (obj8 instanceof y) {
                                fileInputStream2 = new FileInputStream((String) obj);
                                yVar = (y) objArr2[0];
                            }
                            yVar = null;
                        }
                    } else {
                        if (objArr2.length == 2 && (objArr2[0] instanceof String) && (objArr2[1] instanceof y)) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            str5 = (String) objArr2[0];
                            yVar = (y) objArr2[1];
                        }
                        yVar = null;
                    }
                    if (fileInputStream2 != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, str5));
                        String readLine = bufferedReader.readLine();
                        if (yVar == null) {
                            ArrayList arrayList5 = new ArrayList();
                            while (readLine != null) {
                                arrayList5.add(readLine);
                                readLine = bufferedReader.readLine();
                            }
                            rVar.a(arrayList5);
                        } else {
                            while (readLine != null) {
                                yVar.b(readLine);
                                readLine = bufferedReader.readLine();
                            }
                        }
                        bufferedReader.close();
                        return;
                    }
                } else if (cn.fly.commons.m.a("010_hiflfk3khVhgfkFgh@hk").equals(this.p)) {
                    String str6 = com.igexin.push.g.s.b;
                    if (objArr2.length >= 1) {
                        if (objArr2.length == 2) {
                            Object obj9 = objArr2[1];
                            if (obj9 instanceof String) {
                                str6 = (String) obj9;
                            }
                        }
                        Object obj10 = objArr2[0];
                        if (obj10 instanceof String) {
                            collection2 = new ArrayList();
                            collection2.add(objArr2[0]);
                        } else if (obj10 instanceof Collection) {
                            collection2 = (Collection) obj10;
                        } else if (obj10.getClass().isArray()) {
                            collection2 = new ArrayList();
                            int length3 = Array.getLength(objArr2[0]);
                            for (int i2 = 0; i2 < length3; i2++) {
                                collection2.add(Array.get(objArr2[0], i2));
                            }
                        }
                    }
                    if (collection2 != null) {
                        FileOutputStream fileOutputStream3 = new FileOutputStream((String) obj);
                        Iterator it2 = collection2.iterator();
                        while (it2.hasNext()) {
                            fileOutputStream3.write((it2.next() + "\r\n").getBytes(str6));
                        }
                        fileOutputStream3.flush();
                        fileOutputStream3.close();
                        return;
                    }
                } else if (cn.fly.commons.m.a("004hVgkOhe").equals(this.p)) {
                    if (objArr2.length == 0) {
                        rVar.a(Runtime.getRuntime().exec((String) obj));
                        return;
                    }
                    if (objArr2.length == 1 || objArr2.length == 2) {
                        Object obj11 = objArr2[0];
                        if (obj11 instanceof String[]) {
                            strArr = (String[]) obj11;
                        } else if (obj11 instanceof List) {
                            List list2 = (List) obj11;
                            int size2 = list2.size();
                            String[] strArr2 = new String[size2];
                            for (int i3 = 0; i3 < size2; i3++) {
                                Object obj12 = list2.get(i3);
                                strArr2[i3] = obj12 == null ? null : String.valueOf(obj12);
                            }
                            strArr = strArr2;
                        } else {
                            strArr = null;
                        }
                        if (objArr2.length == 2) {
                            Object obj13 = objArr2[1];
                            if (obj13 instanceof File) {
                                file = (File) obj13;
                            }
                        }
                        if (strArr != null) {
                            rVar.a(Runtime.getRuntime().exec((String) obj, strArr, file));
                            return;
                        }
                    }
                } else if (cn.fly.commons.m.a("007Kghflfmfhhm>hZgk").equals(this.p) && objArr2.length == 0) {
                    String str7 = (String) obj;
                    int length4 = str7.length();
                    if (length4 % 2 == 1) {
                        length4++;
                        bArr = new byte[length4 / 2];
                        str7 = "0" + str7;
                    } else {
                        bArr = new byte[length4 / 2];
                    }
                    int i4 = 0;
                    while (i < length4) {
                        int i5 = i + 2;
                        bArr[i4] = (byte) Integer.parseInt(str7.substring(i, i5), 16);
                        i4++;
                        i = i5;
                    }
                    rVar.a(bArr);
                    return;
                }
            }
        } else if (obj instanceof InputStream) {
            if (cn.fly.commons.m.a("017kEfmhnLfkf;ggQgl3fiNk.gn:kZfl)hf:fh").equals(this.p) && objArr2.length == 0) {
                rVar.a(new DataInputStream((InputStream) obj));
                return;
            }
            if (cn.fly.commons.m.a("021k_fmhlfighgh1h$fl8hNfegg>glSfiGkFgnLkYfl'hfNfh").equals(this.p) && objArr2.length == 0) {
                rVar.a(new BufferedInputStream((InputStream) obj));
                return;
            }
            if (cn.fly.commons.m.a("017k1fmkfklgginggUgl^fiGkTgn9k$fl,hf*fh").equals(this.p) && objArr2.length == 0) {
                rVar.a(new GZIPInputStream((InputStream) obj));
                return;
            } else if (cn.fly.commons.m.a("019k]fmijhhji(hek!gg.glKfi!k:gn6kZflAhfUfh").equals(this.p) && objArr2.length == 0) {
                rVar.a(new ObjectInputStream((InputStream) obj));
                return;
            } else if (cn.fly.commons.m.a("003@fhfejk").equals(this.p) && objArr2.length == 0) {
                a((InputStream) obj);
            }
        } else if (obj instanceof OutputStream) {
            if (cn.fly.commons.m.a("018k-fmhnRfkf!ijfi5kl9fi kWgn7kUfl_hf2fh").equals(this.p) && objArr2.length == 0) {
                rVar.a(new DataOutputStream((OutputStream) obj));
                return;
            }
            if (cn.fly.commons.m.a("022kNfmhlfighgh@hZflXhMfeijfi1kl_fi2k?gn_k+flWhfSfh").equals(this.p) && objArr2.length == 0) {
                rVar.a(new BufferedOutputStream((OutputStream) obj));
                return;
            }
            if (cn.fly.commons.m.a("018k8fmkfklgginijfiQkl.fiSkEgn3kRfl(hfDfh").equals(this.p) && objArr2.length == 0) {
                rVar.a(new GZIPOutputStream((OutputStream) obj));
                return;
            } else if (cn.fly.commons.m.a("020k<fmijhhji_hek)ijfiNkl-fiPk)gnXkNflShf%fh").equals(this.p) && objArr2.length == 0) {
                rVar.a(new ObjectOutputStream((OutputStream) obj));
                return;
            }
        } else if (obj instanceof Class) {
            if (cn.fly.commons.m.a("006YfkfhYlYfmflLk").equals(this.p)) {
                if (objArr2.length == 0) {
                    Class<?> cls = (Class) obj;
                    rVar.a(cls.getSimpleName(), cls);
                    return;
                } else if (objArr2.length == 1) {
                    Object obj14 = objArr2[0];
                    if (obj14 instanceof String) {
                        rVar.a((String) obj14, (Class<?>) obj);
                        return;
                    }
                }
            }
        } else if (obj instanceof Throwable) {
            if (cn.fly.commons.m.a("005kj9flfmhi").equals(this.p) && objArr2.length == 0) {
                throw ((Throwable) obj);
            }
        } else if (obj instanceof BufferedReader) {
            if ("filter".equals(this.p) && objArr2.length > 0) {
                Object obj15 = objArr2[0];
                if (obj15 instanceof String) {
                    String str8 = (String) obj15;
                    boolean z = objArr2.length == 2 && Boolean.TRUE.equals(objArr2[1]);
                    ArrayList arrayList6 = new ArrayList();
                    BufferedReader bufferedReader2 = (BufferedReader) obj;
                    String readLine2 = bufferedReader2.readLine();
                    while (readLine2 != null) {
                        if (readLine2.matches(str8)) {
                            if (z) {
                                readLine2 = readLine2.trim();
                            }
                            arrayList6.add(readLine2);
                        }
                        readLine2 = bufferedReader2.readLine();
                    }
                    rVar.a(arrayList6);
                    return;
                }
            }
        } else if (AccessibleObject.class.isAssignableFrom(obj.getClass()) && cn.fly.commons.m.a("013@hk_hk*hfEeeh,hkhkfkhh3ih").equals(this.p) && objArr2.length == 1) {
            ((AccessibleObject) obj).setAccessible(((Boolean) objArr2[0]).booleanValue());
            return;
        }
        if (cn.fly.commons.m.a("004iMfmLeTgj").equals(this.p) && objArr2.length > 0 && (objArr2[0] instanceof y)) {
            synchronized (obj) {
                try {
                    y yVar3 = (y) objArr2[0];
                    int length5 = objArr2.length - 1;
                    Object[] objArr3 = new Object[length5];
                    if (objArr2.length > 1) {
                        System.arraycopy(objArr2, 1, objArr3, 0, length5);
                    }
                    LinkedList<Object> b3 = yVar3.b(objArr3);
                    if (!b3.isEmpty()) {
                        rVar.a(b3.get(0));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        Class<?> cls2 = obj.getClass();
        if (rVar.g().a(obj, cls2, this.p, objArr, rVar)) {
            return;
        }
        for (Class<?> cls3 = cls2; cls3 != null; cls3 = cls3.getSuperclass()) {
            boolean[][] zArr2 = new boolean[2][];
            Method a4 = rVar.g().a(cls3, this.p, false, objArr, zArr2);
            if (a4 != null) {
                if (!zArr2[1][0]) {
                    objArr2 = rVar.g().a(rVar, a4.getParameterTypes(), objArr2, zArr2[0]);
                }
                a4.setAccessible(true);
                if (a4.getReturnType() == Void.TYPE) {
                    a4.invoke(obj, objArr2);
                    return;
                } else {
                    rVar.a(a4.invoke(obj, objArr2));
                    return;
                }
            }
        }
        while (cls2 != null) {
            for (Method method : cls2.getDeclaredMethods()) {
                if (method.getName().equals(this.p) && !Modifier.isStatic(method.getModifiers()) && (a2 = rVar.g().a((parameterTypes = method.getParameterTypes()), objArr2, (zArr = new boolean[1]))) != null) {
                    if (!zArr[0]) {
                        objArr2 = rVar.g().a(rVar, parameterTypes, objArr2, a2);
                    }
                    method.setAccessible(true);
                    if (method.getReturnType() == Void.TYPE) {
                        method.invoke(obj, objArr2);
                        return;
                    } else {
                        rVar.a(method.invoke(obj, objArr2));
                        return;
                    }
                }
            }
            cls2 = cls2.getSuperclass();
        }
        throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.b + "(" + this.c + ")");
    }

    private String a(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance(cn.fly.commons.m.a("003$jehnjk"));
        int read = inputStream.read(bArr);
        while (read != -1) {
            messageDigest.update(bArr, 0, read);
            read = inputStream.read(bArr);
        }
        return a(messageDigest.digest());
    }

    private String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(b)));
        }
        return stringBuffer.toString();
    }
}
