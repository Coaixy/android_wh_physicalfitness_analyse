package com.heytap.mspsdk.proxy;

import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.mspsdk.log.MspLog;
import java.lang.reflect.Proxy;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<Long, CountDownLatch> f4908a;
    private final Object b;

    /* renamed from: com.heytap.mspsdk.proxy.a$a, reason: collision with other inner class name */
    public static class C0443a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f4909a = new a();
    }

    private a() {
        this.f4908a = new ConcurrentHashMap<>();
        this.b = new Object();
    }

    public static a a() {
        return C0443a.f4909a;
    }

    public Object b() {
        return this.b;
    }

    public ConcurrentHashMap<Long, CountDownLatch> c() {
        return this.f4908a;
    }

    public <T> T a(Object obj, com.heytap.mspsdk.event.b bVar) {
        return (T) a(obj, bVar, null, null);
    }

    public <T> T a(Object obj, com.heytap.mspsdk.event.b bVar, Parcelable parcelable, Bundle bundle) {
        Class<?> cls;
        Class<?> cls2;
        if (obj == null) {
            throw new RuntimeException("The instance of 'target' is null");
        }
        if (obj instanceof Class) {
            cls = (Class) obj;
            cls2 = cls;
        } else {
            cls = obj.getClass();
            Class<?>[] interfaces = obj.getClass().getInterfaces();
            if (interfaces == null || interfaces.length <= 0) {
                throw new RuntimeException("The instance of 'target' doesn't implement an interface, please add 'makeInterface=true' at your moudle's BridgeTarget annotation");
            }
            MspLog.iIgnore("ApiProxy", "interfaces length " + interfaces.length);
            int length = interfaces.length;
            for (int i = 0; i < length; i++) {
                MspLog.iIgnore("ApiProxy", "interfaces clazz name is " + interfaces[i].getSimpleName());
            }
            cls2 = interfaces[0];
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls2}, new c(this, obj, parcelable, bundle, bVar));
    }
}
