package com.kuaishou.weapon.p0;

import android.os.Build;
import com.kuaishou.weapon.p0.jni.Engine;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cr {

    /* renamed from: a, reason: collision with root package name */
    private static int f6380a;
    private static boolean b;

    public cr() {
        b();
    }

    private int a(Method method) {
        try {
            int i = f6380a;
            if (i <= 1 || method == null) {
                return 0;
            }
            return Engine.mmo(method, i, method.getModifiers());
        } catch (Exception unused) {
            return 0;
        }
    }

    private void b() {
        if (!Engine.loadSuccess || b) {
            return;
        }
        boolean b2 = cp.b();
        int i = Build.VERSION.SDK_INT;
        if (b2 && i < 29) {
            f6380a = Engine.off();
        }
        b = true;
    }

    private boolean c() {
        return b && f6380a > 1;
    }

    public int a(Class cls, String str, Object... objArr) {
        try {
            if (c()) {
                return a(df.a(cls, str, objArr));
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public int a(int i, Class cls, String str, Object... objArr) {
        Method a2;
        try {
            if (!c() || (a2 = df.a(cls, str, objArr)) == null) {
                return 0;
            }
            return Engine.mqc(a2, i);
        } catch (Exception unused) {
            return 0;
        }
    }

    public int a() {
        if (!c()) {
            return -1;
        }
        long a2 = co.b.a();
        long a3 = co.f6376a.a();
        if (f6380a == a2) {
            return (int) a3;
        }
        return -1;
    }
}
