package com.byazt.wax;

import android.content.Context;
import com.byazt.wax.iy;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 201, 25})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class dw implements iy {
    public static Class<?> ix;
    public static Method l;
    public static Object st;

    static {
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            ix = cls;
            st = cls.newInstance();
            l = ix.getMethod("getOAID", Context.class);
        } catch (Exception e) {
            com.byazt.oeb.m.st("Api#static reflect exception! " + e.getMessage());
        }
    }

    public static boolean st() {
        return (ix == null || st == null || l == null) ? false : true;
    }

    @Override // com.byazt.wax.iy
    public boolean ix(Context context) {
        return st();
    }

    @Override // com.byazt.wax.iy
    public iy.st l(Context context) {
        try {
            iy.st stVar = new iy.st();
            stVar.ix = st(context, l);
            return stVar;
        } catch (Exception e) {
            com.byazt.oeb.m.st(e);
            return null;
        }
    }

    private static String st(Context context, Method method) {
        Object obj = st;
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(obj, context);
            if (invoke != null) {
                return (String) invoke;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
