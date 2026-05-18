package com.huawei.agconnect.core.a;

import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.core.Service;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static Map<Class<?>, Service> f5266a = new HashMap();
    private static Map<Class<?>, Object> b = new HashMap();
    private Map<Class<?>, Service> c = new HashMap();
    private Map<Class<?>, Object> d = new HashMap();

    public d(List<Service> list, Context context) {
        a(list, context);
    }

    private Object a(AGConnectInstance aGConnectInstance, Service service) {
        StringBuilder sb;
        if (service.getInstance() != null) {
            return service.getInstance();
        }
        Class<?> type = service.getType();
        if (type == null) {
            return null;
        }
        try {
            Constructor a2 = a(type, Context.class, AGConnectInstance.class);
            if (a2 != null) {
                return a2.newInstance(aGConnectInstance.getContext(), aGConnectInstance);
            }
            Constructor a3 = a(type, Context.class);
            return a3 != null ? a3.newInstance(aGConnectInstance.getContext()) : type.newInstance();
        } catch (IllegalAccessException e) {
            e = e;
            sb = new StringBuilder();
            sb.append("Instantiate service exception ");
            sb.append(e.getLocalizedMessage());
            Log.e("AGC_ServiceRepository", sb.toString());
            return null;
        } catch (InstantiationException e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append("Instantiate service exception ");
            sb.append(e.getLocalizedMessage());
            Log.e("AGC_ServiceRepository", sb.toString());
            return null;
        } catch (InvocationTargetException e3) {
            e = e3;
            sb = new StringBuilder();
            sb.append("Instantiate service exception ");
            sb.append(e.getLocalizedMessage());
            Log.e("AGC_ServiceRepository", sb.toString());
            return null;
        }
    }

    public <T> T a(AGConnectInstance aGConnectInstance, Class<?> cls) {
        T t;
        Service service = this.c.get(cls);
        if (service == null && (service = f5266a.get(cls)) != null) {
            return (T) b.get(cls);
        }
        if (service == null) {
            return null;
        }
        if (service.isSingleton() && (t = (T) this.d.get(cls)) != null) {
            return t;
        }
        T t2 = (T) a(aGConnectInstance, service);
        if (t2 != null && service.isSingleton()) {
            this.d.put(cls, t2);
        }
        return t2;
    }

    private static Constructor a(Class cls, Class... clsArr) {
        boolean z = false;
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length == clsArr.length) {
                for (int i = 0; i < clsArr.length; i++) {
                    z = parameterTypes[i] == clsArr[i];
                }
                if (z) {
                    return constructor;
                }
            }
        }
        return null;
    }

    private void a(String str, Exception exc) {
        Log.e("AGC_ServiceRepository", "Instantiate shared service " + str + exc.getLocalizedMessage());
        StringBuilder sb = new StringBuilder();
        sb.append("cause message:");
        sb.append(exc.getCause() != null ? exc.getCause().getMessage() : "");
        Log.e("AGC_ServiceRepository", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005a A[Catch: InvocationTargetException -> 0x0063, InstantiationException -> 0x0065, IllegalAccessException -> 0x0067, TryCatch #2 {IllegalAccessException -> 0x0067, InstantiationException -> 0x0065, InvocationTargetException -> 0x0063, blocks: (B:22:0x004a, B:26:0x005a, B:27:0x0071, B:30:0x0069), top: B:21:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069 A[Catch: InvocationTargetException -> 0x0063, InstantiationException -> 0x0065, IllegalAccessException -> 0x0067, TryCatch #2 {IllegalAccessException -> 0x0067, InstantiationException -> 0x0065, InvocationTargetException -> 0x0063, blocks: (B:22:0x004a, B:26:0x005a, B:27:0x0071, B:30:0x0069), top: B:21:0x004a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.util.List<com.huawei.agconnect.core.Service> r4, android.content.Context r5) {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            java.util.Iterator r4 = r4.iterator()
        L7:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r0 = r4.next()
            com.huawei.agconnect.core.Service r0 = (com.huawei.agconnect.core.Service) r0
            boolean r1 = r0.isSharedInstance()
            if (r1 == 0) goto L2f
            java.util.Map<java.lang.Class<?>, com.huawei.agconnect.core.Service> r1 = com.huawei.agconnect.core.a.d.f5266a
            java.lang.Class r2 = r0.getInterface()
            boolean r1 = r1.containsKey(r2)
            if (r1 != 0) goto L32
            java.util.Map<java.lang.Class<?>, com.huawei.agconnect.core.Service> r1 = com.huawei.agconnect.core.a.d.f5266a
        L27:
            java.lang.Class r2 = r0.getInterface()
            r1.put(r2, r0)
            goto L32
        L2f:
            java.util.Map<java.lang.Class<?>, com.huawei.agconnect.core.Service> r1 = r3.c
            goto L27
        L32:
            boolean r1 = r0.isAutoCreated()
            if (r1 == 0) goto L7
            java.lang.Class r1 = r0.getType()
            if (r1 == 0) goto L7
            java.util.Map<java.lang.Class<?>, java.lang.Object> r1 = com.huawei.agconnect.core.a.d.b
            java.lang.Class r2 = r0.getInterface()
            boolean r1 = r1.containsKey(r2)
            if (r1 != 0) goto L7
            java.lang.Class r1 = r0.getType()     // Catch: java.lang.reflect.InvocationTargetException -> L63 java.lang.InstantiationException -> L65 java.lang.IllegalAccessException -> L67
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L63 java.lang.InstantiationException -> L65 java.lang.IllegalAccessException -> L67
            java.lang.reflect.Constructor r1 = a(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L63 java.lang.InstantiationException -> L65 java.lang.IllegalAccessException -> L67
            if (r1 == 0) goto L69
            java.lang.Object[] r2 = new java.lang.Object[]{r5}     // Catch: java.lang.reflect.InvocationTargetException -> L63 java.lang.InstantiationException -> L65 java.lang.IllegalAccessException -> L67
            java.lang.Object r1 = r1.newInstance(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L63 java.lang.InstantiationException -> L65 java.lang.IllegalAccessException -> L67
            goto L71
        L63:
            r0 = move-exception
            goto L7b
        L65:
            r0 = move-exception
            goto L81
        L67:
            r0 = move-exception
            goto L84
        L69:
            java.lang.Class r1 = r0.getType()     // Catch: java.lang.reflect.InvocationTargetException -> L63 java.lang.InstantiationException -> L65 java.lang.IllegalAccessException -> L67
            java.lang.Object r1 = r1.newInstance()     // Catch: java.lang.reflect.InvocationTargetException -> L63 java.lang.InstantiationException -> L65 java.lang.IllegalAccessException -> L67
        L71:
            java.util.Map<java.lang.Class<?>, java.lang.Object> r2 = com.huawei.agconnect.core.a.d.b     // Catch: java.lang.reflect.InvocationTargetException -> L63 java.lang.InstantiationException -> L65 java.lang.IllegalAccessException -> L67
            java.lang.Class r0 = r0.getInterface()     // Catch: java.lang.reflect.InvocationTargetException -> L63 java.lang.InstantiationException -> L65 java.lang.IllegalAccessException -> L67
            r2.put(r0, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L63 java.lang.InstantiationException -> L65 java.lang.IllegalAccessException -> L67
            goto L7
        L7b:
            java.lang.String r1 = "TargetException"
        L7d:
            r3.a(r1, r0)
            goto L7
        L81:
            java.lang.String r1 = "InstantiationException"
            goto L7d
        L84:
            java.lang.String r1 = "AccessException"
            goto L7d
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.agconnect.core.a.d.a(java.util.List, android.content.Context):void");
    }
}
