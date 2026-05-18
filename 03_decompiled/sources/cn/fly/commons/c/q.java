package cn.fly.commons.c;

import android.content.Context;
import cn.fly.commons.c.h;
import cn.fly.tools.FlyLog;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class q extends h {
    public q(Context context) {
        super(context);
    }

    private String a(Context context, Object obj, Method method) {
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(obj, context);
            if (invoke != null) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    @Override // cn.fly.commons.c.h
    public h.b b() {
        Class<?> cls;
        Object obj;
        Method method = null;
        try {
            cls = Class.forName(cn.fly.commons.n.a("034a1bibdbjFbcJbabhbibgbabjbgbabjbgbdEheCbjccbaejbhbibbbgbaHdJbhccbd^he"));
            try {
                obj = cls.newInstance();
            } catch (Throwable th) {
                th = th;
                FlyLog.getInstance().d(th);
                obj = null;
                if (cls != null) {
                    try {
                        method = cls.getMethod(cn.fly.commons.n.a("007?ch]dgPefdbccdj"), Context.class);
                    } catch (Throwable th2) {
                        FlyLog.getInstance().d(th2);
                    }
                }
                h.b bVar = new h.b();
                bVar.f1214a = a(this.f1212a, obj, method);
                return bVar;
            }
        } catch (Throwable th3) {
            th = th3;
            cls = null;
        }
        if (cls != null && obj != null) {
            method = cls.getMethod(cn.fly.commons.n.a("007?ch]dgPefdbccdj"), Context.class);
        }
        h.b bVar2 = new h.b();
        bVar2.f1214a = a(this.f1212a, obj, method);
        return bVar2;
    }
}
