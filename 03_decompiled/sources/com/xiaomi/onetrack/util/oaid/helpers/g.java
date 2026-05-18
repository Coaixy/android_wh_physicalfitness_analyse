package com.xiaomi.onetrack.util.oaid.helpers;

import android.content.Context;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {
    private static final String b = s.d(new byte[]{117, 67, 82, 99, 114, 41, 41, 0, 94, SignedBytes.MAX_POWER_OF_TWO, 82, Ascii.DC4}, "80306b");

    /* renamed from: a, reason: collision with root package name */
    public final LinkedBlockingQueue<a> f12012a = new LinkedBlockingQueue<>(1);

    public class a {

        /* renamed from: a, reason: collision with root package name */
        public Object f12013a;
        public Method b;
        public Object[] c;

        public a(Object obj, Method method, Object[] objArr) {
            this.f12013a = obj;
            this.b = method;
            this.c = objArr;
        }
    }

    public class b implements InvocationHandler {
        public b() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            try {
                g.this.f12012a.offer(g.this.new a(obj, method, objArr), 1L, TimeUnit.SECONDS);
                return null;
            } catch (Exception e) {
                try {
                    e.printStackTrace();
                    return null;
                } catch (Exception e2) {
                    p.a(s.d(new byte[]{117, 69, 4, 103, 113, Byte.MAX_VALUE, 41, 0, 94, SignedBytes.MAX_POWER_OF_TWO, 82, Ascii.DC4}, "86e454"), e2.getMessage());
                    return null;
                }
            }
        }
    }

    public String a(Context context) {
        try {
            Class<?> cls = Class.forName(s.d(new byte[]{1, 91, 89, 75, 81, 66, 15, 75, 95, 89, 94, Ascii.DC2, 15, 80, 93, 1, Ascii.GS, 84, 14, Ascii.ETB, 87, Ascii.RS, 122, 2, 11, 80, 103, 1, 88, Byte.MAX_VALUE, 4, 9, 66, 85, 69}, "b44e37"));
            Class<?> cls2 = Class.forName(s.d(new byte[]{87, 88, 12, Ascii.CAN, 87, 66, 15, 75, 65, 69, 71, Ascii.SYN, 88, 94, 4, 68, Ascii.ESC, 126, 40, 1, 87, 94, 67, 15, 82, 94, 4, 68, 121, 94, Ascii.DC2, 17, 87, 94, 82, Ascii.DC4}, "47a657"));
            Object newProxyInstance = Proxy.newProxyInstance(context.getClassLoader(), new Class[]{cls2}, new b());
            cls.getDeclaredMethod(s.d(new byte[]{112, 94, 13, 66, 100, 5, 10}, "90d67a"), Context.class, Boolean.TYPE, cls2).invoke(cls, context, Boolean.TRUE, newProxyInstance);
            a poll = this.f12012a.poll(1L, TimeUnit.SECONDS);
            if (poll != null) {
                return poll.c[1].getClass().getMethod(s.d(new byte[]{5, 7, Ascii.ETB, Byte.MAX_VALUE, 117, 120, 37}, "bbc041"), null).invoke(poll.c[1], null).toString();
            }
        } catch (Throwable th) {
            p.a(b, th.getMessage());
        }
        return "";
    }
}
